package com.kenji.gym.tracker.entity

enum class MuscleGroup {
    BACK,
    CHEST,
    LEGS,
    ARMS,
    SHOULDERS,
    CORE;

    override fun toString(): String {
        return name.lowercase().replaceFirstChar { it.uppercase() }
    }
}