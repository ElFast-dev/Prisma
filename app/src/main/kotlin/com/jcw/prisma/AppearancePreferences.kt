package com.jcw.prisma

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

internal enum class AppearanceMode(val persistedValue: String) {
    AUTOMATIC("automatic"),
    OBSIDIAN("obsidian"),
    QUARTZ("quartz");

    companion object {
        fun fromPersistedValue(value: String?): AppearanceMode =
            AppearanceMode.entries.firstOrNull { it.persistedValue == value } ?: AUTOMATIC
    }
}

private val APPEARANCE_MODE_KEY = stringPreferencesKey("appearance_mode")

private val Context.prismaPreferencesDataStore: DataStore<Preferences> by
    preferencesDataStore(name = "prisma_preferences")

internal fun Context.observeAppearanceMode(): Flow<AppearanceMode> =
    prismaPreferencesDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            AppearanceMode.fromPersistedValue(preferences[APPEARANCE_MODE_KEY])
        }

internal suspend fun Context.saveAppearanceMode(mode: AppearanceMode) {
    prismaPreferencesDataStore.edit { preferences ->
        preferences[APPEARANCE_MODE_KEY] = mode.persistedValue
    }
}
