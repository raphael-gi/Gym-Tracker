package com.kenji.gym.tracker.entity

import androidx.room3.Entity
import androidx.room3.Index

@Entity(
    tableName = "workout_exercise",
    primaryKeys = ["dayOfWeek", "exerciseId"],
    indices = [Index("dayOfWeek", "order"), Index("dayOfWeek", "exerciseId")]
)
data class WorkoutExerciseEntity(
    val order: Int,
    val dayOfWeek: Int,
    val exerciseId: Long
)