package com.kenji.gym.tracker.data.db.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Query
import androidx.room3.Upsert
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.SetEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SetDao {
    @Query(
        """
        SELECT *
        FROM `set`
        WHERE `set`.exerciseId = :exerciseId
        AND DATE(DATETIME(`set`.date / 1000, 'unixepoch')) < DATE('now')
        ORDER BY `set`.date DESC
    """
    )
    fun getHistory(exerciseId: Long): Flow<List<SetEntity>>

    @Query(
        """
        SELECT *
        FROM `set`
        WHERE `set`.exerciseId = :exerciseId
        AND DATE(DATETIME(`set`.date / 1000, 'unixepoch')) = DATE('now')
        ORDER BY `set`.date
    """
    )
    fun getToday(exerciseId: Long): Flow<List<SetEntity>>

    @Query(
        """
        SELECT *
        FROM `set`
        JOIN exercise ON exercise.id = `set`.exerciseId
        WHERE `set`.date >= :start AND `set`.date <= :end
        ORDER BY `set`.date
    """
    )
    fun getDay(start: Long, end: Long): Flow<Map<ExerciseEntity, List<SetEntity>>>

    @Upsert
    suspend fun upsertSet(set: SetEntity)

    @Delete
    suspend fun deleteSet(set: SetEntity)
}
