package com.kenji.gym.tracker.di

import android.content.Context
import com.kenji.gym.tracker.data.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object Module {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }

    @Provides
    @Singleton
    fun provideSetDao(database: AppDatabase) = database.setDao()

    @Provides
    @Singleton
    fun provideExerciseDao(database: AppDatabase) = database.exerciseDao()

    @Provides
    @Singleton
    fun provideWorkoutDao(database: AppDatabase) = database.workoutDao()
}
