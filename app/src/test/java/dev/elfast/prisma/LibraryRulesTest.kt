package dev.elfast.prisma

import dev.elfast.prisma.domain.LibraryRules
import org.junit.Assert.assertThrows
import org.junit.Test

class LibraryRulesTest {
    @Test
    fun acceptsRatingsFromOneToTenAndNoRating() {
        LibraryRules.requireValidRating(null)
        LibraryRules.requireValidRating(1)
        LibraryRules.requireValidRating(10)
    }

    @Test
    fun rejectsRatingsOutsideOneToTen() {
        assertThrows(IllegalArgumentException::class.java) {
            LibraryRules.requireValidRating(0)
        }
        assertThrows(IllegalArgumentException::class.java) {
            LibraryRules.requireValidRating(11)
        }
    }

    @Test
    fun rejectsBlankTitles() {
        assertThrows(IllegalArgumentException::class.java) {
            LibraryRules.requireValidTitle("   ")
        }
    }
}
