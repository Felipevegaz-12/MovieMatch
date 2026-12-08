package com.softserveacademy.moviematch.presentation.home.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.softserveacademy.moviematch.domain.model.Movie
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun SwipeableMovieCard(
    movie: Movie,
    onSwipeLeft: () -> Unit,
    onSwipeRight: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val offsetX = remember { Animatable(0f) }
    val rotation = offsetX.value / 20f
    val scope = rememberCoroutineScope()

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragEnd = {
                        if (offsetX.value > 300f) {
                            scope.launch {
                                offsetX.animateTo(1000f, tween(300))
                                onSwipeRight()
                                offsetX.snapTo(0f)
                            }
                        } else if (offsetX.value < -300f) {
                            scope.launch {
                                offsetX.animateTo(-1000f, tween(300))
                                onSwipeLeft()
                                offsetX.snapTo(0f)
                            }
                        } else {
                            scope.launch {
                                offsetX.animateTo(0f, tween(300))
                            }
                        }
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        scope.launch {
                            offsetX.snapTo(offsetX.value + dragAmount.x)
                        }
                    }
                )
            }
            .graphicsLayer {
                translationX = offsetX.value
                rotationZ = rotation
            }
    ) {
        Card(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(24.dp)),
            elevation = CardDefaults.cardElevation(8.dp),
            onClick = onClick
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                AsyncImage(
                    model = movie.posterUrl,
                    contentDescription = movie.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Gradient overlay for text readability
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(bottom = 0.dp)
                        .graphicsLayer {
                            alpha = 0.6f
                        }
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(24.dp)
                ) {
                    Text(
                        text = "${movie.title} (${movie.year})",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = movie.genres.joinToString(", "),
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "⭐ ${movie.rating}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Yellow,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Swipe indicators
                if (offsetX.value > 100f) {
                    SwipeIndicator(
                        text = "LIKE",
                        color = Color.Green,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(40.dp)
                            .rotate(-15f)
                    )
                } else if (offsetX.value < -100f) {
                    SwipeIndicator(
                        text = "REJECT",
                        color = Color.Red,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(40.dp)
                            .rotate(15f)
                    )
                }
            }
        }
    }
}

@Composable
fun SwipeIndicator(text: String, color: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        color = Color.Transparent,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(4.dp, color)
    ) {
        Text(
            text = text,
            color = color,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
    }
}
