package com.eca.aldia.core.domain.model

/**
 * Valor en pesos colombianos (COP), guardado como centavos enteros.
 * Nunca se usa Double para dinero: evita errores de redondeo.
 */
@JvmInline
value class Money(val cents: Long) {

    init {
        require(cents >= 0) { "El valor no puede ser negativo: $cents" }
    }

    /** Parte entera en pesos (se descartan los centavos). */
    val pesos: Long get() = cents / CENTS_PER_PESO

    operator fun plus(other: Money): Money = Money(cents + other.cents)

    companion object {
        const val CENTS_PER_PESO = 100L

        val ZERO = Money(0)

        fun ofPesos(pesos: Long): Money {
            require(pesos >= 0) { "El valor no puede ser negativo: $pesos" }
            return Money(pesos * CENTS_PER_PESO)
        }
    }
}
