package com.kenji.gym.tracker.ui.screen.exercise.detail

import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.SetEntity

data class ExerciseDetailState(
    val exercise: ExerciseEntity? = null,
    val sets: List<SetEntity> = emptyList(),
    val history: Map<Long, List<SetEntity>> = emptyMap(),
)

sealed interface ExerciseDetailAction {
    data object AddSet : ExerciseDetailAction
    data class SetWeight(val set: SetEntity, val weight: String) : ExerciseDetailAction
    data class SetReps(val set: SetEntity, val reps: String) : ExerciseDetailAction
    data class DeleteSet(val set: SetEntity) : ExerciseDetailAction
}
