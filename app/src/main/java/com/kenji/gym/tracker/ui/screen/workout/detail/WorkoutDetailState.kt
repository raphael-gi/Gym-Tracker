package com.kenji.gym.tracker.ui.screen.workout.detail

import com.kenji.gym.tracker.entity.DayOfWeek
import com.kenji.gym.tracker.entity.ExerciseEntity

data class WorkoutDetailState(
    val dayOfWeek: DayOfWeek,
    val exercises: List<ExerciseEntity>? = null,
)

sealed interface WorkoutDetailAction {
    data object AddExercise : WorkoutDetailAction
    data class DeleteExercise(val exercise: ExerciseEntity) : WorkoutDetailAction
    data class SelectExercise(val exercise: ExerciseEntity) : WorkoutDetailAction
    data class Reorder(val exerciseId: Long, val from: Int, val to: Int) : WorkoutDetailAction
}

sealed interface WorkoutDetailEffect {
    data class AddExercise(val dayOfWeek: DayOfWeek) : WorkoutDetailEffect
    data class ExerciseSelected(val exercise: ExerciseEntity) : WorkoutDetailEffect
}
