package dev.elfast.prisma.ui.screens

import android.app.DatePickerDialog
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Tv
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.ProgressBarRangeInfo
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.progressBarRangeInfo
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.setProgress
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.elfast.prisma.ui.PrismaMotion
import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.model.PersonCredit
import dev.elfast.prisma.model.WatchEvent
import dev.elfast.prisma.model.formatCalendarDate
import dev.elfast.prisma.model.parseCalendarDate
import dev.elfast.prisma.model.sortWatchEventsByWatchedDate
import dev.elfast.prisma.ui.components.BackdropArtwork
import dev.elfast.prisma.ui.components.PosterArtwork
import dev.elfast.prisma.ui.components.SectionTitle
import dev.elfast.prisma.ui.theme.PrismaBlue
import dev.elfast.prisma.ui.theme.PrismaBlueBright
import dev.elfast.prisma.ui.theme.PrismaGold
import dev.elfast.prisma.ui.theme.PrismaGreen
import dev.elfast.prisma.ui.theme.PrismaMuted
import dev.elfast.prisma.ui.theme.PrismaSurface
import dev.elfast.prisma.ui.theme.PrismaSurfaceVariant
import dev.elfast.prisma.ui.theme.PrismaText
import java.time.LocalDate
import java.util.Calendar
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    item: MediaItem,
    recommendations: List<MediaItem>,
    lists: List<String>,
    listsContainingItem: Set<String>,
    watchEvents: List<WatchEvent>,
    pending: Boolean,
    rating: Int?,
    onBack: () -> Unit,
    onAddWatched: (String) -> Unit,
    onDeleteWatchEvent: (String) -> Unit,
    onRateWatchEvent: (String, Int?) -> Unit,
    onTogglePending: () -> Unit,
    onSaveRating: (Int) -> Unit,
    onClearRating: () -> Unit,
    onAddToList: (String) -> Unit,
    onOpenCollection: (String) -> Unit,
    onOpenPerson: (PersonCredit) -> Unit,
    onOpenCredits: (String) -> Unit,
    onOpenRecommendation: (MediaItem) -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
    var showWatchOptions by remember { mutableStateOf(false) }
    var showWatchHistory by remember { mutableStateOf(false) }
    var showListPicker by remember { mutableStateOf(false) }
    var showClassify by remember { mutableStateOf(false) }
    var showActionInfo by remember { mutableStateOf<String?>(null) }
    var synopsisExpanded by rememberSaveable(item.id) { mutableStateOf(false) }
    var editingWatchEventId by remember(item.id) { mutableStateOf<String?>(null) }
    var eventToDelete by remember(item.id) { mutableStateOf<String?>(null) }
    var reopenWatchHistoryAfterClassification by remember(item.id) { mutableStateOf(false) }
    var selectedRating by remember(item.id) { mutableIntStateOf(rating ?: 0) }
    val context = LocalContext.current
    val watchHistoryListState = rememberLazyListState()
    val orderedWatchEvents = remember(watchEvents) { sortWatchEventsByWatchedDate(watchEvents) }

    fun closeClassification() {
        showClassify = false
        editingWatchEventId = null
        if (reopenWatchHistoryAfterClassification) {
            reopenWatchHistoryAfterClassification = false
            showWatchHistory = true
        }
    }
    val lastWatched = orderedWatchEvents.firstOrNull()?.watchedOn
    val nextViewingNumber = watchEvents.size + 1

    LazyColumn(
        modifier = Modifier.fillMaxSize().navigationBarsPadding(),
        contentPadding = PaddingValues(bottom = 28.dp)
    ) {
        item {
            BackdropArtwork(item = item, modifier = Modifier.fillMaxWidth().height(278.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 46.dp, start = 12.dp, end = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.size(48.dp).background(Color.Black.copy(alpha = 0.36f), CircleShape)
                    ) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                    Box {
                        IconButton(
                            onClick = { menuExpanded = true },
                            modifier = Modifier.size(48.dp).background(Color.Black.copy(alpha = 0.36f), CircleShape)
                        ) {
                            Icon(Icons.Filled.MoreVert, contentDescription = "Más opciones", tint = Color.White)
                        }
                        DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                            DropdownMenuItem(
                                text = { Text("Listas") },
                                onClick = { menuExpanded = false; showListPicker = true }
                            )
                            DropdownMenuItem(
                                text = { Text("Colecciones") },
                                onClick = {
                                    menuExpanded = false
                                    if (item.collection != null) onOpenCollection(item.collection)
                                    else showActionInfo = "Este título no tiene una colección registrada en el catálogo de demostración."
                                }
                            )
                        }
                    }
                }
                Column(
                    modifier = Modifier.align(Alignment.BottomStart).fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 17.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Text(
                        item.title,
                        color = Color.White,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2
                    )
                    Text(
                        item.originalTitle,
                        color = Color.White.copy(alpha = 0.84f),
                        style = MaterialTheme.typography.bodyMedium,
                        maxLines = 1
                    )
                }
            }
        }
        item {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 13.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        item.releaseDate + "  |  (" + item.countryCode + ")  |  " + item.runtime + "  |  " + item.genres.joinToString(", "),
                        color = PrismaText,
                        fontSize = 12.sp,
                        maxLines = 1,
                        softWrap = false
                    )
                }
                Text(item.status, color = PrismaMuted, fontSize = 11.sp)
            }
        }
        item {
            if (watchEvents.isEmpty()) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    Button(
                        onClick = { showWatchOptions = true },
                        modifier = Modifier.weight(1f).height(49.dp),
                        shape = RoundedCornerShape(13.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                    ) {
                        Text("AÑADIR A VISTAS", color = Color.White, fontSize = 12.sp, maxLines = 1)
                    }
                    Button(
                        onClick = onTogglePending,
                        modifier = Modifier.weight(1f).height(49.dp),
                        shape = RoundedCornerShape(13.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (pending) PrismaBlue.copy(alpha = 0.2f) else PrismaSurfaceVariant
                        )
                    ) {
                        Text(
                            if (pending) "EN PENDIENTES" else "PENDIENTES",
                            color = PrismaText,
                            fontSize = 12.sp,
                            maxLines = 1
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Button(
                        onClick = { showWatchOptions = true },
                        modifier = Modifier.fillMaxWidth().height(49.dp),
                        shape = RoundedCornerShape(13.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                    ) {
                        Text("AGREGAR VISIONADO ($nextViewingNumber)", color = Color.White, fontSize = 13.sp, maxLines = 1)
                    }
                    if (lastWatched != null) {
                        Text(
                            "Último visionado: " + formatCalendarDate(lastWatched.orEmpty()),
                            color = PrismaMuted,
                            fontSize = 11.sp,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
        item {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .animateContentSize(animationSpec = tween(PrismaMotion.ContentMillis, easing = FastOutSlowInEasing))
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { synopsisExpanded = !synopsisExpanded }
                    .padding(horizontal = 18.dp, vertical = 17.dp)
            ) {
                Text(
                    item.overview,
                    color = PrismaText.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = if (synopsisExpanded) Int.MAX_VALUE else 4,
                    overflow = TextOverflow.Ellipsis
                )
                if (item.overview.length > 150) {
                    Text(
                        if (synopsisExpanded) "Mostrar menos" else "Leer más",
                        color = PrismaBlueBright,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(top = 5.dp)
                    )
                }
            }
        }
        item {
            BoxWithConstraints(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp)
            ) {
                // Four 78dp actions plus three 7dp gaps.
                val actionsFit = maxWidth >= 333.dp
                Row(
                    modifier = if (actionsFit) Modifier.fillMaxWidth()
                    else Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = if (actionsFit) {
                        Arrangement.spacedBy(7.dp, Alignment.CenterHorizontally)
                    } else {
                        Arrangement.spacedBy(7.dp)
                    }
                ) {
                    DetailAction("Clasificar", Icons.Filled.Star, PrismaGold) {
                        editingWatchEventId = null
                        reopenWatchHistoryAfterClassification = false
                        selectedRating = rating ?: 0
                        showClassify = true
                    }
                    DetailAction("Dónde ver", Icons.Filled.Tv, PrismaBlueBright) {
                        showActionInfo = "La disponibilidad por región se conectará con TMDB en la siguiente iteración."
                    }
                    DetailAction("Tráiler", Icons.Filled.PlayCircle, PrismaBlueBright) {
                        showActionInfo = "Los tráileres oficiales se cargarán desde los vídeos disponibles en TMDB."
                    }
                    DetailAction("Visionados", Icons.Filled.History, PrismaBlueBright) {
                        showWatchHistory = true
                    }
                }
            }
        }
        item {
            Column(Modifier.padding(top = 20.dp)) {
                SectionTitle("Reparto y equipo")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(item.people, key = { "${it.name}|${it.role}|${it.initials}" }) { person ->
                        PersonCard(person = person, onClick = { onOpenPerson(person) })
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 15.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CreditButton("Dirección") { onOpenCredits("Dirección") }
                    CreditButton("Escritores") { onOpenCredits("Escritores") }
                    CreditButton("Música") { onOpenCredits("Música") }
                }
            }
        }
        item {
            Column(Modifier.padding(top = 3.dp)) {
                SectionTitle("También podría gustarte")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(recommendations, key = { it.id }) { recommendation ->
                        Column(
                            modifier = Modifier.width(116.dp).clip(RoundedCornerShape(8.dp))
                                .clickable { onOpenRecommendation(recommendation) }
                        ) {
                            PosterArtwork(
                                item = recommendation,
                                modifier = Modifier.fillMaxWidth().aspectRatio(0.68f),
                                showTitle = false
                            )
                        }
                    }
                }
            }
        }
    }

    if (showWatchOptions) {
        ModalBottomSheet(onDismissRequest = { showWatchOptions = false }, containerColor = PrismaSurface) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Agregar visionado", color = PrismaText, style = MaterialTheme.typography.titleLarge)
                Text(
                    "Ahora",
                    color = PrismaText,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable {
                        onAddWatched(LocalDate.now().toString())
                        showWatchOptions = false
                    }.padding(vertical = 15.dp)
                )
                SheetDivider()
                Text(
                    "Día de estreno",
                    color = PrismaText,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable {
                        val releaseDate = parseCalendarDate(item.releaseDate)
                        when {
                            releaseDate == null -> {
                                showWatchOptions = false
                                showActionInfo = "No se pudo determinar la fecha de estreno de este título."
                            }
                            releaseDate.isAfter(LocalDate.now()) -> {
                                showWatchOptions = false
                                showActionInfo = "La fecha de estreno todavía es futura. Puedes registrar el visionado cuando haya ocurrido."
                            }
                            else -> {
                                onAddWatched(releaseDate.toString())
                                showWatchOptions = false
                            }
                        }
                    }.padding(vertical = 15.dp)
                )
                SheetDivider()
                Text(
                    "Seleccionar fecha",
                    color = PrismaText,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.fillMaxWidth().clickable {
                        showWatchOptions = false
                        val calendar = Calendar.getInstance()
                        val dialog = DatePickerDialog(
                            context,
                            { _, year, month, day ->
                                val selected = LocalDate.of(year, month + 1, day)
                                onAddWatched(selected.toString())
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                        )
                        val endOfToday = Calendar.getInstance().apply {
                            set(Calendar.HOUR_OF_DAY, 23)
                            set(Calendar.MINUTE, 59)
                            set(Calendar.SECOND, 59)
                            set(Calendar.MILLISECOND, 999)
                        }
                        dialog.datePicker.maxDate = endOfToday.timeInMillis
                        dialog.show()
                    }.padding(vertical = 15.dp)
                )
                TextButton(
                    onClick = { showWatchOptions = false },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) { Text("Cancelar", color = PrismaMuted) }
            }
        }
    }

    if (showWatchHistory) {
        ModalBottomSheet(onDismissRequest = { showWatchHistory = false }, containerColor = PrismaSurface) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp).padding(bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("Visionados (${watchEvents.size})", color = PrismaText, style = MaterialTheme.typography.titleLarge)
                if (watchEvents.isEmpty()) {
                    Text(
                        "Todavía no hay visionados registrados para este título.",
                        color = PrismaMuted,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(vertical = 10.dp)
                    )
                } else {
                    LazyColumn(
                        state = watchHistoryListState,
                        modifier = Modifier.fillMaxWidth().heightIn(max = 420.dp),
                        contentPadding = PaddingValues(bottom = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(orderedWatchEvents, key = { it.id }) { event ->
                            Surface(color = PrismaSurfaceVariant, shape = RoundedCornerShape(13.dp), modifier = Modifier.fillMaxWidth()) {
                                Column(
                                    modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Column(Modifier.weight(1f)) {
                                            Text("Visionado", color = PrismaText, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                                            Text(formatCalendarDate(event.watchedOn), color = PrismaMuted, fontSize = 12.sp)
                                        }
                                        IconButton(onClick = { eventToDelete = event.id }, modifier = Modifier.size(48.dp)) {
                                            Icon(Icons.Filled.Delete, contentDescription = "Eliminar visionado", tint = PrismaMuted)
                                        }
                                    }
                                    Text(
                                        event.ratingScore?.let { "Clasificación: $it/10" } ?: "Sin clasificación",
                                        color = event.ratingScore?.let { PrismaGold } ?: PrismaMuted,
                                        fontSize = 12.sp
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.End,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        if (event.ratingScore != null) {
                                            TextButton(onClick = { onRateWatchEvent(event.id, null) }) {
                                                Text("Quitar nota", color = PrismaMuted, fontSize = 12.sp)
                                            }
                                        }
                                        TextButton(onClick = {
                                            editingWatchEventId = event.id
                                            selectedRating = event.ratingScore ?: 0
                                            reopenWatchHistoryAfterClassification = true
                                            showWatchHistory = false
                                            showClassify = true
                                        }) {
                                            Text(
                                                if (event.ratingScore == null) "Añadir clasificación" else "Editar clasificación",
                                                color = PrismaBlueBright,
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                TextButton(onClick = { showWatchHistory = false }, modifier = Modifier.align(Alignment.CenterHorizontally)) {
                    Text("Cerrar", color = PrismaMuted)
                }
            }
        }
    }

    if (showListPicker) {
        ModalBottomSheet(onDismissRequest = { showListPicker = false }, containerColor = PrismaSurface) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).padding(bottom = 22.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Listas", color = PrismaText, style = MaterialTheme.typography.titleLarge)
                if (lists.isEmpty()) {
                    Text("Todavía no has creado listas.", color = PrismaMuted)
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().heightIn(max = 420.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        items(lists, key = { it }) { list ->
                            Row(
                                modifier = Modifier.fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable(enabled = list !in listsContainingItem) {
                                        onAddToList(list)
                                        showListPicker = false
                                    }
                                    .padding(horizontal = 12.dp, vertical = 13.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(list, color = PrismaText, modifier = Modifier.weight(1f))
                                if (list in listsContainingItem) {
                                    Icon(Icons.Filled.Check, contentDescription = "Ya está añadida", tint = PrismaBlueBright)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showClassify) {
        val editingEvent = watchEvents.firstOrNull { it.id == editingWatchEventId }
        val existingScore = editingEvent?.ratingScore ?: if (editingWatchEventId == null) rating else null
        ModalBottomSheet(
            onDismissRequest = { closeClassification() },
            containerColor = PrismaSurface
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 22.dp).padding(bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    if (editingWatchEventId == null) "Clasificar" else "Clasificar este visionado",
                    color = PrismaText,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    if (selectedRating > 0) selectedRating.toString() else "—",
                    color = PrismaGold,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Box(
                    modifier = Modifier.fillMaxWidth().height(52.dp)
                        .pointerInput(item.id, editingWatchEventId) {
                            detectTapGestures { tap ->
                                val fraction = (tap.x / size.width.toFloat()).coerceIn(0f, 0.9999f)
                                selectedRating = (fraction * 10f).toInt() + 1
                            }
                        }
                        .pointerInput(item.id, editingWatchEventId) {
                            detectHorizontalDragGestures { change, _ ->
                                change.consume()
                                val fraction = (change.position.x / size.width.toFloat()).coerceIn(0f, 0.9999f)
                                selectedRating = (fraction * 10f).toInt() + 1
                            }
                        }
                        .semantics(mergeDescendants = true) {
                            contentDescription = "Clasificación personal"
                            stateDescription = if (selectedRating > 0) "$selectedRating de 10" else "Sin clasificar"
                            progressBarRangeInfo = ProgressBarRangeInfo(
                                current = (selectedRating.takeIf { it > 0 } ?: 1).toFloat(),
                                range = 1f..10f,
                                steps = 8
                            )
                            setProgress { progress ->
                                selectedRating = progress.roundToInt().coerceIn(1, 10)
                                true
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        (1..10).forEach { number ->
                            Icon(
                                Icons.Filled.Star,
                                contentDescription = null,
                                tint = if (number <= selectedRating) PrismaGold else PrismaMuted.copy(alpha = 0.45f),
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = { closeClassification() }) {
                        Text("Cancelar", color = PrismaMuted)
                    }
                    if (existingScore != null) {
                        TextButton(onClick = {
                            if (editingWatchEventId == null) onClearRating()
                            else editingWatchEventId?.let { onRateWatchEvent(it, null) }
                            closeClassification()
                        }) {
                            Text("Eliminar clasificación", color = PrismaMuted)
                        }
                    }
                    Button(
                        onClick = {
                            if (selectedRating > 0) {
                                val eventId = editingWatchEventId
                                if (eventId == null) onSaveRating(selectedRating)
                                else onRateWatchEvent(eventId, selectedRating)
                            }
                            closeClassification()
                        },
                        enabled = selectedRating > 0,
                        colors = ButtonDefaults.buttonColors(containerColor = PrismaBlue)
                    ) { Text("Guardar", color = Color.White) }
                }
            }
        }
    }

    if (eventToDelete != null) {
        AlertDialog(
            onDismissRequest = { eventToDelete = null },
            title = { Text("Eliminar visionado", color = PrismaText) },
            text = {
                Text(
                    "Este registro se eliminará del historial de este título. Las demás visualizaciones y las clasificaciones independientes no cambiarán.",
                    color = PrismaMuted
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    eventToDelete?.let(onDeleteWatchEvent)
                    eventToDelete = null
                }) { Text("Eliminar", color = Color(0xFFE16B73)) }
            },
            dismissButton = {
                TextButton(onClick = { eventToDelete = null }) { Text("Cancelar", color = PrismaMuted) }
            },
            containerColor = PrismaSurface
        )
    }

    if (showActionInfo != null) {
        AlertDialog(
            onDismissRequest = { showActionInfo = null },
            title = { Text("Prisma", color = PrismaText) },
            text = { Text(showActionInfo.orEmpty(), color = PrismaMuted) },
            confirmButton = {
                TextButton(onClick = { showActionInfo = null }) { Text("Entendido") }
            },
            containerColor = PrismaSurface
        )
    }
}

@Composable
private fun DetailAction(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    onClick: () -> Unit
) {
    Surface(
        color = PrismaSurfaceVariant,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .width(78.dp)
                .height(70.dp)
                .padding(7.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
            Text(label, color = PrismaText, fontSize = 10.sp, maxLines = 1)
        }
    }
}

@Composable
private fun PersonCard(
    person: PersonCredit,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .width(88.dp)
            .aspectRatio(0.82f)
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.linearGradient(
                    listOf(Color(0xFF34445A), Color(0xFF202936))
                )
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = person.initials,
            color = Color.White.copy(alpha = 0.9f),
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, Color.Black.copy(alpha = 0.88f))
                    )
                )
                .padding(horizontal = 7.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                person.name,
                color = Color.White,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                person.role,
                color = Color.White.copy(alpha = 0.78f),
                fontSize = 9.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CreditButton(
    label: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier.clip(RoundedCornerShape(10.dp)).clickable(onClick = onClick),
        color = PrismaSurfaceVariant,
        shape = RoundedCornerShape(10.dp)
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
            color = PrismaText,
            fontSize = 12.sp
        )
    }
}

@Composable
private fun SheetDivider() {
    Spacer(
        Modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(PrismaSurfaceVariant)
    )
}


