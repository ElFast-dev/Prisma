package dev.elfast.prisma

import dev.elfast.prisma.data.tmdb.TmdbImageConfiguration
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TmdbImageConfigurationTest {
    @Test
    fun posterUrlUsesSecureBaseAndSupportedSize() {
        val configuration = TmdbImageConfiguration(
            secureBaseUrl = "https://image.tmdb.org/t/p/",
            posterSizes = listOf("w92", "w185", "w500", "original"),
            backdropSizes = listOf("w300", "w780", "w1280", "original"),
        )

        assertEquals(
            "https://image.tmdb.org/t/p/w500/poster.jpg",
            configuration.posterUrl("/poster.jpg"),
        )
    }

    @Test
    fun unsupportedPreferredSizeFallsBackToOriginalWhenAvailable() {
        val configuration = TmdbImageConfiguration(
            secureBaseUrl = "https://image.tmdb.org/t/p/",
            posterSizes = listOf("w185", "original"),
            backdropSizes = listOf("original"),
        )

        assertEquals(
            "https://image.tmdb.org/t/p/original/poster.jpg",
            configuration.posterUrl("/poster.jpg", "w342"),
        )
    }

    @Test
    fun rejectsPathsThatCouldAlterTheImageUrl() {
        val configuration = TmdbImageConfiguration(
            secureBaseUrl = "https://image.tmdb.org/t/p/",
            posterSizes = listOf("w500", "original"),
            backdropSizes = listOf("w1280", "original"),
        )

        assertNull(configuration.posterUrl("https://attacker.example/poster.jpg"))
        assertNull(configuration.posterUrl("/../poster.jpg"))
        assertNull(configuration.posterUrl("/poster.jpg?api_key=secret"))
        assertNull(configuration.posterUrl("/poster%2e%2e.jpg"))
    }
}