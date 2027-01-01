package com.kenji.gym.tracker.ui.screen.exercise.list

import androidx.compose.foundation.text.input.TextFieldState
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup

data class ExerciseListState(
    val exercises: List<ExerciseEntity>? = null,
    val queryState: TextFieldState = TextFieldState(),
    val muscleGroup: MuscleGroup? = null,
)

sealed interface ExerciseListAction {
    data class SelectExercise(val exercise: ExerciseEntity) : ExerciseListAction
    data class SelectMuscleGroup(val muscleGroup: MuscleGroup?) : ExerciseListAction
    data object AddExercise : ExerciseListAction
}

sealed interface ExerciseListEffect {
    data class ExerciseSelected(val exercise: ExerciseEntity) : ExerciseListEffect
    data object AddExercise : ExerciseListEffect
}
