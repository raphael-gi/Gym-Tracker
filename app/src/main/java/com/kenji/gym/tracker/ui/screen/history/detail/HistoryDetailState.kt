package com.kenji.gym.tracker.ui.screen.history.detail

import androidx.compose.foundation.text.input.TextFieldState
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup

data class HistoryDetailState(
    val exercises: List<ExerciseEntity>? = null,
    val queryState: TextFieldState = TextFieldState(),
    val muscleGroup: MuscleGroup? = null,
)

sealed interface HistoryDetailAction {
    data class SelectExercise(val exercise: ExerciseEntity) : HistoryDetailAction
    data class SelectMuscleGroup(val muscleGroup: MuscleGroup?) : HistoryDetailAction
    data object AddExercise : HistoryDetailAction
}

sealed interface HistoryDetailEffect {
    data class ExerciseSelected(val exercise: ExerciseEntity) : HistoryDetailEffect
    data object AddExercise : HistoryDetailEffect
}
