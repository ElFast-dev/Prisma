package com.jcw.prisma

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/**
 * Selecciona el modo claro/oscuro sin fijar aún las paletas definitivas de Prisma.
 *
 * Material 3 conserva aquí sus esquemas predeterminados hasta que el diseño visual
 * de Obsidiana y Cuarzo sea definido y aprobado.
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

    val view = LocalView.current
    SideEffect {
        val activity = view.context.findActivity()
        activity?.window?.let { window ->
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme(),
        content = content
    )
}

private tailrec fun Context.findActivity(): Activity? =
    when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivity()
        else -> null
    }
