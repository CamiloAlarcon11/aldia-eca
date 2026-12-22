package com.eca.aldia.core.domain.model

import java.time.LocalDateTime
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class ReminderTest {

    private val start = LocalDateTime.of(2026, 12, 25, 9, 0)

    private fun reminder(
        kind: ReminderKind = ReminderKind.ACTIVITY,
        title: String = "Regar plantas",
        alerts: List<AlertOffset> = AlertOffset.defaultsFor(kind),
        billInfo: BillInfo? = null,
    ) = Reminder(kind = kind, title = title, firstDueAt = start, alerts = alerts, billInfo = billInfo)

    @Test
    fun billDefaults_threeDaysBeforeAndSameDay() {
        val alerts = reminder(kind = ReminderKind.BILL, title = "Energía").alerts
        assertEquals(listOf(AlertOffset(4_320), AlertOffset(0)), alerts)
    }

    @Test
    fun otherKindsDefault_toSingleAlertAtTime() {
        assertEquals(listOf(AlertOffset.AT_TIME), reminder(ReminderKind.ACTIVITY).alerts)
        assertEquals(listOf(AlertOffset.AT_TIME), reminder(ReminderKind.IMPORTANT_DATE, "Cita").alerts)
    }

    @Test
    fun blankTitle_isRejected() {
        assertThrows(IllegalArgumentException::class.java) { reminder(title = "   ") }
    }

    @Test
    fun longTitle_isRejected() {
        assertThrows(IllegalArgumentException::class.java) { reminder(title = "x".repeat(81)) }
    }

    @Test
    fun alerts_cannotBeEmptyOrDuplicated() {
        assertThrows(IllegalArgumentException::class.java) { reminder(alerts = emptyList()) }
        assertThrows(IllegalArgumentException::class.java) {
            reminder(alerts = listOf(AlertOffset(0), AlertOffset(0)))
        }
    }

    @Test
    fun billInfo_onlyForBills() {
        reminder(kind = ReminderKind.BILL, title = "Agua", billInfo = BillInfo(provider = "Acueducto"))
        assertThrows(IllegalArgumentException::class.java) { reminder(billInfo = BillInfo()) }
    }

    @Test
    fun alertOffset_rejectsNegative() {
        assertThrows(IllegalArgumentException::class.java) { AlertOffset(-1) }
    }
}
