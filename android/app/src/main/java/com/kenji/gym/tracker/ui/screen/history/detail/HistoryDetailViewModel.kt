package com.kenji.gym.tracker.ui.screen.history.detail

import androidx.appstate.transform.transform
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kenji.gym.tracker.data.db.dao.SetDao
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.ui.Route
import com.kenji.gym.tracker.util.DateConverter
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = HistoryDetailViewModel.Factory::class)
class HistoryDetailViewModel @AssistedInject constructor(
    dao: SetDao,
    @Assisted private val navKey: Route.HistoryDetail
) : ViewModel() {
    private val date = navKey.date

    @AssistedFactory
    interface Factory {
        fun create(navKey: Route.HistoryDetail): HistoryDetailViewModel
    }

    val state by transform(initialValue = HistoryDetailState(date = date), scope = viewModelScope) {

        val (start, end) = remember(date) { DateConverter.normalizeToDaySpan(date) }

        val sets by remember(start, end) { dao.getDay(start, end) }.collectAsState(initial = null)

        HistoryDetailState(exerciseSets = sets, date = date)
    }

    private val _effect = Channel<HistoryDetailEffect>()
    val effect = _effect.receiveAsFlow()

    fun onAction(action: HistoryDetailAction) {
        when (action) {
            is HistoryDetailAction.SelectExercise -> onSelectExercise(action.exercise)
        }
    }

    private fun onSelectExercise(exercise: ExerciseEntity) {
        viewModelScope.launch {
            _effect.send(HistoryDetailEffect.ExerciseSelected(exercise))
        }
    }
}