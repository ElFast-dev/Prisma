package dev.elfast.prisma.data.tmdb

import android.content.Context

/**
 * The image configuration is public catalog metadata, not a secret.
 * It is retained locally so already-cached posters remain addressable offline.
 */
class TmdbImageConfigurationStore(context: Context) {
    private val preferences = context.applicationContext.getSharedPreferences(
        PREFERENCES_NAME,
        Context.MODE_PRIVATE,
    )

    fun load(): TmdbImageConfiguration? {
        val baseUrl = preferences.getString(KEY_BASE_URL, null)
            ?.takeIf { it.startsWith("https://", ignoreCase = true) }
            ?: return null
        val posterSizes = preferences.getString(KEY_POSTER_SIZES, null)
            .toSizeList()
        val backdropSizes = preferences.getString(KEY_BACKDROP_SIZES, null)
            .toSizeList()

        if (posterSizes.isEmpty()) return null

        return TmdbImageConfiguration(
            secureBaseUrl = baseUrl,
            posterSizes = posterSizes,
            backdropSizes = backdropSizes,
        )
    }

    fun save(configuration: TmdbImageConfiguration) {
        require(configuration.secureBaseUrl.startsWith("https://", ignoreCase = true))
        require(configuration.posterSizes.isNotEmpty())
        check(
            preferences.edit()
                .putString(KEY_BASE_URL, configuration.secureBaseUrl)
                .putString(KEY_POSTER_SIZES, configuration.posterSizes.joinToString(","))
                .putString(KEY_BACKDROP_SIZES, configuration.backdropSizes.joinToString(","))
                .putLong(KEY_UPDATED_AT, System.currentTimeMillis())
                .commit(),
        ) { "No se pudo guardar la configuración de imágenes." }
    }

    fun shouldRefresh(now: Long = System.currentTimeMillis()): Boolean {
        if (load() == null) return true
        val lastUpdated = preferences.getLong(KEY_UPDATED_AT, 0L)
        return lastUpdated <= 0L ||
            now < lastUpdated ||
            now - lastUpdated >= CONFIGURATION_TTL_MILLIS
    }

    private fun String?.toSizeList(): List<String> =
        this.orEmpty()
            .split(',')
            .map(String::trim)
            .filter(String::isNotEmpty)

    private companion object {
        const val PREFERENCES_NAME = "prisma_tmdb_image_configuration"
        const val KEY_BASE_URL = "secure_base_url"
        const val KEY_POSTER_SIZES = "poster_sizes"
        const val KEY_BACKDROP_SIZES = "backdrop_sizes"
        const val KEY_UPDATED_AT = "updated_at"
        const val CONFIGURATION_TTL_MILLIS = 30L * 24 * 60 * 60 * 1_000
    }
}