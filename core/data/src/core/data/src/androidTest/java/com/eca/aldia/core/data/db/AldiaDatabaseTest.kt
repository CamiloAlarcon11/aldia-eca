package com.eca.aldia.core.data.db

import android.database.sqlite.SQLiteConstraintException
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.eca.aldia.core.data.db.entity.CategoryEntity
import com.eca.aldia.core.data.db.entity.OccurrenceEntity
import com.eca.aldia.core.data.db.entity.PaymentEntity
import com.eca.aldia.core.data.db.entity.ReminderEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AldiaDatabaseTest {

    private lateinit var db: AldiaDatabase

    @Before
    fun setUp() {
        db = AldiaDatabase.inMemory(ApplicationProvider.getApplicationContext())
    }

    @After
    fun tearDown() {
        db.close()
    }

    private fun reminder(title: String = "Energía", categoryId: Long? = null, archived: Boolean = false) =
        ReminderEntity(
            kind = "BILL", title = title, firstDueAt = "2026-12-25T09:00:00", recurrence = "MONTH:25",
            alertMinutes = "4320,0", categoryId = categoryId, notes = "", billProvider = null,
            billUsualAmountCents = null, billAmountApproximate = false, isArchived = archived,
        )

    private fun occurrence(reminderId: Long, dueAt: String, status: String = "OPEN") = OccurrenceEntity(
        reminderId = reminderId, dueAt = dueAt, status = status, amountCents = null,
        completedAt = if (status == "COMPLETED") dueAt else null, snoozedUntil = null,
    )

    @Test
    fun insertAndReadReminder() = runBlocking {
        val id = db.reminderDao().insert(reminder())
        assertTrue(id > 0)
        assertEquals("Energía", db.reminderDao().getById(id)?.title)
    }

    @Test
    fun observeActive_excludesArchived() = runBlocking {
        db.reminderDao().insert(reminder("Activo"))
        db.reminderDao().insert(reminder("Archivado", archived = true))
        assertEquals(listOf("Activo"), db.reminderDao().observeActive().first().map { it.title })
    }

    @Test
    fun duplicateOccurrence_isIgnored() = runBlocking {
        val rid = db.reminderDao().insert(reminder())
        val first = db.occurrenceDao().insert(occurrence(rid, "2026-12-25T09:00:00"))
        val second = db.occurrenceDao().insert(occurrence(rid, "2026-12-25T09:00:00"))
        assertTrue(first > 0)
        assertEquals(-1L, second)
        assertEquals(1, db.occurrenceDao().getOpenByReminder(rid).size)
    }

    @Test
    fun deletingReminder_deletesItsOccurrences() = runBlocking {
        val rid = db.reminderDao().insert(reminder())
        val oid = db.occurrenceDao().insert(occurrence(rid, "2026-12-25T09:00:00"))
        db.reminderDao().deleteById(rid)
        assertNull(db.occurrenceDao().getById(oid))
    }

    @Test
    fun deletingReminder_keepsPaymentHistoryWithoutReminderId() = runBlocking {
        val rid = db.reminderDao().insert(reminder())
        db.paymentDao().insert(
            PaymentEntity(reminderId = rid, title = "Energía", amountCents = 9_850_000, paidAt = "2026-12-20T10:00:00"),
        )
        db.reminderDao().deleteById(rid)
        val payments = db.paymentDao().observeAll().first()
        assertEquals(1, payments.size)
        assertNull(payments[0].reminderId)
        assertEquals("Energía", payments[0].title)
    }

    @Test
    fun deletingCategory_leavesReminderWithoutCategory() = runBlocking {
        val cid = db.categoryDao().insert(CategoryEntity(name = "Hogar", isBuiltIn = true))
        val rid = db.reminderDao().insert(reminder(categoryId = cid))
        db.categoryDao().deleteById(cid)
        val back = db.reminderDao().getById(rid)
        assertNotNull(back)
        assertNull(back?.categoryId)
    }

    @Test
    fun duplicateCategoryName_isRejected() {
        runBlocking { db.categoryDao().insert(CategoryEntity(name = "Hogar", isBuiltIn = false)) }
        assertThrows(SQLiteConstraintException::class.java) {
            runBlocking { db.categoryDao().insert(CategoryEntity(name = "Hogar", isBuiltIn = false)) }
        }
    }

    @Test
    fun observeOpenDueBefore_includesOverdue_excludesFutureAndClosed() = runBlocking {
        val rid = db.reminderDao().insert(reminder())
        db.occurrenceDao().insert(occurrence(rid, "2026-12-10T09:00:00")) // vencida
        db.occurrenceDao().insert(occurrence(rid, "2026-12-22T09:00:00")) // hoy
        db.occurrenceDao().insert(occurrence(rid, "2026-12-30T09:00:00")) // fuera de la ventana
        db.occurrenceDao().insert(occurrence(rid, "2026-12-15T09:00:00", status = "COMPLETED")) // cerrada
        val due = db.occurrenceDao().observeOpenDueBefore("2026-12-29T00:00:00").first().map { it.dueAt }
        assertEquals(listOf("2026-12-10T09:00:00", "2026-12-22T09:00:00"), due)
    }

    @Test
    fun updateOccurrence_persistsCompletion() = runBlocking {
        val rid = db.reminderDao().insert(reminder())
        val oid = db.occurrenceDao().insert(occurrence(rid, "2026-12-25T09:00:00"))
        val open = db.occurrenceDao().getById(oid)!!
        db.occurrenceDao().update(open.copy(status = "COMPLETED", completedAt = "2026-12-24T10:00:00", amountCents = 9_850_000))
        val done = db.occurrenceDao().getById(oid)!!
        assertEquals("COMPLETED", done.status)
        assertEquals(9_850_000L, done.amountCents)
        assertTrue(db.occurrenceDao().getOpenByReminder(rid).isEmpty())
    }
}
