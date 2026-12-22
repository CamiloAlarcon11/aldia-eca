package com.eca.aldia.core.data.mapper

import com.eca.aldia.core.domain.model.AlertOffset
import com.eca.aldia.core.domain.model.BillInfo
import com.eca.aldia.core.domain.model.Category
import com.eca.aldia.core.domain.model.Money
import com.eca.aldia.core.domain.model.Occurrence
import com.eca.aldia.core.domain.model.OccurrenceStatus
import com.eca.aldia.core.domain.model.Payment
import com.eca.aldia.core.domain.model.Recurrence
import com.eca.aldia.core.domain.model.Reminder
import com.eca.aldia.core.domain.model.ReminderKind
import java.time.LocalDateTime
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class MappersTest {

    private val due = LocalDateTime.of(2026, 12, 25, 9, 0)

    @Test
    fun category_roundTrip() {
        val c = Category(id = 3, name = "Hogar", isBuiltIn = true)
        assertEquals(c, c.toEntity().toDomain())
    }

    @Test
    fun bill_roundTripKeepsAllBillData() {
        val r = Reminder(
            id = 7,
            kind = ReminderKind.BILL,
            title = "Energía",
            firstDueAt = due,
            recurrence = Recurrence.Monthly(31),
            alerts = listOf(AlertOffset(4_320), AlertOffset(0)),
            categoryId = 2,
            notes = "Cuenta 123",
            billInfo = BillInfo("Enel", Money.ofPesos(120_000), isAmountApproximate = true),
        )
        assertEquals(r, r.toEntity().toDomain())
    }

    @Test
    fun bill_withoutDetailsComesBackWithEmptyBillInfo() {
        val r = Reminder(kind = ReminderKind.BILL, title = "Agua", firstDueAt = due, billInfo = BillInfo())
        assertEquals(r, r.toEntity().toDomain())
    }

    @Test
    fun activity_roundTripHasNoBillInfo() {
        val r = Reminder(kind = ReminderKind.ACTIVITY, title = "Regar plantas", firstDueAt = due)
        val back = r.toEntity().toDomain()
        assertEquals(r, back)
        assertNull(back.billInfo)
    }

    @Test
    fun occurrence_roundTrip_openAndCompleted() {
        val open = Occurrence(id = 1, reminderId = 7, dueAt = due, snoozedUntil = due.plusHours(1))
        val done = Occurrence(
            id = 2, reminderId = 7, dueAt = due, status = OccurrenceStatus.COMPLETED,
            amount = Money.ofPesos(98_500), completedAt = due.minusDays(1),
        )
        assertEquals(open, open.toEntity().toDomain())
        assertEquals(done, done.toEntity().toDomain())
    }

    @Test
    fun payment_roundTrip_withAndWithoutReminder() {
        val p = Payment(id = 1, reminderId = 7, title = "Claro", amount = Money.ofPesos(65_000), paidAt = due)
        assertEquals(p, p.toEntity().toDomain())
        val orphan = p.copy(reminderId = null)
        assertEquals(orphan, orphan.toEntity().toDomain())
    }

    @Test
    fun newDomainObjectsKeepIdZeroSoRoomAssignsOne() {
        val r = Reminder(kind = ReminderKind.ACTIVITY, title = "x", firstDueAt = due)
        assertEquals(0L, r.toEntity().id)
    }
}
