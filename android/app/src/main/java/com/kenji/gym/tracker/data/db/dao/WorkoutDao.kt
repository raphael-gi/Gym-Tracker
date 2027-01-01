package com.kenji.gym.tracker.data.db.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.MapColumn
import androidx.room3.Query
import androidx.room3.Transaction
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
        ORDER BY workout_exercise.`order`
    """
    )
    fun getExercisesOfDay(dayOfWeek: Int): Flow<List<ExerciseEntity>>

    @Query("SELECT * FROM workout_exercise WHERE dayOfWeek = :dayOfWeek")
    fun getWorkoutExercises(dayOfWeek: Int): Flow<List<WorkoutExerciseEntity>>

    @Delete
    suspend fun delete(workoutExercise: WorkoutExerciseEntity)

    @Insert
    suspend fun create(workoutExercise: WorkoutExerciseEntity)

    @Transaction
    suspend fun reorder(workoutExercise: WorkoutExerciseEntity, to: Int) {
        val dayOfWeek = workoutExercise.dayOfWeek
        val from = workoutExercise.order

        if (from > to) {
            reorderUp(dayOfWeek, from, to)
        } else {
            reorderDown(dayOfWeek, to)
        }

        setOrder(dayOfWeek, workoutExercise.exerciseId, to)
    }

    @Query(
        """
        UPDATE workout_exercise
        SET `order` = :to
        WHERE exerciseId = :exerciseId AND dayOfWeek = :dayOfWeek
    """
    )
    fun setOrder(dayOfWeek: Int, exerciseId: Long, to: Int)

    @Query(
        """
        UPDATE workout_exercise
        SET `order` = `order` + 1
        WHERE `order` >= :to AND `order` < :from
        AND dayOfWeek = :dayOfWeek
    """
    )
    fun reorderUp(dayOfWeek: Int, from: Int, to: Int)

    @Query(
        """
        UPDATE workout_exercise
        SET `order` = `order` - 1
        WHERE `order` > :to
        AND dayOfWeek = :dayOfWeek
    """
    )
    fun reorderDown(dayOfWeek: Int, to: Int)
}