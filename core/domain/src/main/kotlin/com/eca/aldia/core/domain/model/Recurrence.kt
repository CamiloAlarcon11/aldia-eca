package com.eca.aldia.core.domain.model

import java.time.DayOfWeek
import java.time.Month

/**
 * Regla de repetición de un recordatorio (RF-03).
 * Solo describe la regla; calcular la siguiente fecha es trabajo del motor de recurrencia.
 * "Diaria" es EveryNDays(1).
 */
sealed interface Recurrence {

    /** Una sola vez. */
    data object Once : Recurrence

    /** Cada [interval] días (1 = todos los días). */
    data class EveryNDays(val interval: Int) : Recurrence {
        init {
            require(interval in 1..MAX_INTERVAL) { "El intervalo debe estar entre 1 y $MAX_INTERVAL: $interval" }
        }
    }

    /** Los días de la semana indicados. */
    data class Weekly(val days: Set<DayOfWeek>) : Recurrence {
        init {
            require(days.isNotEmpty()) { "Debe haber al menos un día de la semana" }
        }
    }

    /** El [dayOfMonth] de cada mes. En meses cortos se usa el último día (RN-05). */
    data class Monthly(val dayOfMonth: Int) : Recurrence {
        init {
            require(dayOfMonth in 1..31) { "El día del mes debe estar entre 1 y 31: $dayOfMonth" }
        }
    }

    /** Cada año en [month]/[dayOfMonth]. El 29 de febrero usa el 28 en años no bisiestos. */
    data class Yearly(val month: Month, val dayOfMonth: Int) : Recurrence {
        init {
            require(dayOfMonth in 1..month.maxLength()) {
                "Día inválido para $month: $dayOfMonth"
            }
        }
    }

    companion object {
        const val MAX_INTERVAL = 365
    }
}
