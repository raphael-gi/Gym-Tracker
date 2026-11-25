package com.kenji.gym.tracker.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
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

    @Upsert
    suspend fun upsertSet(set: SetEntity)

    @Delete
    suspend fun deleteSet(set: SetEntity)
}
