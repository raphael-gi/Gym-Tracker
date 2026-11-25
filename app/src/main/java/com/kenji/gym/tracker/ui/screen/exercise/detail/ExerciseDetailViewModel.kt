package com.kenji.gym.tracker.ui.screen.exercise.detail

import androidx.appstate.transform.transform
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kenji.gym.tracker.db.dao.ExerciseDao
import com.kenji.gym.tracker.db.dao.SetDao
import com.kenji.gym.tracker.entity.SetEntity
import com.kenji.gym.tracker.ui.Route
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.time.ZoneId
import java.util.TimeZone

@HiltViewModel(assistedFactory = ExerciseDetailViewModel.Factory::class)
class ExerciseDetailViewModel @AssistedInject constructor(
    private val exerciseDao: ExerciseDao,
    private val setDao: SetDao,
    @Assisted private val navKey: Route.Exercise
) : ViewModel() {
    companion object {
        private const val MILLIS_PER_DAY = 86_400_000L
        private val TIME_ZONE = TimeZone.getTimeZone(ZoneId.systemDefault())
    }

    @AssistedFactory
    interface Factory {
        fun create(navKey: Route.Exercise): ExerciseDetailViewModel
    }

    val state by transform(
        initialValue = ExerciseDetailState(),
        scope = viewModelScope
    ) {
        val exerciseId = navKey.id

        val exercise by remember(exerciseId) {
            exerciseDao.getExerciseById(exerciseId)
        }.collectAsState(null)

        val sets by remember(exerciseId) { setDao.getToday(exerciseId) }.collectAsState(null)

        val history by remember(exerciseId) {
            setDao.getHistory(exerciseId).map {
                it.groupBy { set ->
                    val offset = TIME_ZONE.getOffset(set.date)
                    val offsetAtTimestamp = TIME_ZONE.getOffset(set.date)

                    val localTime = set.date + offset
                    val localMidnight = Math.floorDiv(localTime, MILLIS_PER_DAY) * MILLIS_PER_DAY

                    val approxUtcMidnight = localMidnight - offsetAtTimestamp

                    val offsetAtMidnight = TIME_ZONE.getOffset(approxUtcMidnight)
                    localMidnight - offsetAtMidnight
                }
            }
        }.collectAsState(null)

        ExerciseDetailState(exercise = exercise, sets = sets, history = history)
    }

    fun onAction(action: ExerciseDetailAction) {
        when (action) {
            ExerciseDetailAction.AddSet -> onAddSet()
            is ExerciseDetailAction.SetWeight -> onSetWeight(action.set, action.weight)
            is ExerciseDetailAction.SetReps -> onSetReps(action.set, action.reps)
            is ExerciseDetailAction.DeleteSet -> onDeleteSet(action.set)
        }
    }

    private fun onAddSet() {
        val latestSet = state.sets?.lastOrNull()
            ?: state.history?.maxByOrNull { it.key }?.value?.lastOrNull()

        val set = SetEntity(
            exerciseId = navKey.id,
            weight = latestSet?.weight ?: 0.0,
        )

        viewModelScope.launch {
            setDao.upsertSet(set)
        }
    }

    private fun onSetWeight(set: SetEntity, weight: String) {
        val set = set.copy(weight = weight.toDoubleOrNull() ?: return)

        viewModelScope.launch {
            setDao.upsertSet(set)
        }
    }

    private fun onSetReps(set: SetEntity, reps: String) {
        val set = set.copy(reps = reps.toIntOrNull())

        viewModelScope.launch {
            setDao.upsertSet(set)
        }
    }

    private fun onDeleteSet(set: SetEntity) {
        viewModelScope.launch {
            setDao.deleteSet(set)
        }
    }
}