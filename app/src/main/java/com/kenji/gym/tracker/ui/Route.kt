package com.kenji.gym.tracker.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSerializable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
import kotlinx.serialization.serializer

@Serializable
sealed interface Route : NavKey {
    @Serializable
    data object Exercises : Route

    @Serializable
    data class Exercise(val id: Long) : Route

    @Serializable
    data class ModifyExercise(val id: Long? = null) : Route

    @Serializable
    data object Workouts : Route

    @Serializable
    data class Workout(val day: Int) : Route

    @Serializable
    data class ExerciseSelector(val day: Int) : Route

    @Serializable
    data class HistoryDetail(val date: Long) : Route
}

@Composable
fun rememberBackStack(vararg elements: Route): NavBackStack<Route> {
    return rememberSerializable(serializer = serializer()) {
        NavBackStack(*elements)
    }
}
