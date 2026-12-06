package dev.elfast.prisma.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val PrismaBackground = Color(0xFF121212)
val PrismaSurface = Color(0xFF1B1F26)
val PrismaSurfaceVariant = Color(0xFF252B34)
val PrismaBlue = Color(0xFF3975DB)
val PrismaBlueBright = Color(0xFF79A7F5)
val PrismaText = Color(0xFFF4F5F8)
val PrismaMuted = Color(0xFFA6AFBD)
val PrismaGreen = Color(0xFF64C6A2)
val PrismaGold = Color(0xFFE6B968)

private val PrismaDarkColors = darkColorScheme(
    primary = PrismaBlue, onPrimary = Color.White,
    secondary = PrismaBlueBright, onSecondary = Color(0xFF071426),
    background = PrismaBackground, onBackground = PrismaText,
    surface = PrismaSurface, onSurface = PrismaText,
    surfaceVariant = PrismaSurfaceVariant, onSurfaceVariant = PrismaMuted,
    outline = Color(0xFF414956), error = Color(0xFFFF6B75)
)

@Composable
fun PrismaTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = PrismaDarkColors, content = content)
}
