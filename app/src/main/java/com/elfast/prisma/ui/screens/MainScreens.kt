package com.elfast.prisma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(onOpenSettings: () -> Unit, onDiscover: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp, vertical = 18.dp)
    ) {
        ScreenHeader(
            eyebrow = "TU ESPACIO CINEMATOGRÁFICO",
            title = "Prisma",
            subtitle = "Descubre historias. Construye tu propio universo.",
            onOpenSettings = onOpenSettings
        )
        Spacer(Modifier.height(28.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(
                modifier = Modifier.padding(25.dp),
                verticalArrangement = Arrangement.spacedBy(17.dp)
            ) {
                Text(
                    "UNA NUEVA HISTORIA TE ESPERA",
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.72f),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.8.sp
                )
                Text(
                    "Tu próximo gran descubrimiento empieza aquí.",
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    "Explora películas y series, organiza lo que quieres ver y deja que Prisma aprenda de tus gustos.",
                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.82f),
                    style = MaterialTheme.typography.bodyMedium
                )
                Button(onClick = onDiscover, modifier = Modifier.align(Alignment.Start)) {
                    Text("Explorar Prisma")
                }
            }
        }
        Spacer(Modifier.height(22.dp))
        Text(
            "Tu experiencia, a tu manera",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(Modifier.height(8.dp))
        Text(
            "Tu biblioteca y tus preferencias se conservan en este dispositivo. La conexión con el catálogo se configura desde Ajustes.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun PersonalScreen(onOpenSettings: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp, vertical = 18.dp)
    ) {
        ScreenHeader(
            eyebrow = "TU COLECCIÓN",
            title = "Personal",
            subtitle = "Todo lo que forma parte de tu historia cinematográfica.",
            onOpenSettings = onOpenSettings
        )
        Spacer(Modifier.height(28.dp))
        EmptyStateCard(
            title = "Tu biblioteca comienza aquí",
            body = "Aquí encontrarás tus películas y series vistas, tus pendientes y tus valoraciones."
        )
    }
}

@Composable
fun DiscoverScreen(onOpenSettings: () -> Unit, tmdbConfigured: Boolean) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp, vertical = 18.dp)
    ) {
        ScreenHeader(
            eyebrow = "EXPLORA EL CATÁLOGO",
            title = "Descubrir",
            subtitle = "Encuentra tu próxima película o serie.",
            onOpenSettings = onOpenSettings
        )
        Spacer(Modifier.height(28.dp))
        EmptyStateCard(
            title = if (tmdbConfigured) "Tu catálogo está preparado" else "Conecta tu catálogo",
            body = if (tmdbConfigured) {
                "La credencial está configurada. La exploración y la búsqueda se habilitarán al completar la conexión del catálogo."
            } else {
                "Añade tu propia credencial TMDB desde Ajustes para preparar la conexión del catálogo."
            }
        )
        if (!tmdbConfigured) {
            Spacer(Modifier.height(14.dp))
            OutlinedButton(onClick = onOpenSettings, modifier = Modifier.fillMaxWidth()) {
                Text("Configurar TMDB")
            }
        }
    }
}

@Composable
private fun ScreenHeader(
    eyebrow: String,
    title: String,
    subtitle: String,
    onOpenSettings: () -> Unit
) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                eyebrow,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )
            Spacer(Modifier.height(7.dp))
            Text(
                title,
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(5.dp))
            Text(
                subtitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )
        }
        IconButton(onClick = onOpenSettings, modifier = Modifier.size(48.dp)) {
            Icon(
                Icons.Outlined.Settings,
                contentDescription = "Ajustes",
                tint = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun EmptyStateCard(title: String, body: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Text(
                title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
