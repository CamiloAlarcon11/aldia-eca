package com.eca.aldia.core.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Fila de una ocurrencia. Al borrar el recordatorio se borran sus ocurrencias (CASCADE).
 * El índice único (reminderId, dueAt) impide ocurrencias duplicadas (RNF-02).
 */
@Entity(
    tableName = "occurrences",
    foreignKeys = [
        ForeignKey(
            entity = ReminderEntity::class,
            parentColumns = ["id"],
            childColumns = ["reminderId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [
        Index(value = ["reminderId", "dueAt"], unique = true),
        Index(value = ["status", "dueAt"]),
    ],
)
data class OccurrenceEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val reminderId: Long,
    val dueAt: String,
    val status: String,
    val amountCents: Long?,
    val completedAt: String?,
    val snoozedUntil: String?,
)
