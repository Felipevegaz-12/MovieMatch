package com.softserveacademy.moviematch.presentation.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.softserveacademy.moviematch.MovieMatchApp
import com.softserveacademy.moviematch.presentation.home.components.AISearchBar
import com.softserveacademy.moviematch.presentation.home.components.SwipeableMovieCard
import com.softserveacademy.moviematch.presentation.home.components.AISearchBar
import com.softserveacademy.moviematch.presentation.home.components.SwipeableMovieCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onMovieClick: (String) -> Unit,
    onChatClick: () -> Unit,
) {
    val context = LocalContext.current.applicationContext as MovieMatchApp
    val viewModel: HomeViewModel = viewModel(
        factory = HomeViewModelFactory(context.movieRepository, context.userPreferencesRepository)
    )
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "MovieMatch",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            AISearchBar(onClick = onChatClick)

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                } else if (uiState.isEndOfList) {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("No more movies to show!", style = MaterialTheme.typography.bodyLarge)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { viewModel.resetMovies() }) {
                            Icon(Icons.Default.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Start Over")
                        }
                    }
                } else {
                    uiState.currentMovie?.let { movie ->
                        // Key is used to re-render when movie changes
                        key(movie.id) {
                            SwipeableMovieCard(
                                movie = movie,
                                onSwipeLeft = { viewModel.onReject() },
                                onSwipeRight = { viewModel.onLike() },
                                onClick = { onMovieClick(movie.id) }
                            )
                        }
                    }
                }
            }

            // Action Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { viewModel.onReject() },
                    modifier = Modifier.size(64.dp),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Icon(Icons.Default.Close, contentDescription = "Reject", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(32.dp))
                }

                IconButton(
                    onClick = { uiState.currentMovie?.let { onMovieClick(it.id) } },
                    modifier = Modifier.size(56.dp),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Icon(Icons.Default.Info, contentDescription = "Info", tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(28.dp))
                }

                IconButton(
                    onClick = { viewModel.onLike() },
                    modifier = Modifier.size(64.dp),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFFE91E63).copy(alpha = 0.2f))
                ) {
                    Icon(Icons.Default.Favorite, contentDescription = "Like", tint = Color(0xFFE91E63), modifier = Modifier.size(32.dp))
                }
            }
        }
    }
}
