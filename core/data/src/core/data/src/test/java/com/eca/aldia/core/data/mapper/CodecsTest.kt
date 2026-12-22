package com.eca.aldia.core.data.mapper

import com.eca.aldia.core.domain.model.AlertOffset
import com.eca.aldia.core.domain.model.Recurrence
import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.Month
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class CodecsTest {

    private val rules = listOf(
        Recurrence.Once,
        Recurrence.EveryNDays(1),
        Recurrence.EveryNDays(45),
        Recurrence.Weekly(setOf(DayOfWeek.THURSDAY, DayOfWeek.MONDAY)),
        Recurrence.Monthly(31),
        Recurrence.Yearly(Month.FEBRUARY, 29),
    )

    @Test
    fun recurrence_roundTripsEveryRule() {
        rules.forEach { assertEquals(it, RecurrenceCodec.decode(RecurrenceCodec.encode(it))) }
    }

    @Test
    fun recurrence_weeklyEncodingIsStableRegardlessOfSetOrder() {
        val a = Recurrence.Weekly(setOf(DayOfWeek.THURSDAY, DayOfWeek.MONDAY))
        val b = Recurrence.Weekly(setOf(DayOfWeek.MONDAY, DayOfWeek.THURSDAY))
        assertEquals("WEEK:MONDAY,THURSDAY", RecurrenceCodec.encode(a))
        assertEquals(RecurrenceCodec.encode(a), RecurrenceCodec.encode(b))
    }

    @Test
    fun recurrence_corruptTextIsRejected() {
        listOf("", "NOPE", "DAYS", "DAYS:x", "DAYS:0", "WEEK:FUNDAY", "MONTH:40", "YEAR:FEBRUARY", "YEAR:APRIL:31")
            .forEach { bad ->
                assertThrows(bad, IllegalArgumentException::class.java) { RecurrenceCodec.decode(bad) }
            }
    }

    @Test
    fun alerts_roundTrip() {
        val alerts = listOf(AlertOffset(4_320), AlertOffset(0))
        assertEquals("4320,0", AlertsCodec.encode(alerts))
        assertEquals(alerts, AlertsCodec.decode("4320,0"))
    }

    @Test
    fun dateTime_roundTripDropsFractionsAndKeepsFixedWidth() {
        val date = LocalDateTime.of(2026, 12, 5, 9, 0)
        assertEquals("2026-12-05T09:00:00", DateTimeCodec.encode(date))
        assertEquals(date, DateTimeCodec.decode("2026-12-05T09:00:00"))
    }

    @Test
    fun dateTime_textOrderMatchesChronologicalOrder() {
        val dates = listOf(
            LocalDateTime.of(2026, 12, 5, 9, 0),
            LocalDateTime.of(2026, 12, 5, 9, 0, 30),
            LocalDateTime.of(2026, 12, 5, 9, 1),
            LocalDateTime.of(2026, 12, 25, 0, 0),
            LocalDateTime.of(2027, 1, 1, 0, 0),
        )
        val sortedByText = dates.shuffled().sortedBy { DateTimeCodec.encode(it) }
        assertEquals(dates, sortedByText)
        assertTrue(DateTimeCodec.encode(dates[0]) < DateTimeCodec.encode(dates[4]))
    }
}
