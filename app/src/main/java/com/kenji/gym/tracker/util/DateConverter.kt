package com.kenji.gym.tracker.util

import com.kenji.gym.tracker.entity.DayOfWeek
import java.time.Instant
import java.time.ZoneId
import java.util.TimeZone

object DateConverter {
    private val TIME_ZONE = TimeZone.getTimeZone(ZoneId.systemDefault())
    private const val MILLIS_PER_DAY = 86_400_000L

    fun normalizeToDay(time: Long): Long {
        val offset = TIME_ZONE.getOffset(time)
        val offsetAtTimestamp = TIME_ZONE.getOffset(time)

        val localTime = time + offset
        val localMidnight = Math.floorDiv(localTime, MILLIS_PER_DAY) * MILLIS_PER_DAY

        val approxUtcMidnight = localMidnight - offsetAtTimestamp

        val offsetAtMidnight = TIME_ZONE.getOffset(approxUtcMidnight)
        return localMidnight - offsetAtMidnight
    }

    fun normalizeToDaySpan(time: Long): Pair<Long, Long> {
        val start = normalizeToDay(time)
        val end = start + MILLIS_PER_DAY

        return Pair(start, end)
    }

    fun dayOfWeek(time: Long): DayOfWeek {
        val dayOfWeek = Instant.ofEpochMilli(time)
            .atZone(TIME_ZONE.toZoneId())
            .dayOfWeek

        return DayOfWeek.entries[dayOfWeek.ordinal]
    }
}