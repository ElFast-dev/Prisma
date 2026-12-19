package com.elfast.prisma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.elfast.prisma.data.preferences.PrismaPreferences
import com.elfast.prisma.data.security.TmdbCredentialVault
import com.elfast.prisma.ui.PrismaRoot

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PrismaRoot(
                preferences = PrismaPreferences(applicationContext),
                credentialVault = TmdbCredentialVault(applicationContext)
            )
        }
    }
}
