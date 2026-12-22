package com.eca.aldia.core.domain.model

import java.time.LocalDateTime
import org.junit.Assert.assertThrows
import org.junit.Test

class PaymentAndCategoryTest {

    @Test
    fun payment_requiresTitle() {
        val at = LocalDateTime.of(2026, 12, 20, 10, 0)
        Payment(reminderId = null, title = "Claro", amount = Money.ofPesos(65_000), paidAt = at)
        assertThrows(IllegalArgumentException::class.java) {
            Payment(reminderId = 1, title = " ", amount = Money.ZERO, paidAt = at)
        }
    }

    @Test
    fun category_validatesName() {
        Category(name = "Hogar", isBuiltIn = true)
        assertThrows(IllegalArgumentException::class.java) { Category(name = "") }
        assertThrows(IllegalArgumentException::class.java) { Category(name = "x".repeat(31)) }
    }
}
