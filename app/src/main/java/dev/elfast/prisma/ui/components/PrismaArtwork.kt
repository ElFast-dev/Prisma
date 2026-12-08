package dev.elfast.prisma.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import dev.elfast.prisma.model.MediaItem

private const val TMDB_IMAGE_BASE_URL = "https://image.tmdb.org/t/p/"

@Composable
fun PosterArtwork(item: MediaItem, modifier: Modifier = Modifier, showTitle: Boolean = false) {
    Box(modifier = modifier.clip(RoundedCornerShape(8.dp)).background(Brush.linearGradient(item.palette.map { Color(it) }))) {
        val posterPath = item.posterPath
        if (!posterPath.isNullOrBlank()) {
            AsyncImage(
                model = "${TMDB_IMAGE_BASE_URL}w500$posterPath",
                contentDescription = item.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            Canvas(Modifier.fillMaxSize()) {
                val width = size.width
                val height = size.height
                drawCircle(Color.White.copy(alpha = 0.12f), width * 0.46f, Offset(width * 0.72f, height * 0.31f), style = Stroke(width * 0.025f))
                drawCircle(Color.White.copy(alpha = 0.08f), width * 0.33f, Offset(width * 0.72f, height * 0.31f))
                drawLine(Color.White.copy(alpha = 0.14f), Offset(0f, height * 0.74f), Offset(width, height * 0.58f), height * 0.07f)
            }
        }
        if (showTitle) {
            Box(
                Modifier.align(Alignment.BottomStart).fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))))
            )
            Text(
                item.title.uppercase(),
                Modifier.align(Alignment.BottomStart).padding(horizontal = 9.dp, vertical = 12.dp),
                color = Color.White,
                fontSize = 11.sp,
                lineHeight = 13.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.8.sp,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun BackdropArtwork(item: MediaItem, modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(modifier = modifier.background(Brush.linearGradient(item.palette.map { Color(it) }))) {
        val backdropPath = item.backdropPath
        if (!backdropPath.isNullOrBlank()) {
            AsyncImage(
                model = "${TMDB_IMAGE_BASE_URL}w1280$backdropPath",
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            Canvas(Modifier.fillMaxSize()) {
                val width = size.width
                val height = size.height
                drawCircle(Color.White.copy(alpha = 0.12f), height * 0.9f, Offset(width * 0.76f, height * 0.3f))
                drawCircle(Color.White.copy(alpha = 0.12f), height * 0.65f, Offset(width * 0.76f, height * 0.3f), style = Stroke(2.dp.toPx()))
            }
        }
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    listOf(Color.Black.copy(alpha = 0.24f), Color.Transparent, Color.Black.copy(alpha = 0.88f))
                )
            )
        )
        content()
    }
}
