package com.jcw.prisma

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Esquemas cromáticos fijos de Prisma.
 *
 * No se utiliza color dinámico de Android: Cuarzo y Obsidiana conservan
 * siempre la identidad Océano aprobada en el PRD (DEC-018).
 */
internal val QuartzColorScheme = lightColorScheme(
    primary = Color(0xFF176B87),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFC7EAF2),
    onPrimaryContainer = Color(0xFF002F3B),
    inversePrimary = Color(0xFF8CCFE0),

    secondary = Color(0xFF42636B),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFC5E8EC),
    onSecondaryContainer = Color(0xFF092F36),

    tertiary = Color(0xFFA64F42),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFDAD2),
    onTertiaryContainer = Color(0xFF3F0704),

    background = Color(0xFFF4F7F8),
    onBackground = Color(0xFF171D1F),
    surface = Color(0xFFF8FAFB),
    onSurface = Color(0xFF171D1F),
    surfaceVariant = Color(0xFFDCE4E7),
    onSurfaceVariant = Color(0xFF3F494C),
    surfaceTint = Color(0xFF176B87),
    inverseSurface = Color(0xFF2C3336),
    inverseOnSurface = Color(0xFFEEF1F3),
    surfaceBright = Color(0xFFFFFFFF),
    surfaceDim = Color(0xFFD5DEE1),
    surfaceContainer = Color(0xFFEAF0F2),
    surfaceContainerHigh = Color(0xFFE4EAEC),
    surfaceContainerHighest = Color(0xFFDDE5E7),
    surfaceContainerLow = Color(0xFFF0F4F5),
    surfaceContainerLowest = Color(0xFFFFFFFF),

    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),

    outline = Color(0xFF667276),
    outlineVariant = Color(0xFFBFC9CC),
    scrim = Color(0xFF000000),

    primaryFixed = Color(0xFFC7EAF2),
    primaryFixedDim = Color(0xFF8CCFE0),
    onPrimaryFixed = Color(0xFF002F3B),
    onPrimaryFixedVariant = Color(0xFF28535F),
    secondaryFixed = Color(0xFFC5E8EC),
    secondaryFixedDim = Color(0xFFA7CCD2),
    onSecondaryFixed = Color(0xFF092F36),
    onSecondaryFixedVariant = Color(0xFF3A5C63),
    tertiaryFixed = Color(0xFFFFDAD2),
    tertiaryFixedDim = Color(0xFFFFB4A3),
    onTertiaryFixed = Color(0xFF3F0704),
    onTertiaryFixedVariant = Color(0xFF73352C)
)

internal val ObsidianColorScheme = darkColorScheme(
    primary = Color(0xFF8CCFE0),
    onPrimary = Color(0xFF003640),
    primaryContainer = Color(0xFF004D5B),
    onPrimaryContainer = Color(0xFFC7F1FA),
    inversePrimary = Color(0xFF176B87),

    secondary = Color(0xFFA8CBD1),
    onSecondary = Color(0xFF17343A),
    secondaryContainer = Color(0xFF304E54),
    onSecondaryContainer = Color(0xFFC5E8EC),

    tertiary = Color(0xFFFFB4A3),
    onTertiary = Color(0xFF5F160F),
    tertiaryContainer = Color(0xFF7D2F24),
    onTertiaryContainer = Color(0xFFFFDAD2),

    background = Color(0xFF121212),
    onBackground = Color(0xFFE6E6E6),
    surface = Color(0xFF1A1A1A),
    onSurface = Color(0xFFE6E6E6),
    surfaceVariant = Color(0xFF303030),
    onSurfaceVariant = Color(0xFFBDBDBD),
    surfaceTint = Color(0xFF1A1A1A),
    inverseSurface = Color(0xFFE6E6E6),
    inverseOnSurface = Color(0xFF1A1A1A),
    surfaceBright = Color(0xFF303030),
    surfaceDim = Color(0xFF121212),
    surfaceContainer = Color(0xFF242424),
    surfaceContainerHigh = Color(0xFF2A2A2A),
    surfaceContainerHighest = Color(0xFF303030),
    surfaceContainerLow = Color(0xFF1E1E1E),
    surfaceContainerLowest = Color(0xFF1A1A1A),

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),

    outline = Color(0xFF454545),
    outlineVariant = Color(0xFF303030),
    scrim = Color(0xFF000000),

    primaryFixed = Color(0xFFC7EAF2),
    primaryFixedDim = Color(0xFF8CCFE0),
    onPrimaryFixed = Color(0xFF002F3B),
    onPrimaryFixedVariant = Color(0xFF28535F),
    secondaryFixed = Color(0xFFC5E8EC),
    secondaryFixedDim = Color(0xFFA7CCD2),
    onSecondaryFixed = Color(0xFF092F36),
    onSecondaryFixedVariant = Color(0xFF3A5C63),
    tertiaryFixed = Color(0xFFFFDAD2),
    tertiaryFixedDim = Color(0xFFFFB4A3),
    onTertiaryFixed = Color(0xFF3F0704),
    onTertiaryFixedVariant = Color(0xFF73352C)
)

/**
 * Tokens semánticos y auxiliares que no forman parte de ColorScheme de Material 3.
 * Se mantienen junto al esquema activo para que todos los componentes puedan
 * consumir la misma paleta sin introducir colores locales o hardcodeados.
 */
internal data class PrismaExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
    val warning: Color,
    val onWarning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,
    val info: Color,
    val onInfo: Color,
    val infoContainer: Color,
    val onInfoContainer: Color,
    val disabledText: Color,
    val strongOutline: Color,
    val divider: Color
)

internal val QuartzExtendedColors = PrismaExtendedColors(
    success = Color(0xFF286747),
    onSuccess = Color(0xFFFFFFFF),
    successContainer = Color(0xFFD0F0D9),
    onSuccessContainer = Color(0xFF103A25),
    warning = Color(0xFF805500),
    onWarning = Color(0xFFFFFFFF),
    warningContainer = Color(0xFFFFE8B4),
    onWarningContainer = Color(0xFF2E1B00),
    info = Color(0xFF185E7C),
    onInfo = Color(0xFFFFFFFF),
    infoContainer = Color(0xFFD6EBF5),
    onInfoContainer = Color(0xFF003047),
    disabledText = Color(0xFF999FA2),
    strongOutline = Color(0xFF667276),
    divider = Color(0xFFDCE4E7)
)

internal val ObsidianExtendedColors = PrismaExtendedColors(
    success = Color(0xFF91D5A8),
    onSuccess = Color(0xFF103A25),
    successContainer = Color(0xFF1E4F36),
    onSuccessContainer = Color(0xFFD0F0D9),
    warning = Color(0xFFF2C66D),
    onWarning = Color(0xFF3E2C07),
    warningContainer = Color(0xFF5B420C),
    onWarningContainer = Color(0xFFFFE8B4),
    info = Color(0xFF8FCBE8),
    onInfo = Color(0xFF143446),
    infoContainer = Color(0xFF204A61),
    onInfoContainer = Color(0xFFD6EBF5),
    disabledText = Color(0xFF6E6E6E),
    strongOutline = Color(0xFF8A8A8A),
    divider = Color(0xFF303030)
)

internal val LocalPrismaExtendedColors = staticCompositionLocalOf {
    QuartzExtendedColors
}

/** Permite consumir los tokens semánticos con `MaterialTheme.prismaColors`. */
internal val MaterialTheme.prismaColors: PrismaExtendedColors
    @Composable
    @ReadOnlyComposable
    get() = LocalPrismaExtendedColors.current
