package dev.elfast.prisma

import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.elfast.prisma.feature.discover.DiscoverScreen
import dev.elfast.prisma.feature.home.HomeScreen
import dev.elfast.prisma.feature.personal.LibraryScreen
import dev.elfast.prisma.feature.personal.PersonalScreen
import dev.elfast.prisma.feature.settings.SettingsScreen
import dev.elfast.prisma.navigation.PrismaBottomBar
import dev.elfast.prisma.navigation.PrismaDestination
import dev.elfast.prisma.navigation.PrismaRoutes
import dev.elfast.prisma.ui.theme.PrismaColors
import kotlinx.coroutines.launch

@Composable
fun PrismaApp() {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    fun showNotReadyMessage(feature: String) {
        coroutineScope.launch {
            snackbarHostState.showSnackbar("$feature estará disponible en una próxima etapa.")
        }
    }

    fun openSettings() {
        navController.navigate(PrismaRoutes.SETTINGS) {
            launchSingleTop = true
        }
    }

    Scaffold(
        containerColor = PrismaColors.background,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            PrismaBottomBar(navController = navController)
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = PrismaDestination.HOME.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(PrismaDestination.PERSONAL.route) {
                PersonalScreen(
                    onAreaClick = { area ->
                        if (area == "Biblioteca") {
                            navController.navigate(PrismaDestination.LIBRARY.route) {
                                launchSingleTop = true
                            }
                        } else {
                            showNotReadyMessage(area)
                        }
                    },
                )
            }
            composable(PrismaDestination.LIBRARY.route) {
                LibraryScreen(onBack = { navController.popBackStack() })
            }
            composable(PrismaDestination.HOME.route) {
                HomeScreen(
                    onFiltersClick = { showNotReadyMessage("Los filtros") },
                    onSettingsClick = ::openSettings,
                )
            }
            composable(PrismaDestination.DISCOVER.route) {
                DiscoverScreen(
                    onFiltersClick = { showNotReadyMessage("Los filtros") },
                    onSettingsClick = ::openSettings,
                )
            }
            composable(PrismaRoutes.SETTINGS) {
                SettingsScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
