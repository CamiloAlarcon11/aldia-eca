package com.eca.aldia.core.domain.model

import java.time.DayOfWeek
import java.time.Month
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class RecurrenceTest {

    @Test
    fun everyNDays_acceptsDailyAndRejectsOutOfRange() {
        assertEquals(1, Recurrence.EveryNDays(1).interval)
        assertThrows(IllegalArgumentException::class.java) { Recurrence.EveryNDays(0) }
        assertThrows(IllegalArgumentException::class.java) { Recurrence.EveryNDays(366) }
    }

    @Test
    fun weekly_needsAtLeastOneDay() {
        Recurrence.Weekly(setOf(DayOfWeek.MONDAY))
        assertThrows(IllegalArgumentException::class.java) { Recurrence.Weekly(emptySet()) }
    }

    @Test
    fun monthly_acceptsDay31ButNotDay32OrZero() {
        Recurrence.Monthly(31)
        assertThrows(IllegalArgumentException::class.java) { Recurrence.Monthly(32) }
        assertThrows(IllegalArgumentException::class.java) { Recurrence.Monthly(0) }
    }

    @Test
    fun yearly_validatesDayAgainstMonth() {
        Recurrence.Yearly(Month.FEBRUARY, 29)
        assertThrows(IllegalArgumentException::class.java) { Recurrence.Yearly(Month.FEBRUARY, 30) }
        assertThrows(IllegalArgumentException::class.java) { Recurrence.Yearly(Month.APRIL, 31) }
    }
}
