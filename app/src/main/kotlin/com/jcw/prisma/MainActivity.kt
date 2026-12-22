package com.jcw.prisma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/**
 * Actividad de entrada de Prisma.
 *
 * Conserva la pantalla de inicio visible hasta conocer la apariencia guardada,
 * para que Compose no muestre primero un tema provisional.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        var appearanceModeLoaded = false
        splashScreen.setKeepOnScreenCondition { !appearanceModeLoaded }

        enableEdgeToEdge()

        lifecycleScope.launch {
            val initialAppearanceMode = applicationContext
                .observeAppearanceMode()
                .first()

            setContent {
                PrismaApp(initialAppearanceMode = initialAppearanceMode)
            }
            appearanceModeLoaded = true
        }
    }
}
