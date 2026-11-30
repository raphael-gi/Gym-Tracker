package com.kenji.gym.tracker.ui.screen.exercise.selector

import com.kenji.gym.tracker.entity.ExerciseEntity

data class ExerciseSelectorState(
    val exercises: List<ExerciseEntity>? = null,
    val selected: Set<Long> = emptySet()
)

sealed interface ExerciseSelectorAction {
    data class ToggleSelection(val exerciseId: Long) : ExerciseSelectorAction
}