package com.eca.aldia.core.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Historial de pagos (RF-10). Si el recordatorio se borra, el pago se conserva
 * con reminderId en null (SET_NULL) y su copia del título.
 */
@Entity(
    tableName = "payments",
    foreignKeys = [
        ForeignKey(
            entity = ReminderEntity::class,
            parentColumns = ["id"],
            childColumns = ["reminderId"],
            onDelete = ForeignKey.SET_NULL,
        ),
    ],
    indices = [Index(value = ["reminderId"]), Index(value = ["paidAt"])],
)
data class PaymentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val reminderId: Long?,
    val title: String,
    val amountCents: Long,
    val paidAt: String,
)
