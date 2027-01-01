package com.kenji.gym.tracker.data.db.dao

import androidx.room3.Dao
import androidx.room3.MapColumn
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
    fun getExercises(
        query: String = "",
        muscleGroup: MuscleGroup? = null
    ): Flow<List<ExerciseEntity>>

    @Query(
        """
        SELECT *
        FROM exercise
        WHERE name LIKE '%' || :query || '%'
    """
    )
    fun getExercisesByMuscleGroup(
        query: String = "",
    ): Flow<Map<@MapColumn("muscleGroup") MuscleGroup, List<ExerciseEntity>>>

    @Transaction
    @Query("SELECT * FROM exercise WHERE id = :id")
    fun getExerciseById(id: Long): Flow<ExerciseEntity>

    @Upsert
    suspend fun upsertExercise(exercise: ExerciseEntity)
}
