package com.eca.aldia.core.domain.model

import java.time.LocalDateTime
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class OccurrenceTest {

    private val due = LocalDateTime.of(2026, 12, 25, 9, 0)
    private val before = due.minusHours(1)
    private val after = due.plusHours(1)

    private fun open() = Occurrence(reminderId = 1, dueAt = due)
    private fun completed() = open().copy(status = OccurrenceStatus.COMPLETED, completedAt = before)

    @Test
    fun bill_openIsUnpaidBeforeDueAndOverdueAfter() {
        assertEquals(OccurrenceState.UNPAID, open().stateFor(ReminderKind.BILL, before))
        assertEquals(OccurrenceState.OVERDUE, open().stateFor(ReminderKind.BILL, after))
    }

    @Test
    fun bill_completedIsPaid_evenBeforeDueDate() {
        assertEquals(OccurrenceState.PAID, completed().stateFor(ReminderKind.BILL, before))
    }

    @Test
    fun activity_states() {
        assertEquals(OccurrenceState.PENDING, open().stateFor(ReminderKind.ACTIVITY, after))
        assertEquals(OccurrenceState.DONE, completed().stateFor(ReminderKind.ACTIVITY, after))
        val skipped = open().copy(status = OccurrenceStatus.SKIPPED)
        assertEquals(OccurrenceState.SKIPPED, skipped.stateFor(ReminderKind.ACTIVITY, after))
    }

    @Test
    fun importantDate_isUpcomingOrSeen_neverOverdue() {
        assertEquals(OccurrenceState.UPCOMING, open().stateFor(ReminderKind.IMPORTANT_DATE, after))
        assertEquals(OccurrenceState.SEEN, completed().stateFor(ReminderKind.IMPORTANT_DATE, after))
    }

    @Test
    fun completedAt_mustMatchStatus() {
        assertThrows(IllegalArgumentException::class.java) {
            Occurrence(reminderId = 1, dueAt = due, status = OccurrenceStatus.COMPLETED)
        }
        assertThrows(IllegalArgumentException::class.java) {
            Occurrence(reminderId = 1, dueAt = due, completedAt = before)
        }
    }

    @Test
    fun closedOccurrence_cannotBeSnoozed() {
        assertThrows(IllegalArgumentException::class.java) {
            completed().copy(snoozedUntil = after)
        }
    }
}
