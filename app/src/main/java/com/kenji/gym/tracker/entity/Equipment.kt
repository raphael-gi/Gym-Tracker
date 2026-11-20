package com.kenji.gym.tracker.entity

enum class Equipment {
    BARBELL,
    DUMBBELL,
    CABLE,
    MACHINE,
    BODYWEIGHT;

    override fun toString(): String {
        return name.lowercase().replaceFirstChar { it.uppercase() }
    }
}