package dev.elfast.prisma.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.ui.theme.PrismaBlue
import dev.elfast.prisma.ui.theme.PrismaMuted
import dev.elfast.prisma.ui.theme.PrismaSurface
import dev.elfast.prisma.ui.theme.PrismaSurfaceVariant
import dev.elfast.prisma.ui.theme.PrismaText

@Composable
fun DeveloperModeSettingsSection(
    enabled: Boolean,
    onEnabledChange: (Boolean) -> Unit,
    onOpenTools: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = PrismaSurface,
        shape = RoundedCornerShape(18.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Modo de pruebas", color = PrismaText, style = MaterialTheme.typography.titleMedium)
            Text(
                "Activa herramientas temporales para crear fichas de muestra y preparar datos de Biblioteca. Solo aparece en compilaciones de desarrollo.",
                color = PrismaMuted,
                fontSize = 12.sp
            )
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    if (enabled) "Modo activado" else "Modo desactivado",
                    color = if (enabled) PrismaBlue else PrismaMuted,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
                Switch(checked = enabled, onCheckedChange = onEnabledChange)
            }
            if (enabled) {
                Button(
                    onClick = onOpenTools,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                ) {
                    Text("Abrir herramientas de prueba", color = Color.White)
                }
            }
        }
    }
}

@Composable
fun DeveloperToolsScreen(
    catalogueCount: Int,
    generatedCount: Int,
    watchedCount: Int,
    pendingCount: Int,
    listCount: Int,
    onAddCustom: (String, MediaType) -> Unit,
    onAddBatch: () -> Unit,
    onPrepareLibrary: () -> Unit,
    onReset: () -> Unit
) {
    var customTitle by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf(MediaType.MOVIE) }
    var showResetDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DeveloperMetric("Fichas", catalogueCount, Modifier.weight(1f))
            DeveloperMetric("Vistas", watchedCount, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DeveloperMetric("Pendientes", pendingCount, Modifier.weight(1f))
            DeveloperMetric("Listas", listCount, Modifier.weight(1f))
        }

        Surface(color = PrismaSurface, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Crear ficha de prueba", color = PrismaText, fontWeight = FontWeight.SemiBold)
                OutlinedTextField(
                    value = customTitle,
                    onValueChange = { customTitle = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = { Text("Nombre de la película o serie") }
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = selectedType == MediaType.MOVIE,
                        onClick = { selectedType = MediaType.MOVIE },
                        label = { Text("Película") }
                    )
                    FilterChip(
                        selected = selectedType == MediaType.TV,
                        onClick = { selectedType = MediaType.TV },
                        label = { Text("Serie") }
                    )
                }
                Button(
                    onClick = {
                        onAddCustom(customTitle.trim(), selectedType)
                        customTitle = ""
                    },
                    enabled = customTitle.isNotBlank(),
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                ) {
                    Text("Crear ficha", color = Color.White)
                }
            }
        }

        Surface(color = PrismaSurface, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Ampliar el catálogo", color = PrismaText, fontWeight = FontWeight.SemiBold)
                Text(
                    "Añade diez fichas ficticias: cinco películas y cinco series. Se incorporan a Inicio, Descubrir, búsqueda y las superficies que consultan el catálogo.",
                    color = PrismaMuted,
                    fontSize = 12.sp
                )
                Button(
                    onClick = onAddBatch,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                ) {
                    Text("Añadir 10 fichas", color = Color.White)
                }
                Text("$generatedCount fichas añadidas en esta sesión", color = PrismaMuted, fontSize = 11.sp)
            }
        }

        Surface(color = PrismaSurface, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Preparar Biblioteca y Perfil", color = PrismaText, fontWeight = FontWeight.SemiBold)
                Text(
                    "Crea una muestra con películas y series vistas, visionados repetidos, notas globales y por visionado, títulos pendientes, listas y búsquedas recientes.",
                    color = PrismaMuted,
                    fontSize = 12.sp
                )
                Button(
                    onClick = onPrepareLibrary,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                ) {
                    Text("Cargar datos de prueba", color = Color.White)
                }
            }
        }

        Surface(color = PrismaSurfaceVariant, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Restablecer entorno", color = PrismaText, fontWeight = FontWeight.SemiBold)
                Text(
                    "Elimina las fichas añadidas y limpia los datos temporales de Vistas, Pendientes, Visionados, clasificaciones, listas y búsquedas de esta sesión.",
                    color = PrismaMuted,
                    fontSize = 12.sp
                )
                TextButton(onClick = { showResetDialog = true }, modifier = Modifier.fillMaxWidth()) {
                    Text("Restablecer datos de prueba", color = PrismaBlue)
                }
            }
        }
        Spacer(Modifier.padding(bottom = 16.dp))
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("¿Restablecer los datos de prueba?") },
            text = { Text("Se eliminarán las fichas creadas y se vaciarán los datos temporales de esta sesión. El catálogo original permanecerá intacto.") },
            confirmButton = {
                TextButton(onClick = {
                    onReset()
                    showResetDialog = false
                }) {
                    Text("Restablecer", color = PrismaBlue)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) { Text("Cancelar") }
            },
            containerColor = PrismaSurface
        )
    }
}

@Composable
private fun DeveloperMetric(label: String, value: Int, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, color = PrismaSurface, shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(horizontal = 13.dp, vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(value.toString(), color = PrismaText, fontSize = 21.sp, fontWeight = FontWeight.SemiBold)
            Text(label, color = PrismaMuted, fontSize = 11.sp)
        }
    }
}
