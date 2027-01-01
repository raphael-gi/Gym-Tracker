package com.kenji.gym.tracker.ui.screen.workout.detail

import androidx.appstate.transform.transform
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kenji.gym.tracker.data.db.dao.WorkoutDao
import com.kenji.gym.tracker.entity.DayOfWeek
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.WorkoutExerciseEntity
import com.kenji.gym.tracker.ui.Route
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = WorkoutDetailViewModel.Factory::class)
class WorkoutDetailViewModel @AssistedInject constructor(
    private val dao: WorkoutDao,
    @Assisted private val navKey: Route.Workout
) : ViewModel() {
    @AssistedFactory
    interface Factory {
        fun create(navKey: Route.Workout): WorkoutDetailViewModel
    }

    private val dayOfWeek = DayOfWeek.entries[navKey.day]

    val state by transform(
        initialValue = WorkoutDetailState(dayOfWeek = dayOfWeek),
        scope = viewModelScope
    ) {
        val day = navKey.day

        val exercises by remember(day) { dao.getExercisesOfDay(day) }.collectAsState(null)

        WorkoutDetailState(dayOfWeek = dayOfWeek, exercises = exercises)
    }

    private val _effect = Channel<WorkoutDetailEffect>()
    val effect = _effect.receiveAsFlow()

    fun onAction(action: WorkoutDetailAction) {
        when (action) {
            WorkoutDetailAction.AddExercise -> onAddExercise()
            is WorkoutDetailAction.DeleteExercise -> onDeleteExercise(action.exercise)
            is WorkoutDetailAction.SelectExercise -> onSelectExercise(action.exercise)
            is WorkoutDetailAction.Reorder -> onReorder(action.exerciseId, action.from, action.to)
        }
    }

    private fun onAddExercise() {
        viewModelScope.launch {
            _effect.send(WorkoutDetailEffect.AddExercise(dayOfWeek))
        }
    }

    private fun onDeleteExercise(exercise: ExerciseEntity) {
        viewModelScope.launch { }
    }

    private fun onSelectExercise(exercise: ExerciseEntity) {
        viewModelScope.launch {
            _effect.send(WorkoutDetailEffect.ExerciseSelected(exercise))
        }
    }

    private fun onReorder(exerciseId: Long, from: Int, to: Int) {
        if (from == to) {
            return
        }

        val workoutExercise = WorkoutExerciseEntity(
            order = from,
            dayOfWeek = dayOfWeek.ordinal,
            exerciseId = exerciseId
        )

        viewModelScope.launch {
            dao.reorder(workoutExercise, to)
        }
    }
}