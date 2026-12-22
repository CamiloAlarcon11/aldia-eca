package com.eca.aldia.core.domain.model

import java.time.LocalDateTime

/**
 * Datos extra de un recibo (RF-08): quién lo cobra y cuánto suele costar.
 * [usualAmount] es una referencia; el valor real de cada mes vive en la ocurrencia (RN-08).
 */
data class BillInfo(
    val provider: String? = null,
    val usualAmount: Money? = null,
    val isAmountApproximate: Boolean = false,
) {
    init {
        require(provider == null || provider.length <= Reminder.MAX_TITLE_LENGTH) { "Proveedor demasiado largo" }
    }
}

/**
 * La regla: qué, cuándo y cada cuánto. Cada vez concreta es una [Occurrence].
 * Las fechas son locales (sin zona horaria): "a las 9:00" significa las 9:00 del reloj del teléfono.
 */
data class Reminder(
    val id: Long = 0L,
    val kind: ReminderKind,
    val title: String,
    val firstDueAt: LocalDateTime,
    val recurrence: Recurrence = Recurrence.Once,
    val alerts: List<AlertOffset> = AlertOffset.defaultsFor(kind),
    val categoryId: Long? = null,
    val notes: String = "",
    val billInfo: BillInfo? = null,
    val isArchived: Boolean = false,
) {
    init {
        require(title.isNotBlank()) { "El título no puede estar vacío" }
        require(title.length <= MAX_TITLE_LENGTH) { "El título es muy largo (máx. $MAX_TITLE_LENGTH)" }
        require(notes.length <= MAX_NOTES_LENGTH) { "Las notas son muy largas (máx. $MAX_NOTES_LENGTH)" }
        require(alerts.isNotEmpty()) { "Debe haber al menos un aviso" }
        require(alerts.size == alerts.toSet().size) { "Hay avisos repetidos" }
        require(alerts.size <= MAX_ALERTS) { "Máximo $MAX_ALERTS avisos" }
        require(billInfo == null || kind == ReminderKind.BILL) { "Solo un recibo puede tener datos de recibo" }
    }

    companion object {
        const val MAX_TITLE_LENGTH = 80
        const val MAX_NOTES_LENGTH = 500
        const val MAX_ALERTS = 5
    }
}
