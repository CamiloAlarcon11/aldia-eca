package com.eca.aldia.core.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class MoneyTest {

    @Test
    fun ofPesos_storesCents() {
        assertEquals(12_345_000L, Money.ofPesos(123_450).cents)
    }

    @Test
    fun pesos_dropsCents() {
        assertEquals(15L, Money(1_599).pesos)
    }

    @Test
    fun plus_addsExactly() {
        assertEquals(Money.ofPesos(150_000), Money.ofPesos(100_000) + Money.ofPesos(50_000))
    }

    @Test
    fun negative_isRejected() {
        assertThrows(IllegalArgumentException::class.java) { Money(-1) }
        assertThrows(IllegalArgumentException::class.java) { Money.ofPesos(-5) }
    }
}
