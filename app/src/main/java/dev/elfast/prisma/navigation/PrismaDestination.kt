package dev.elfast.prisma.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Movie
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.ui.graphics.vector.ImageVector

enum class PrismaDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    PERSONAL(
        route = "personal",
        label = "Personal",
        icon = Icons.Outlined.VideoLibrary,
    ),
    HOME(
        route = "home",
        label = "Inicio",
        icon = Icons.Outlined.Home,
    ),
    DISCOVER(
        route = "discover",
        label = "Descubrir",
        icon = Icons.Outlined.Explore,
    ),
    LIBRARY(
        route = "library",
        label = "Biblioteca",
        icon = Icons.Outlined.Movie,
    ),
}
