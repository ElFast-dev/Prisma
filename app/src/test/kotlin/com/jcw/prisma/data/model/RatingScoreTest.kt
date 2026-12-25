package com.jcw.prisma.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class RatingScoreTest {
    @Test
    fun acceptsInclusiveRange() {
        assertEquals(1, RatingScore.of(1).value)
        assertEquals(10, RatingScore.of(10).value)
    }

    @Test
    fun rejectsValuesOutsideRange() {
        assertThrows(IllegalArgumentException::class.java) { RatingScore.of(0) }
        assertThrows(IllegalArgumentException::class.java) { RatingScore.of(11) }
    }
}
