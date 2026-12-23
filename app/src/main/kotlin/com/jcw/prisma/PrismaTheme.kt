package com.jcw.prisma

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/**
 * Aplica la paleta azul moderada correspondiente al modo efectivo de Prisma.
 *
 * Automático sigue Android; Obsidiana y Cuarzo fuerzan sus esquemas de marca.
 * La tipografía y las formas conservan Material 3 mientras sus valores finales
 * permanecen pendientes de definición.
 */
@Composable
internal fun PrismaTheme(
    appearanceMode: AppearanceMode,
    content: @Composable () -> Unit
) {
    val darkTheme = when (appearanceMode) {
        AppearanceMode.AUTOMATIC -> isSystemInDarkTheme()
        AppearanceMode.OBSIDIAN -> true
        AppearanceMode.QUARTZ -> false
    }

    val colorScheme = if (darkTheme) ObsidianColorScheme else QuartzColorScheme
    val extendedColors = if (darkTheme) ObsidianExtendedColors else QuartzExtendedColors

    val view = LocalView.current
    SideEffect {
        val activity = view.context.findActivity()
        activity?.window?.let { window ->
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(colorScheme = colorScheme) {
        CompositionLocalProvider(
            LocalPrismaExtendedColors provides extendedColors,
            content = content
        )
    }
}

private tailrec fun Context.findActivity(): Activity? =
    when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivity()
        else -> null
    }
