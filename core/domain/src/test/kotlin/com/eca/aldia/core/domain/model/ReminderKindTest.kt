package com.eca.aldia.core.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ReminderKindTest {

    @Test
    fun hasTheThreeKindsFromTheRequirements() {
        assertEquals(
            listOf("BILL", "ACTIVITY", "IMPORTANT_DATE"),
            ReminderKind.entries.map { it.name },
        )
    }
}
