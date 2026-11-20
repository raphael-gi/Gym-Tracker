package com.kenji.gym.tracker.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kenji.gym.tracker.db.dao.ExerciseDao
import com.kenji.gym.tracker.db.dao.SetDao
import com.kenji.gym.tracker.db.dao.WorkoutDao
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.SetEntity
import com.kenji.gym.tracker.entity.WorkoutEntity

@Database(
    entities = [
        ExerciseEntity::class,
        SetEntity::class,
        WorkoutEntity::class,
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun setDao(): SetDao
    abstract fun exerciseDao(): ExerciseDao
    abstract fun workoutDao(): WorkoutDao

    companion object {
        private const val DATABASE_NAME = "gym-db"

        fun getDatabase(applicationContext: Context): AppDatabase {
            return Room.databaseBuilder(
                applicationContext,
                AppDatabase::class.java,
                DATABASE_NAME
            ).build()
        }
    }
}
