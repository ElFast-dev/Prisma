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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
    Surface(color = PrismaSurface, shape = RoundedCornerShape(18.dp), modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
            Text("Entorno de pruebas", color = PrismaText, style = MaterialTheme.typography.titleMedium)
            Text(
                "Un espacio separado para comprobar Prisma con un catálogo y actividad ficticios. No carga contenido automáticamente ni modifica el catálogo normal.",
                color = PrismaMuted,
                fontSize = 12.sp
            )
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(
                    if (enabled) "Entorno activado" else "Entorno desactivado",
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
                ) { Text("Configurar entorno de pruebas", color = Color.White) }
                Text(
                    "Al desactivarlo, los datos de prueba quedan ocultos. En este prototipo se conservan solo durante la sesión y puedes borrarlos desde las herramientas.",
                    color = PrismaMuted,
                    fontSize = 11.sp
                )
            } else {
                Text("Disponible únicamente en compilaciones internas de desarrollo.", color = PrismaMuted, fontSize = 11.sp)
            }
        }
    }
}

@Composable
fun DeveloperToolsScreen(
    catalogueCount: Int,
    demoCatalogLoaded: Boolean,
    watchedCount: Int,
    pendingCount: Int,
    listCount: Int,
    onLoadDemoCatalog: () -> Unit,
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
        Text(
            "Los cambios de este espacio no son datos personales. Se usan únicamente para comprobar pantallas y flujos.",
            color = PrismaMuted,
            fontSize = 12.sp
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DeveloperMetric("Fichas", catalogueCount, Modifier.weight(1f))
            DeveloperMetric("Vistas", watchedCount, Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DeveloperMetric("Pendientes", pendingCount, Modifier.weight(1f))
            DeveloperMetric("Listas", listCount, Modifier.weight(1f))
        }

        Surface(color = PrismaSurface, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Text("1. Catálogo ficticio", color = PrismaText, fontWeight = FontWeight.SemiBold)
                Text(
                    "Carga ocho películas y tres series de muestra para probar Inicio, Descubrir, búsqueda y fichas. La aplicación recién instalada no incluye ninguna de estas carátulas.",
                    color = PrismaMuted,
                    fontSize = 12.sp
                )
                Button(
                    onClick = onLoadDemoCatalog,
                    enabled = !demoCatalogLoaded,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                ) {
                    Text(
                        if (demoCatalogLoaded) "Catálogo de muestra cargado" else "Cargar catálogo de muestra",
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }
                Text(
                    if (demoCatalogLoaded) "El catálogo de muestra ya está en el entorno." else "Todavía no hay fichas de muestra.",
                    color = PrismaMuted,
                    fontSize = 11.sp
                )
            }
        }

        Surface(color = PrismaSurface, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("2. Crear fichas adicionales", color = PrismaText, fontWeight = FontWeight.SemiBold)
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
                ) { Text("Crear ficha", color = Color.White) }
                Text(
                    "También puedes añadir un lote de diez fichas ficticias, cinco de cada tipo.",
                    color = PrismaMuted,
                    fontSize = 11.sp
                )
                TextButton(onClick = onAddBatch, modifier = Modifier.fillMaxWidth()) {
                    Text("Añadir 10 fichas", color = PrismaBlue)
                }
            }
        }

        Surface(color = PrismaSurface, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("3. Actividad personal de ejemplo", color = PrismaText, fontWeight = FontWeight.SemiBold)
                Text(
                    "Añade títulos a Vistas y Pendientes, crea repeticiones de visionado con distintas notas y una lista con películas y series. Requiere fichas de muestra.",
                    color = PrismaMuted,
                    fontSize = 12.sp
                )
                Button(
                    onClick = onPrepareLibrary,
                    enabled = catalogueCount >= 4,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                ) { Text("Cargar actividad de ejemplo", color = Color.White) }
            }
        }

        Surface(color = PrismaSurfaceVariant, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Restablecer entorno", color = PrismaText, fontWeight = FontWeight.SemiBold)
                Text(
                    "Vacía el catálogo ficticio, Vistas, Pendientes, Visionados, clasificaciones y listas. No afecta al catálogo normal.",
                    color = PrismaMuted,
                    fontSize = 12.sp
                )
                TextButton(onClick = { showResetDialog = true }, modifier = Modifier.fillMaxWidth()) {
                    Text("Borrar todos los datos de prueba", color = PrismaBlue)
                }
            }
        }
        Spacer(Modifier.padding(bottom = 16.dp))
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("¿Borrar el entorno de pruebas?") },
            text = {
                Text("Se eliminarán las fichas y la actividad ficticia de esta sesión. El catálogo normal y los datos reales no se modifican.")
            },
            confirmButton = {
                TextButton(onClick = {
                    onReset()
                    showResetDialog = false
                }) { Text("Borrar entorno", color = PrismaBlue) }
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
