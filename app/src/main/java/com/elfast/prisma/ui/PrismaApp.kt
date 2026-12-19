package com.elfast.prisma.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.elfast.prisma.core.model.ThemeMode
import com.elfast.prisma.data.preferences.PrismaPreferences
import com.elfast.prisma.data.security.TmdbCredentialVault
import com.elfast.prisma.data.tmdb.TmdbCredentialValidator
import com.elfast.prisma.ui.components.PrismaBottomBar
import com.elfast.prisma.ui.screens.DiscoverScreen
import com.elfast.prisma.ui.screens.HomeScreen
import com.elfast.prisma.ui.screens.PersonalScreen
import com.elfast.prisma.ui.screens.SettingsScreen
import com.elfast.prisma.ui.theme.PrismaTheme
import kotlinx.coroutines.launch

enum class MainDestination {
    PERSONAL,
    HOME,
    DISCOVER
}

@Composable
fun PrismaRoot(preferences: PrismaPreferences, credentialVault: TmdbCredentialVault) {
    val themeMode by preferences.themeMode.collectAsState(initial = ThemeMode.SYSTEM)
    val tmdbConfigured by credentialVault.isConfigured.collectAsState(initial = false)
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.OBSIDIANA -> true
        ThemeMode.CUARZO -> false
    }

    val validator = remember { TmdbCredentialValidator() }
    val scope = rememberCoroutineScope()
    var destination by rememberSaveable { mutableStateOf(MainDestination.HOME) }
    var settingsOpen by rememberSaveable { mutableStateOf(false) }

    BackHandler(enabled = settingsOpen) { settingsOpen = false }

    PrismaTheme(darkTheme = darkTheme) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Scaffold(
                bottomBar = {
                    if (!settingsOpen) {
                        PrismaBottomBar(selected = destination, onSelected = { destination = it })
                    }
                }
            ) { padding ->
                Box(modifier = Modifier.fillMaxSize().padding(padding)) {
                    if (settingsOpen) {
                        SettingsScreen(
                            credentialVault = credentialVault,
                            validator = validator,
                            themeMode = themeMode,
                            onThemeModeChanged = { mode ->
                                scope.launch { preferences.setThemeMode(mode) }
                            },
                            onBack = { settingsOpen = false }
                        )
                    } else {
                        when (destination) {
                            MainDestination.PERSONAL -> PersonalScreen(onOpenSettings = { settingsOpen = true })
                            MainDestination.HOME -> HomeScreen(
                                onOpenSettings = { settingsOpen = true },
                                onDiscover = { destination = MainDestination.DISCOVER },
                                tmdbConfigured = tmdbConfigured
                            )
                            MainDestination.DISCOVER -> DiscoverScreen(
                                onOpenSettings = { settingsOpen = true },
                                tmdbConfigured = tmdbConfigured
                            )
                        }
                    }
                }
            }
        }
    }
}
