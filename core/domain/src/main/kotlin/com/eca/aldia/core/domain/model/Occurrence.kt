package com.eca.aldia.core.domain.model

import java.time.LocalDateTime

/** Estado guardado de una ocurrencia. Es igual para los tres tipos. */
enum class OccurrenceStatus {
    /** Aún no se resuelve. */
    OPEN,

    /** Pagado, hecho o visto, según el tipo. */
    COMPLETED,

    /** Se dejó pasar (RN-02). Solo aplica a actividades. */
    SKIPPED,
}

/**
 * Estado que ve el usuario. Depende del tipo y de la hora actual:
 * recibo → Sin pagar / Vencido / Pagado; actividad → Pendiente / Hecho / Omitido;
 * fecha importante → Próximo / Visto.
 */
enum class OccurrenceState {
    UNPAID, OVERDUE, PAID,
    PENDING, DONE, SKIPPED,
    UPCOMING, SEEN,
}

/**
 * Cada vez concreta que toca cumplir un [Reminder].
 * [amount] es el valor de esta ocurrencia (RN-08); [snoozedUntil] es el aviso pospuesto (RF-05).
 */
data class Occurrence(
    val id: Long = 0L,
    val reminderId: Long,
    val dueAt: LocalDateTime,
    val status: OccurrenceStatus = OccurrenceStatus.OPEN,
    val amount: Money? = null,
    val completedAt: LocalDateTime? = null,
    val snoozedUntil: LocalDateTime? = null,
) {
    init {
        require((status == OccurrenceStatus.COMPLETED) == (completedAt != null)) {
            "completedAt debe existir si y solo si la ocurrencia está completada"
        }
        require(status == OccurrenceStatus.OPEN || snoozedUntil == null) {
            "Una ocurrencia cerrada no puede estar pospuesta"
        }
    }

    /** Estado visible para [kind] en el momento [now]. */
    fun stateFor(kind: ReminderKind, now: LocalDateTime): OccurrenceState = when (kind) {
        ReminderKind.BILL -> when (status) {
            OccurrenceStatus.COMPLETED -> OccurrenceState.PAID
            OccurrenceStatus.OPEN -> if (dueAt.isBefore(now)) OccurrenceState.OVERDUE else OccurrenceState.UNPAID
            OccurrenceStatus.SKIPPED -> OccurrenceState.UNPAID
        }
        ReminderKind.ACTIVITY -> when (status) {
            OccurrenceStatus.COMPLETED -> OccurrenceState.DONE
            OccurrenceStatus.SKIPPED -> OccurrenceState.SKIPPED
            OccurrenceStatus.OPEN -> OccurrenceState.PENDING
        }
        ReminderKind.IMPORTANT_DATE -> when (status) {
            OccurrenceStatus.COMPLETED -> OccurrenceState.SEEN
            else -> OccurrenceState.UPCOMING
        }
    }
}
