package com.kenji.gym.tracker.ui.screen.exercise.selector

import androidx.compose.foundation.text.input.TextFieldState
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup

data class ExerciseSelectorState(
    val exercises: Map<MuscleGroup, List<ExerciseEntity>>? = null,
    val selected: Set<Long> = emptySet(),
    val queryState: TextFieldState = TextFieldState(),
)

sealed interface ExerciseSelectorAction {
    data class ToggleSelection(val exerciseId: Long) : ExerciseSelectorAction
}