package com.kenji.gym.tracker.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.Instant

@Entity(tableName = "set")
data class SetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val exerciseId: Long,
    val reps: Int?,
    val weight: Double,
    val date: Long = Instant.now().toEpochMilli()
)