package com.jcw.prisma.data.local

import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PrismaRoomConvertersTest {
    private val converters = PrismaRoomConverters()

    @Test
    fun storesLocalDateAsIsoCalendarDate() {
        val date = LocalDate.of(2026, 12, 24)

        assertEquals("2026-12-24", converters.localDateToDatabase(date))
        assertEquals(date, converters.localDateFromDatabase("2026-12-24"))
    }

    @Test
    fun preservesNullDates() {
        assertNull(converters.localDateToDatabase(null))
        assertNull(converters.localDateFromDatabase(null))
    }
}
