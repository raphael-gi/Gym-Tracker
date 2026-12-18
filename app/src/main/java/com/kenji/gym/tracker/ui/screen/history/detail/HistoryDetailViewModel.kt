package com.kenji.gym.tracker.ui.screen.history.detail

import androidx.appstate.transform.transform
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kenji.gym.tracker.db.dao.ExerciseDao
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
class HistoryDetailViewModel @Inject constructor(dao: ExerciseDao) : ViewModel() {
    private var queryState by mutableStateOf(TextFieldState())
    private var muscleGroup by mutableStateOf<MuscleGroup?>(null)

    private val query by transform(
        initialValue = "",
        scope = viewModelScope
    ) @Composable {
        return@transform ""
        /*
        return@transform remember {
            snapshotFlow { queryState.text.toString() }
                .debounce(200.milliseconds)
                .distinctUntilChanged()
        }.collectAsState(initial = "").value
         */
    }

    val state by transform(
        initialValue = HistoryDetailState(),
        scope = viewModelScope
    ) {
        val exercises by remember(query, muscleGroup) {
            dao.getExercises(query, muscleGroup)
        }.collectAsState(initial = null)

        HistoryDetailState(exercises = exercises, queryState = queryState, muscleGroup = muscleGroup)
    }

    private val _effect = Channel<HistoryDetailEffect>()
    val effect = _effect.receiveAsFlow()

    fun onAction(action: HistoryDetailAction) {
        when (action) {
            is HistoryDetailAction.SelectExercise -> onSelectExercise(action.exercise)
            is HistoryDetailAction.SelectMuscleGroup -> onSelectMuscleGroup(action.muscleGroup)
            HistoryDetailAction.AddExercise -> onAddExercise()
        }
    }

    private fun onSelectExercise(exercise: ExerciseEntity) {
        viewModelScope.launch {
            _effect.send(HistoryDetailEffect.ExerciseSelected(exercise))
        }
    }

    private fun onSelectMuscleGroup(muscleGroup: MuscleGroup?) {
        this.muscleGroup = if (muscleGroup == this.muscleGroup) null
        else muscleGroup
    }

    private fun onAddExercise() {
        viewModelScope.launch {
            _effect.send(HistoryDetailEffect.AddExercise)
        }
    }
}