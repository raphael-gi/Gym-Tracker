package com.kenji.gym.tracker.entity

import androidx.room3.ColumnTypeConverter

object Converters {
    @ColumnTypeConverter
    fun fromDayOfWeek(value: Int): DayOfWeek {
        return DayOfWeek.entries[value]
    }

    @ColumnTypeConverter
    fun toDayOfWeek(value: DayOfWeek): Int {
        return value.ordinal
    }
}
