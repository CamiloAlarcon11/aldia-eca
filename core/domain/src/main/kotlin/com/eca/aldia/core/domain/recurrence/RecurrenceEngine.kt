package com.eca.aldia.core.domain.recurrence

import com.eca.aldia.core.domain.model.Recurrence
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.YearMonth
import java.time.temporal.ChronoUnit

/**
 * Calcula cuándo toca cada ocurrencia de un [Recurrence].
 *
 * Modelo: el conjunto de ocurrencias son todas las fechas que cumplen la regla desde el día de
 * [anchor] en adelante, a la hora de [anchor]. Cada fecha se calcula desde la regla y no desde
 * la ocurrencia anterior, por eso no hay "deriva": un mensual del 31 da 31 ene, 28 feb, 31 mar.
 * El [anchor] (primera fecha del recordatorio) no tiene que cumplir la regla; si no la cumple,
 * simplemente no es una ocurrencia salvo en [Recurrence.Once].
 *
 * Las fechas son locales (sin zona horaria), como en los modelos de dominio.
 */
object RecurrenceEngine {

    /** Rango máximo de [occurrencesBetween]: suficiente para una vista anual y evita listas enormes. */
    const val MAX_RANGE_DAYS = 400L

    /** Primera ocurrencia estrictamente posterior a [after], o null si ya no hay más. */
    fun nextAfter(anchor: LocalDateTime, recurrence: Recurrence, after: LocalDateTime): LocalDateTime? =
        firstFrom(anchor, recurrence, after, inclusive = false)

    /** Primera ocurrencia igual o posterior a [from], o null si ya no hay más. */
    fun firstOnOrAfter(anchor: LocalDateTime, recurrence: Recurrence, from: LocalDateTime): LocalDateTime? =
        firstFrom(anchor, recurrence, from, inclusive = true)

    /** Ocurrencias en [fromInclusive, toExclusive), en orden. El rango no puede pasar de [MAX_RANGE_DAYS]. */
    fun occurrencesBetween(
        anchor: LocalDateTime,
        recurrence: Recurrence,
        fromInclusive: LocalDateTime,
        toExclusive: LocalDateTime,
    ): List<LocalDateTime> {
        require(!toExclusive.isBefore(fromInclusive)) { "El rango termina antes de empezar" }
        require(ChronoUnit.DAYS.between(fromInclusive, toExclusive) <= MAX_RANGE_DAYS) {
            "El rango no puede superar $MAX_RANGE_DAYS días"
        }
        val result = mutableListOf<LocalDateTime>()
        var current = firstOnOrAfter(anchor, recurrence, fromInclusive)
        while (current != null && current.isBefore(toExclusive)) {
            result += current
            current = nextAfter(anchor, recurrence, current)
        }
        return result
    }

    private fun firstFrom(
        anchor: LocalDateTime,
        recurrence: Recurrence,
        from: LocalDateTime,
        inclusive: Boolean,
    ): LocalDateTime? {
        val time = anchor.toLocalTime()
        val startDate = anchor.toLocalDate()
        var searchDate = maxOf(from.toLocalDate(), startDate)
        // A lo sumo se revisa el día de [from] y el siguiente día válido.
        repeat(2) {
            val date = firstDateOnOrAfter(startDate, recurrence, searchDate) ?: return null
            val candidate = date.atTime(time)
            val ok = if (inclusive) !candidate.isBefore(from) else candidate.isAfter(from)
            if (ok) return candidate
            searchDate = date.plusDays(1)
        }
        return null
    }

    /** Primer día >= [d] (con [d] >= [start]) que cumple la regla, o null si no hay. */
    private fun firstDateOnOrAfter(start: LocalDate, rule: Recurrence, d: LocalDate): LocalDate? = when (rule) {
        Recurrence.Once -> if (d == start) start else null

        is Recurrence.EveryNDays -> {
            val diff = ChronoUnit.DAYS.between(start, d)
            val steps = (diff + rule.interval - 1) / rule.interval
            start.plusDays(steps * rule.interval)
        }

        is Recurrence.Weekly -> (0L until 7L).map { d.plusDays(it) }.first { it.dayOfWeek in rule.days }

        is Recurrence.Monthly -> {
            var month = YearMonth.from(d)
            var candidate = month.atDay(minOf(rule.dayOfMonth, month.lengthOfMonth()))
            if (candidate.isBefore(d)) {
                month = month.plusMonths(1)
                candidate = month.atDay(minOf(rule.dayOfMonth, month.lengthOfMonth()))
            }
            candidate
        }

        is Recurrence.Yearly -> {
            var month = YearMonth.of(d.year, rule.month)
            var candidate = month.atDay(minOf(rule.dayOfMonth, month.lengthOfMonth()))
            if (candidate.isBefore(d)) {
                month = YearMonth.of(d.year + 1, rule.month)
                candidate = month.atDay(minOf(rule.dayOfMonth, month.lengthOfMonth()))
            }
            candidate
        }
    }
}
