package dev.elfast.prisma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dev.elfast.prisma.data.PrismaRepository
import dev.elfast.prisma.ui.PrismaApp
import dev.elfast.prisma.ui.theme.PrismaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = PrismaRepository(applicationContext)
        setContent { PrismaTheme { PrismaApp(repository) } }
    }
}
