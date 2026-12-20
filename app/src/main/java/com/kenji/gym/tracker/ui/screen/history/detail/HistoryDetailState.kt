package com.kenji.gym.tracker.ui.screen.history.detail

import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.SetEntity

data class HistoryDetailState(
    val exerciseSets: Map<ExerciseEntity, List<SetEntity>>? = null,
    val date: Long
)

sealed interface HistoryDetailAction {
    data class SelectExercise(val exercise: ExerciseEntity) : HistoryDetailAction
}

sealed interface HistoryDetailEffect {
    data class ExerciseSelected(val exercise: ExerciseEntity) : HistoryDetailEffect
}
