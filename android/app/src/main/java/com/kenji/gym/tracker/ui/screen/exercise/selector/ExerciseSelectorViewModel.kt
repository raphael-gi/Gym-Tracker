package com.kenji.gym.tracker.ui.screen.exercise.selector

import androidx.appstate.transform.transform
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kenji.gym.tracker.data.db.dao.ExerciseDao
import com.kenji.gym.tracker.data.db.dao.WorkoutDao
import com.kenji.gym.tracker.entity.DayOfWeek
import com.kenji.gym.tracker.entity.WorkoutExerciseEntity
import com.kenji.gym.tracker.ui.Route
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class)
@HiltViewModel(assistedFactory = ExerciseSelectorViewModel.Factory::class)
class ExerciseSelectorViewModel @AssistedInject constructor(
    val workoutDao: WorkoutDao,
    val exerciseDao: ExerciseDao,
    @Assisted private val navKey: Route.ExerciseSelector
) : ViewModel() {
    @AssistedFactory
    interface Factory {
        fun create(navKey: Route.ExerciseSelector): ExerciseSelectorViewModel
    }

    private val dayOfWeek = DayOfWeek.entries[navKey.day]
    private var queryState by mutableStateOf(TextFieldState())

    private val query by transform(
        initialValue = "",
        scope = viewModelScope
    ) {
        remember {
            snapshotFlow { queryState.text.toString() }
                .debounce(200.milliseconds)
                .distinctUntilChanged()
        }.collectAsState(initial = "").value
    }

    private val exercisesOfDay by transform<List<WorkoutExerciseEntity>?>(
        initialValue = null,
        scope = viewModelScope
    ) {
        val exercisesOfDay by remember(dayOfWeek) {
            workoutDao.getWorkoutExercises(dayOfWeek.ordinal)
        }.collectAsState(null)

        return@transform exercisesOfDay
    }

    val state by transform(
        initialValue = ExerciseSelectorState(),
        scope = viewModelScope
    ) {
        val exercises by remember(query) {
            exerciseDao.getExercisesByMuscleGroup(query)
        }.collectAsState(null)

        val selected = remember(exercisesOfDay) {
            exercisesOfDay?.map { it.exerciseId }?.toSet() ?: emptySet()
        }

        ExerciseSelectorState(exercises = exercises, selected = selected, queryState = queryState)
    }

    fun onAction(action: ExerciseSelectorAction) {
        when (action) {
            is ExerciseSelectorAction.ToggleSelection -> onToggleSelection(action.exerciseId)
        }
    }

    private fun onToggleSelection(exerciseId: Long) {
        val selected = state.selected.contains(exerciseId)

        viewModelScope.launch {
            if (selected) {
                val workoutExercise = exercisesOfDay?.find {
                    it.exerciseId == exerciseId
                } ?: return@launch

                workoutDao.delete(workoutExercise)
            } else {
                val workoutExercise = WorkoutExerciseEntity(
                    order = state.selected.size,
                    dayOfWeek = dayOfWeek.ordinal,
                    exerciseId = exerciseId
                )
                workoutDao.create(workoutExercise)
            }
        }
    }
}