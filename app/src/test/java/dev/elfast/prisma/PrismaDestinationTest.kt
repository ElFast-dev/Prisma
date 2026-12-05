package dev.elfast.prisma

import dev.elfast.prisma.navigation.PrismaDestination
import org.junit.Assert.assertEquals
import org.junit.Test

class PrismaDestinationTest {
    @Test
    fun topLevelDestinationsHaveUniqueRoutes() {
        val routes = PrismaDestination.entries.map { it.route }

        assertEquals(PrismaDestination.entries.size, routes.toSet().size)
    }

    @Test
    fun homeIsTheCentralDestination() {
        assertEquals("home", PrismaDestination.HOME.route)
        assertEquals(1, PrismaDestination.entries.indexOf(PrismaDestination.HOME))
    }
}
