package dev.elfast.prisma.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val PrismaDarkColorScheme = darkColorScheme(
    primary = PrismaColors.accent,
    onPrimary = PrismaColors.primaryText,
    secondary = PrismaColors.accentLight,
    onSecondary = PrismaColors.background,
    background = PrismaColors.background,
    onBackground = PrismaColors.primaryText,
    surface = PrismaColors.surface,
    onSurface = PrismaColors.primaryText,
    surfaceVariant = PrismaColors.surfaceElevated,
    onSurfaceVariant = PrismaColors.secondaryText,
    outline = PrismaColors.outline,
)

@Composable
fun PrismaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PrismaDarkColorScheme,
        content = content,
    )
}
