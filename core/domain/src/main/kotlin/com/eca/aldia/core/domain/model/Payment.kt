package com.eca.aldia.core.domain.model

import java.time.LocalDateTime

/**
 * Registro histórico de un pago (RF-09, RF-10).
 * Guarda una copia del título para que el historial no cambie si se edita o archiva el recibo.
 * [reminderId] queda en null si el recordatorio original se eliminó.
 */
data class Payment(
    val id: Long = 0L,
    val reminderId: Long?,
    val title: String,
    val amount: Money,
    val paidAt: LocalDateTime,
) {
    init {
        require(title.isNotBlank()) { "El título del pago no puede estar vacío" }
    }
}
