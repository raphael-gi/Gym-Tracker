package com.kenji.gym.tracker.db.dao

import androidx.room3.Dao
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Upsert
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup
import kotlinx.coroutines.flow.Flow

@Dao
interface ExerciseDao {
    @Query(
        """
        SELECT *
        FROM exercise
        WHERE name LIKE '%' || :query || '%'
        AND :muscleGroup IS NULL OR exercise.muscleGroup = :muscleGroup
    """
    )
    fun getExercises(query: String = "", muscleGroup: MuscleGroup? = null): Flow<List<ExerciseEntity>>

    @Transaction
    @Query("SELECT * FROM exercise WHERE id = :id")
    fun getExerciseById(id: Long): Flow<ExerciseEntity>

    @Upsert
    suspend fun upsertExercise(exercise: ExerciseEntity)
}
