package com.kenji.gym.tracker.entity

import androidx.room.Entity

@Entity(tableName = "workout_exercise", primaryKeys = ["workoutId", "exerciseId"])
data class WorkoutExerciseEntity(
    val workoutId: Long,
    val exerciseId: Long
)