package com.eca.aldia.core.data.mapper

import com.eca.aldia.core.domain.model.AlertOffset
import com.eca.aldia.core.domain.model.Recurrence
import java.time.DayOfWeek
import java.time.LocalDateTime
import java.time.Month
import java.time.format.DateTimeFormatter

/**
 * Fechas como texto de ancho fijo (yyyy-MM-ddTHH:mm:ss): ordenar el texto equivale a ordenar
 * por fecha, así las consultas SQL con < y ORDER BY funcionan. Se descartan fracciones de segundo.
 */
object DateTimeCodec {
    private val format = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")

    fun encode(value: LocalDateTime): String = value.format(format)

    fun decode(text: String): LocalDateTime = LocalDateTime.parse(text, format)
}

/** Reglas de repetición como texto: ONCE, DAYS:3, WEEK:MONDAY,THURSDAY, MONTH:31, YEAR:FEBRUARY:29. */
object RecurrenceCodec {

    fun encode(recurrence: Recurrence): String = when (recurrence) {
        Recurrence.Once -> "ONCE"
        is Recurrence.EveryNDays -> "DAYS:${recurrence.interval}"
        is Recurrence.Weekly -> "WEEK:" + recurrence.days.sorted().joinToString(",") { it.name }
        is Recurrence.Monthly -> "MONTH:${recurrence.dayOfMonth}"
        is Recurrence.Yearly -> "YEAR:${recurrence.month.name}:${recurrence.dayOfMonth}"
    }

    /** Lanza IllegalArgumentException si el texto no es una regla válida (dato corrupto). */
    fun decode(text: String): Recurrence {
        val parts = text.split(":")
        return when (parts[0]) {
            "ONCE" -> Recurrence.Once
            "DAYS" -> Recurrence.EveryNDays(parts.part(1).toInt())
            "WEEK" -> Recurrence.Weekly(parts.part(1).split(",").map { DayOfWeek.valueOf(it) }.toSet())
            "MONTH" -> Recurrence.Monthly(parts.part(1).toInt())
            "YEAR" -> Recurrence.Yearly(Month.valueOf(parts.part(1)), parts.part(2).toInt())
            else -> throw IllegalArgumentException("Regla de repetición desconocida: $text")
        }
    }

    private fun List<String>.part(index: Int): String =
        getOrNull(index) ?: throw IllegalArgumentException("Regla de repetición incompleta: ${joinToString(":")}")
}

/** Avisos como minutos de anticipación separados por coma: "4320,0". */
object AlertsCodec {

    fun encode(alerts: List<AlertOffset>): String = alerts.joinToString(",") { it.minutesBefore.toString() }

    fun decode(text: String): List<AlertOffset> =
        text.split(",").filter { it.isNotBlank() }.map { AlertOffset(it.trim().toInt()) }
}
