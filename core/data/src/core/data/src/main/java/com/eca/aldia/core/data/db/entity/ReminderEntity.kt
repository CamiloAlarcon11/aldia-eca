package com.eca.aldia.core.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Fila de un recordatorio. Los tipos complejos se guardan como texto con formato fijo
 * (ver RecurrenceCodec y DateTimeCodec), así no hacen falta TypeConverters.
 * Si se borra la categoría, el recordatorio queda sin categoría (SET_NULL).
 */
@Entity(
    tableName = "reminders",
    foreignKeys = [
        ForeignKey(
            entity = CategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.SET_NULL,
        ),
    ],
    indices = [Index(value = ["categoryId"])],
)
data class ReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val kind: String,
    val title: String,
    val firstDueAt: String,
    val recurrence: String,
    val alertMinutes: String,
    val categoryId: Long?,
    val notes: String,
    val billProvider: String?,
    val billUsualAmountCents: Long?,
    val billAmountApproximate: Boolean,
    val isArchived: Boolean,
)
