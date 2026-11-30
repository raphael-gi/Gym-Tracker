package com.kenji.gym.tracker.entity

enum class DayOfWeek {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    override fun toString(): String {
        return name.lowercase().replaceFirstChar { it.uppercase() }
    }
}