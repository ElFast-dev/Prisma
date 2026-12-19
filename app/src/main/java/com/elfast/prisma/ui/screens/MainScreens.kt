package com.elfast.prisma.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onOpenSettings: () -> Unit,
    onDiscover: () -> Unit,
    tmdbConfigured: Boolean
) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        SettingsAction(onOpenSettings)
        Spacer(Modifier.height(20.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = if (tmdbConfigured) {
                        "La búsqueda y exploración del catálogo todavía están en desarrollo."
                    } else {
                        "Configura tu credencial TMDB desde Ajustes para habilitar el catálogo."
                    },
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge
                )
                if (tmdbConfigured) {
                    OutlinedButton(onClick = onDiscover, modifier = Modifier.align(Alignment.Start)) {
                        Text("Abrir catálogo")
                    }
                } else {
                    Button(onClick = onOpenSettings, modifier = Modifier.align(Alignment.Start)) {
                        Text("Configurar TMDB")
                    }
                }
            }
        }
    }
}

@Composable
fun PersonalScreen(onOpenSettings: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        SettingsAction(onOpenSettings)
        Spacer(Modifier.height(20.dp))
        EmptyStateCard(
            title = "Biblioteca vacía",
            body = "Las películas y series que guardes aparecerán aquí."
        )
    }
}

@Composable
fun DiscoverScreen(onOpenSettings: () -> Unit, tmdbConfigured: Boolean) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp, vertical = 12.dp)
    ) {
        SettingsAction(onOpenSettings)
        Spacer(Modifier.height(20.dp))
        EmptyStateCard(
            title = if (tmdbConfigured) "Catálogo no disponible" else "TMDB no configurado",
            body = if (tmdbConfigured) {
                "La integración de búsqueda y exploración todavía está en desarrollo."
            } else {
                "Añade tu credencial TMDB desde Ajustes para preparar la conexión."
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
private fun SettingsAction(onOpenSettings: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onOpenSettings, modifier = Modifier.size(44.dp)) {
            Icon(
                Icons.Outlined.Settings,
                contentDescription = "Ajustes",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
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
                style = MaterialTheme.typography.titleMedium,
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
