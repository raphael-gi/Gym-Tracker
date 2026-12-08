package com.kenji.gym.tracker.entity

import androidx.room3.Entity
import androidx.room3.PrimaryKey
import com.kenji.gym.tracker.util.Formatter
import java.time.Instant

@Entity(tableName = "set")
data class SetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val exerciseId: Long,
    val weight: Double,
    val reps: Int? = null,
    val date: Long = Instant.now().toEpochMilli()
) {
    override fun toString(): String {
        val displayReps = reps?.let { "x $it" } ?: ""
        return "${Formatter.formatDecimal(weight)} kg $displayReps"
    }
}