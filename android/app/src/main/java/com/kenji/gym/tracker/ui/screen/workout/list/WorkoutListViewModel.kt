package com.kenji.gym.tracker.ui.screen.workout.list

import androidx.appstate.transform.transform
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kenji.gym.tracker.data.db.dao.WorkoutDao
import com.kenji.gym.tracker.entity.DayOfWeek
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WorkoutListViewModel @Inject constructor(dao: WorkoutDao) : ViewModel() {
    val state by transform(initialValue = WorkoutListState(), scope = viewModelScope) {
        val days by remember {
            dao.getExercisesOfDays().map {
                val days = it.toMutableMap()

                for (i in 0..6) {
                    days.putIfAbsent(i, emptyList())
                }

                return@map days
            }
        }.collectAsState(null)

        WorkoutListState(days = days)
    }

    private val _effect = Channel<ExerciseListEffect>()
    val effect = _effect.receiveAsFlow()

    fun onAction(action: WorkoutListAction) {
        when (action) {
            is WorkoutListAction.SelectWorkout -> onSelectWorkout(action.dayOfWeek)
        }
    }

    private fun onSelectWorkout(dayOfWeek: DayOfWeek) {
        viewModelScope.launch {
            _effect.send(ExerciseListEffect.WorkoutSelected(dayOfWeek))
        }
    }
}