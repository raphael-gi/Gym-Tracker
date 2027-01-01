package com.kenji.gym.tracker.data.db

import android.content.Context
import androidx.room3.ColumnTypeConverters
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import com.kenji.gym.tracker.data.db.dao.ExerciseDao
import com.kenji.gym.tracker.data.db.dao.SetDao
import com.kenji.gym.tracker.data.db.dao.WorkoutDao
import com.kenji.gym.tracker.entity.Converters
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.SetEntity
import com.kenji.gym.tracker.entity.WorkoutExerciseEntity

@Database(
    entities = [
        ExerciseEntity::class,
        SetEntity::class,
        WorkoutExerciseEntity::class,
    ],
    version = 1
)
@ColumnTypeConverters(Converters::class)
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
