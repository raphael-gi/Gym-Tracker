package com.kenji.gym.tracker.db.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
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
    fun getExercises(query: String, muscleGroup: MuscleGroup?): Flow<List<ExerciseEntity>>

    @Transaction
    @Query("SELECT * FROM exercise WHERE id = :id")
    fun getExerciseById(id: Long): Flow<ExerciseEntity>

    @Upsert
    suspend fun upsertExercise(exercise: ExerciseEntity)
}
