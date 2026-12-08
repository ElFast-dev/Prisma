package dev.elfast.prisma.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.Modifier
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.sp
import dev.elfast.prisma.ui.PrismaMotion
import dev.elfast.prisma.model.RootDestination
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.ui.theme.PrismaBlue
import dev.elfast.prisma.ui.theme.PrismaMuted
import dev.elfast.prisma.ui.theme.PrismaSurface
import dev.elfast.prisma.ui.theme.PrismaSurfaceVariant
import dev.elfast.prisma.ui.theme.PrismaText

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun IntegratedSearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    active: Boolean,
    onActivate: () -> Unit,
    onClose: () -> Unit,
    onSubmit: () -> Unit,
    onFiltersClick: () -> Unit,
    onSettingsClick: () -> Unit,
    modifier: Modifier = Modifier,
    hasActiveFilters: Boolean = false
) {
    val focusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current
    LaunchedEffect(active) {
        if (active) {
            focusRequester.requestFocus()
            keyboardController?.show()
        } else {
            keyboardController?.hide()
        }
    }
    Surface(modifier = modifier.fillMaxWidth().height(48.dp), color = PrismaSurfaceVariant, shape = CircleShape) {
        Row(Modifier.padding(start = 5.dp, end = 2.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = { if (active) onClose() else onActivate() },
                modifier = Modifier.size(48.dp).semantics {
                    contentDescription = if (active) "Cerrar búsqueda" else "Buscar"
                }
            ) {
                AnimatedContent(
                    targetState = active,
                    transitionSpec = {
                        (fadeIn(tween(PrismaMotion.ControlMillis)) +
                            scaleIn(initialScale = 0.82f, animationSpec = tween(PrismaMotion.ControlMillis))) togetherWith
                            fadeOut(tween(PrismaMotion.ControlMillis / 2))
                    },
                    label = "search-mode-icon"
                ) { isActive ->
                    Icon(
                        if (isActive) Icons.Filled.Close else Icons.Filled.Search,
                        contentDescription = null,
                        tint = if (isActive) PrismaText else PrismaMuted,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
            Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.CenterStart) {
                if (active) {
                    BasicTextField(
                        value = value,
                        onValueChange = onValueChange,
                        singleLine = true,
                        textStyle = TextStyle(color = PrismaText, fontSize = 15.sp),
                        cursorBrush = SolidColor(PrismaBlue),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = {
                            onSubmit()
                            keyboardController?.hide()
                        }),
                        decorationBox = { inner ->
                            Box {
                                if (value.isEmpty()) Text("Buscar...", color = PrismaMuted, fontSize = 15.sp)
                                inner()
                            }
                        },
                        modifier = Modifier.fillMaxWidth().focusRequester(focusRequester)
                    )
                } else {
                    Text(
                        value.ifBlank { "Buscar..." },
                        color = if (value.isBlank()) PrismaMuted else PrismaText,
                        fontSize = 15.sp,
                        modifier = Modifier.fillMaxWidth().clickable(onClick = onActivate)
                    )
                }
            }
            AnimatedVisibility(
                visible = !active,
                enter = fadeIn(tween(PrismaMotion.ControlMillis)) +
                    expandHorizontally(animationSpec = tween(PrismaMotion.ControlMillis), expandFrom = Alignment.End),
                exit = fadeOut(tween(PrismaMotion.ControlMillis / 2)) +
                    shrinkHorizontally(animationSpec = tween(PrismaMotion.ControlMillis), shrinkTowards = Alignment.End)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box {
                        IconButton(
                            onClick = onFiltersClick,
                            modifier = Modifier.size(48.dp).semantics { contentDescription = "Filtros" }
                        ) {
                            Icon(Icons.Filled.Tune, contentDescription = null, tint = if (hasActiveFilters) PrismaBlue else PrismaText)
                        }
                        if (hasActiveFilters) {
                            Box(
                                Modifier.align(Alignment.TopEnd).padding(top = 7.dp, end = 7.dp)
                                    .size(6.dp).background(PrismaBlue, CircleShape)
                            )
                        }
                    }
                    Box(Modifier.width(1.dp).height(23.dp).background(PrismaMuted.copy(alpha = 0.28f)))
                    IconButton(
                        onClick = onSettingsClick,
                        modifier = Modifier.size(48.dp).semantics { contentDescription = "Ajustes" }
                    ) {
                        Icon(Icons.Filled.Settings, contentDescription = null, tint = PrismaText)
                    }
                }
            }
        }
    }
}

@Composable
fun RootNavigationPill(selected: RootDestination, onSelect: (RootDestination) -> Unit, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, shape = CircleShape, color = PrismaSurface.copy(alpha = 0.96f), shadowElevation = 12.dp, tonalElevation = 4.dp) {
        Row(Modifier.padding(horizontal = 7.dp, vertical = 7.dp), horizontalArrangement = Arrangement.spacedBy(5.dp), verticalAlignment = Alignment.CenterVertically) {
            RootPillItem("Personal", Icons.Filled.PersonOutline, selected == RootDestination.PERSONAL) { onSelect(RootDestination.PERSONAL) }
            RootPillItem(null, Icons.Filled.Home, selected == RootDestination.HOME) { onSelect(RootDestination.HOME) }
            RootPillItem("Descubrir", Icons.Filled.Explore, selected == RootDestination.DISCOVER) { onSelect(RootDestination.DISCOVER) }
        }
    }
}

@Composable
private fun RootPillItem(label: String?, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit) {
    val backgroundColor by animateColorAsState(
        targetValue = if (selected) PrismaBlue.copy(alpha = 0.92f) else androidx.compose.ui.graphics.Color.Transparent,
        animationSpec = tween(PrismaMotion.ControlMillis),
        label = "root-pill-background"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) androidx.compose.ui.graphics.Color.White else PrismaText,
        animationSpec = tween(PrismaMotion.ControlMillis),
        label = "root-pill-content"
    )
    Surface(
        modifier = Modifier.height(48.dp).clip(CircleShape).clickable(onClick = onClick),
        shape = CircleShape,
        color = backgroundColor
    ) {
        Row(Modifier.padding(horizontal = if (label == null) 17.dp else 14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            Icon(icon, contentDescription = label ?: "Inicio", tint = contentColor, modifier = Modifier.size(21.dp))
            if (label != null) {
                Spacer(Modifier.width(7.dp))
                Text(label, color = contentColor, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
fun ContentTypePill(selected: MediaType, onSelect: (MediaType) -> Unit, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = PrismaSurface.copy(alpha = 0.97f),
        shadowElevation = 12.dp,
        tonalElevation = 4.dp
    ) {
        Row(
            Modifier.padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MediaType.values().forEach { type ->
                val active = selected == type
                val segmentColor by animateColorAsState(
                    targetValue = if (active) PrismaBlue else androidx.compose.ui.graphics.Color.Transparent,
                    animationSpec = tween(PrismaMotion.ControlMillis),
                    label = "content-type-segment"
                )
                val labelColor by animateColorAsState(
                    targetValue = if (active) androidx.compose.ui.graphics.Color.White else PrismaText,
                    animationSpec = tween(PrismaMotion.ControlMillis),
                    label = "content-type-label"
                )
                Surface(
                    modifier = Modifier.height(48.dp).clip(CircleShape).selectable(
                        selected = active,
                        role = Role.RadioButton,
                        onClick = { onSelect(type) }
                    ),
                    shape = CircleShape,
                    color = segmentColor
                ) {
                    Box(Modifier.padding(horizontal = 20.dp), contentAlignment = Alignment.Center) {
                        Text(type.label, color = labelColor, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun ScreenHeader(title: String, onBack: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onBack, modifier = Modifier.size(48.dp)) {
            Icon(Icons.Filled.ArrowBack, contentDescription = "Volver", tint = PrismaText)
        }
        Text(title, color = PrismaText, style = MaterialTheme.typography.titleLarge)
    }
}

@Composable
fun SectionTitle(title: String, trailing: String? = null, onTrailingClick: (() -> Unit)? = null) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title, color = PrismaText, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.weight(1f))
        if (trailing != null) Text(trailing, color = PrismaBlue, style = MaterialTheme.typography.labelLarge, modifier = if (onTrailingClick != null) Modifier.clip(RoundedCornerShape(8.dp)).clickable(onClick = onTrailingClick) else Modifier)
    }
}
