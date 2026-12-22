package com.eca.aldia.core.domain.model

/** Cuándo avisar respecto a la hora de la ocurrencia (RF-06). 0 = a la hora exacta. */
@JvmInline
value class AlertOffset(val minutesBefore: Int) {

    init {
        require(minutesBefore in 0..MAX_MINUTES) {
            "La anticipación debe estar entre 0 y $MAX_MINUTES minutos: $minutesBefore"
        }
    }

    companion object {
        const val MINUTES_PER_DAY = 24 * 60
        const val MAX_MINUTES = 30 * MINUTES_PER_DAY

        val AT_TIME = AlertOffset(0)
        val THREE_DAYS_BEFORE = AlertOffset(3 * MINUTES_PER_DAY)

        /** Avisos por defecto: RN-03 para recibos, RN-04 para el resto. */
        fun defaultsFor(kind: ReminderKind): List<AlertOffset> = when (kind) {
            ReminderKind.BILL -> listOf(THREE_DAYS_BEFORE, AT_TIME)
            ReminderKind.ACTIVITY, ReminderKind.IMPORTANT_DATE -> listOf(AT_TIME)
        }
    }
}
