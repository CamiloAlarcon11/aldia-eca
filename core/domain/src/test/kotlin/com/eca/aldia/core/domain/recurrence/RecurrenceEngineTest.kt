package com.eca.aldia.core.domain.recurrence

import com.eca.aldia.core.domain.model.Recurrence
import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.Month
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test

class RecurrenceEngineTest {

    private fun dt(y: Int, m: Int, d: Int, h: Int = 9, min: Int = 0) = LocalDateTime.of(y, m, d, h, min)

    /** Encadena nextAfter [count] veces desde el propio anchor. */
    private fun chain(anchor: LocalDateTime, rule: Recurrence, count: Int): List<LocalDateTime> {
        val out = mutableListOf<LocalDateTime>()
        var cur: LocalDateTime? = RecurrenceEngine.firstOnOrAfter(anchor, rule, anchor)
        while (cur != null && out.size < count) {
            out += cur
            cur = RecurrenceEngine.nextAfter(anchor, rule, cur)
        }
        return out
    }

    // --- Una vez ---

    @Test
    fun once_returnsAnchorOnlyWhileItIsInTheFuture() {
        val anchor = dt(2026, 12, 25)
        assertEquals(anchor, RecurrenceEngine.nextAfter(anchor, Recurrence.Once, dt(2026, 12, 24)))
        assertNull(RecurrenceEngine.nextAfter(anchor, Recurrence.Once, anchor))
        assertNull(RecurrenceEngine.nextAfter(anchor, Recurrence.Once, dt(2027, 1, 1)))
    }

    // --- Cada N días ---

    @Test
    fun everyNDays_daily() {
        val anchor = dt(2026, 12, 30)
        assertEquals(
            listOf(dt(2026, 12, 30), dt(2026, 12, 31), dt(2027, 1, 1)),
            chain(anchor, Recurrence.EveryNDays(1), 3),
        )
    }

    @Test
    fun everyNDays_keepsTheGridFromTheAnchor() {
        val anchor = dt(2026, 12, 1)
        val rule = Recurrence.EveryNDays(3)
        // Ocurrencias: 1, 4, 7, 10... Desde el 5 a las 00:00, la siguiente es el 7.
        assertEquals(dt(2026, 12, 7), RecurrenceEngine.nextAfter(anchor, rule, dt(2026, 12, 5, 0, 0)))
        // Desde el propio 4 a las 9:00 (estrictamente después) es el 7.
        assertEquals(dt(2026, 12, 7), RecurrenceEngine.nextAfter(anchor, rule, dt(2026, 12, 4)))
    }

    // --- Semanal ---

    @Test
    fun weekly_multipleDays() {
        val rule = Recurrence.Weekly(setOf(DayOfWeek.MONDAY, DayOfWeek.THURSDAY))
        val anchor = dt(2026, 12, 21) // lunes
        assertEquals(
            listOf(dt(2026, 12, 21), dt(2026, 12, 24), dt(2026, 12, 28), dt(2026, 12, 31)),
            chain(anchor, rule, 4),
        )
    }

    @Test
    fun weekly_anchorOnANonMatchingDayIsNotAnOccurrence() {
        val rule = Recurrence.Weekly(setOf(DayOfWeek.FRIDAY))
        val anchor = dt(2026, 12, 22) // martes
        assertEquals(dt(2026, 12, 25), RecurrenceEngine.firstOnOrAfter(anchor, rule, anchor))
    }

    // --- Mensual ---

    @Test
    fun monthly_day31_usesLastDayOfShortMonths_withoutDrift() {
        val anchor = dt(2027, 1, 31)
        assertEquals(
            listOf(dt(2027, 1, 31), dt(2027, 2, 28), dt(2027, 3, 31), dt(2027, 4, 30), dt(2027, 5, 31)),
            chain(anchor, Recurrence.Monthly(31), 5),
        )
    }

    @Test
    fun monthly_day31_inLeapYearFebruaryUsesThe29th() {
        val anchor = dt(2028, 1, 31)
        assertEquals(dt(2028, 2, 29), RecurrenceEngine.nextAfter(anchor, Recurrence.Monthly(31), dt(2028, 1, 31)))
    }

    @Test
    fun monthly_crossesYearEnd() {
        val anchor = dt(2026, 11, 15)
        assertEquals(
            listOf(dt(2026, 11, 15), dt(2026, 12, 15), dt(2027, 1, 15)),
            chain(anchor, Recurrence.Monthly(15), 3),
        )
    }

    @Test
    fun monthly_laterTimeSameDayIsStillAvailable() {
        val anchor = dt(2026, 12, 15, 18, 30)
        val rule = Recurrence.Monthly(15)
        assertEquals(dt(2026, 12, 15, 18, 30), RecurrenceEngine.nextAfter(anchor, rule, dt(2026, 12, 15, 8, 0)))
        assertEquals(dt(2027, 1, 15, 18, 30), RecurrenceEngine.nextAfter(anchor, rule, dt(2026, 12, 15, 18, 30)))
    }

    // --- Anual ---

    @Test
    fun yearly_feb29_usesThe28thInCommonYears() {
        val anchor = dt(2028, 2, 29)
        val rule = Recurrence.Yearly(Month.FEBRUARY, 29)
        assertEquals(
            listOf(dt(2028, 2, 29), dt(2029, 2, 28), dt(2030, 2, 28), dt(2031, 2, 28), dt(2032, 2, 29)),
            chain(anchor, rule, 5),
        )
    }

    @Test
    fun yearly_regularDate() {
        val anchor = dt(2026, 3, 10)
        assertEquals(dt(2027, 3, 10), RecurrenceEngine.nextAfter(anchor, Recurrence.Yearly(Month.MARCH, 10), dt(2026, 12, 22)))
    }

    // --- Antes del anchor y rangos ---

    @Test
    fun beforeTheAnchor_theFirstOccurrenceIsTheAnchorDay() {
        val anchor = dt(2027, 1, 15)
        assertEquals(anchor, RecurrenceEngine.nextAfter(anchor, Recurrence.Monthly(15), dt(2020, 1, 1)))
    }

    @Test
    fun occurrencesBetween_isInclusiveExclusive() {
        val anchor = dt(2026, 12, 1)
        val list = RecurrenceEngine.occurrencesBetween(
            anchor, Recurrence.EveryNDays(1), dt(2026, 12, 22), dt(2026, 12, 25),
        )
        assertEquals(listOf(dt(2026, 12, 22), dt(2026, 12, 23), dt(2026, 12, 24)), list)
    }

    @Test
    fun occurrencesBetween_rejectsHugeOrInvertedRanges() {
        val a = dt(2026, 1, 1)
        assertThrows(IllegalArgumentException::class.java) {
            RecurrenceEngine.occurrencesBetween(a, Recurrence.Once, dt(2026, 1, 1), dt(2028, 1, 1))
        }
        assertThrows(IllegalArgumentException::class.java) {
            RecurrenceEngine.occurrencesBetween(a, Recurrence.Once, dt(2026, 2, 1), dt(2026, 1, 1))
        }
    }

    @Test
    fun occurrencesBetween_emptyForOnceOutsideRange() {
        val anchor = dt(2026, 12, 25)
        assertEquals(
            emptyList<LocalDateTime>(),
            RecurrenceEngine.occurrencesBetween(anchor, Recurrence.Once, dt(2027, 1, 1), dt(2027, 1, 8)),
        )
    }
}
