package com.kenji.gym.tracker.ui.screen.workout.list

import com.kenji.gym.tracker.entity.DayOfWeek
import com.kenji.gym.tracker.entity.ExerciseEntity

data class WorkoutListState(
    val days: Map<Int, List<ExerciseEntity>>? = null,
)

sealed interface WorkoutListAction {
    data class SelectWorkout(val dayOfWeek: DayOfWeek) : WorkoutListAction
}

sealed interface ExerciseListEffect {
    data class WorkoutSelected(val dayOfWeek: DayOfWeek) : ExerciseListEffect
}
