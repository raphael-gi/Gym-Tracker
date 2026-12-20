package com.kenji.gym.tracker.util

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.math.floor
import kotlin.math.round

object Formatter {
    /**
     * Formats a [Double] to the [String] representation of an [Int] if possible
     */
    fun formatDecimal(value: Double): String {
        if (floor(value) == value) {
            return value.toInt().toString()
        }

        return (round(value * 100) / 100).toString()
    }

    fun formatDayMonthYear(dateTime: Long) = formatDate(dateTime, "dd.MM.yyyy")
    fun formatDayMonth(dateTime: Long) = formatDate(dateTime, "dd.MM")

    private fun formatDate(dateTime: Long, pattern: String): String {
        val formatter = DateTimeFormatter.ofPattern(pattern).withZone(ZoneId.systemDefault())
        return formatter.format(Instant.ofEpochMilli(dateTime))
    }
}
