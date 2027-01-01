package com.kenji.gym.tracker.ui.screen.exercise.list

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
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class)
@HiltViewModel
class ExerciseListViewModel @Inject constructor(dao: ExerciseDao) : ViewModel() {
    private var queryState by mutableStateOf(TextFieldState())
    private var muscleGroup by mutableStateOf<MuscleGroup?>(null)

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

    val state by transform(
        initialValue = ExerciseListState(),
        scope = viewModelScope
    ) {
        val exercises by remember(query, muscleGroup) {
            dao.getExercises(query, muscleGroup)
        }.collectAsState(initial = null)

        ExerciseListState(exercises = exercises, queryState = queryState, muscleGroup = muscleGroup)
    }

    private val _effect = Channel<ExerciseListEffect>()
    val effect = _effect.receiveAsFlow()

    fun onAction(action: ExerciseListAction) {
        when (action) {
            is ExerciseListAction.SelectExercise -> onSelectExercise(action.exercise)
            is ExerciseListAction.SelectMuscleGroup -> onSelectMuscleGroup(action.muscleGroup)
            ExerciseListAction.AddExercise -> onAddExercise()
        }
    }

    private fun onSelectExercise(exercise: ExerciseEntity) {
        viewModelScope.launch {
            _effect.send(ExerciseListEffect.ExerciseSelected(exercise))
        }
    }

    private fun onSelectMuscleGroup(muscleGroup: MuscleGroup?) {
        this.muscleGroup = if (muscleGroup == this.muscleGroup) null
        else muscleGroup
    }

    private fun onAddExercise() {
        viewModelScope.launch {
            _effect.send(ExerciseListEffect.AddExercise)
        }
    }
}