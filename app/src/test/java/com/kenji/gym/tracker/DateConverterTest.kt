package com.kenji.gym.tracker

import com.kenji.gym.tracker.util.DateConverter
import io.mockk.every
import io.mockk.mockkStatic
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.ZoneId

class DateConverterTest {
    companion object {
        private val cet = ZoneId.of("CET")
    }

    @Test
    fun `date is converted to midnight`() {
        mockkStatic(ZoneId::class)
        every { ZoneId.systemDefault() } returns cet

        val time = 1797595200000L

        assertEquals(1797548400000L, DateConverter.normalizeToDay(time))
    }

    @Test
    fun `date is converted to end of day`() {
        mockkStatic(ZoneId::class)
        every { ZoneId.systemDefault() } returns cet

        val time = 1797595200000L

        val (_, end) = DateConverter.normalizeToDaySpan(time)

        assertEquals(1797634800000L, end)
    }
}