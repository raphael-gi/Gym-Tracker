package com.kenji.gym.tracker.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "exercise")
data class ExerciseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val name: String,
    val description: String?,
    val muscleGroup: MuscleGroup,
    val equipment: Equipment,
)