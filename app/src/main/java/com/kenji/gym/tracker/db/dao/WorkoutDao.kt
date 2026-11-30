package com.kenji.gym.tracker.db.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.MapColumn
import androidx.room3.Query
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.WorkoutExerciseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutDao {
    @Query(
        """
        SELECT * FROM exercise
        JOIN workout_exercise ON workout_exercise.exerciseId = exercise.id
    """
    )
    fun getExercisesOfDays(): Flow<Map<@MapColumn(columnName = "dayOfWeek") Int, List<ExerciseEntity>>>

    @Query(
        """
        SELECT * FROM exercise
        JOIN workout_exercise ON workout_exercise.exerciseId = exercise.id
        WHERE workout_exercise.dayOfWeek = :dayOfWeek
    """
    )
    fun getExercisesOfDay(dayOfWeek: Int): Flow<List<ExerciseEntity>>

    @Query("SELECT * FROM workout_exercise WHERE dayOfWeek = :dayOfWeek")
    fun getWorkoutExercises(dayOfWeek: Int): Flow<List<WorkoutExerciseEntity>>

    @Delete
    suspend fun delete(workoutExercise: WorkoutExerciseEntity)

    @Insert
    suspend fun create(workoutExercise: WorkoutExerciseEntity)
}