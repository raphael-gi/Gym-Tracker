package com.kenji.gym.tracker.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "exercise")
data class ExerciseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val name: String,
    val description: String?,
    val muscleGroup: MuscleGroup,
    val equipment: Equipment,
)