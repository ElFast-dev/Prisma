package com.elfast.prisma.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ObsidianaColors = darkColorScheme(
    primary = Color(0xFFD7DAE1),
    onPrimary = Color(0xFF17191E),
    primaryContainer = Color(0xFF343943),
    onPrimaryContainer = Color(0xFFE7E9EE),
    secondary = Color(0xFFBFC4CE),
    onSecondary = Color(0xFF20232A),
    background = Color(0xFF101216),
    onBackground = Color(0xFFE7E8EC),
    surface = Color(0xFF171A20),
    onSurface = Color(0xFFE7E8EC),
    surfaceVariant = Color(0xFF242932),
    onSurfaceVariant = Color(0xFFC2C6CF),
    outline = Color(0xFF454B56)
)

private val CuarzoColors = lightColorScheme(
    primary = Color(0xFF343943),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFE0E2E6),
    onPrimaryContainer = Color(0xFF22252B),
    secondary = Color(0xFF555B65),
    onSecondary = Color(0xFFFFFFFF),
    background = Color(0xFFF3F1EC),
    onBackground = Color(0xFF24262B),
    surface = Color(0xFFFBFAF7),
    onSurface = Color(0xFF24262B),
    surfaceVariant = Color(0xFFE8E6E0),
    onSurfaceVariant = Color(0xFF55585F),
    outline = Color(0xFF85878C)
)

@Composable
fun PrismaTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) ObsidianaColors else CuarzoColors,
        content = content
    )
}
