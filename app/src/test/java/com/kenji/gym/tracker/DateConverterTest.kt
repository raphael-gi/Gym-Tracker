package com.kenji.gym.tracker

import com.kenji.gym.tracker.util.DateConverter
import org.junit.Assert.assertEquals
import org.junit.Test

class DateConverterTest {
    @Test
    fun `date is converted to midnight`() {
        val time = 1797595200000L

        assertEquals(1797548400000L, DateConverter.normalizeToDay(time))
    }

    @Test
    fun `date is converted to end of day`() {
        val time = 1797595200000L

        val (_, end) = DateConverter.normalizeToDaySpan(time)

        assertEquals(1797634800000L, end)
    }
}