package com.example.movieapp.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.movieapp.presentation.detail.DetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    viewModel: DetailViewModel,
    onBackClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.movieDetail?.title ?: "Movie Details") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    state.movieDetail?.let { detail ->
                        IconButton(onClick = { viewModel.toggleFavorite() }) {
                            Icon(
                                imageVector = if (detail.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = if (detail.isFavorite) MaterialTheme.colorScheme.primary else LocalContentColor.current
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                state.error != null -> {
                    Text(
                        text = state.error ?: "",
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(16.dp)
                    )
                }
                state.movieDetail != null -> {
                    val detail = state.movieDetail!!
                    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                        val isWideScreen = this.maxWidth > 600.dp

                        if (isWideScreen) {
                            // Adaptive Tablet / Landscape Layout: Poster on Left, Details on Right
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                                    .padding(24.dp),
                                horizontalArrangement = Arrangement.spacedBy(24.dp)
                            ) {
                                AsyncImage(
                                    model = detail.poster,
                                    contentDescription = detail.title,
                                    modifier = Modifier
                                        .width(300.dp)
                                        .height(450.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop
                                )

                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    DetailContent(detail = detail)
                                }
                            }
                        } else {
                            // Phone Portrait Layout: Single Column
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .verticalScroll(rememberScrollState())
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                AsyncImage(
                                    model = detail.poster,
                                    contentDescription = detail.title,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(380.dp)
                                        .clip(RoundedCornerShape(12.dp)),
                                    contentScale = ContentScale.Crop
                                )

                                DetailContent(detail = detail)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailContent(detail: com.example.movieapp.domain.model.MovieDetail) {
    Text(
        text = detail.title,
        style = MaterialTheme.typography.headlineMedium
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Rating: ⭐ ${detail.imdbRating}")
        Text(text = "Year: ${detail.year}")
        Text(text = "Runtime: ${detail.runtime}")
    }

    Text(
        text = "Genre: ${detail.genre}",
        style = MaterialTheme.typography.bodyMedium
    )

    Text(
        text = "Cast & Crew",
        style = MaterialTheme.typography.titleMedium
    )
    Text(
        text = "Actors: ${detail.actors}",
        style = MaterialTheme.typography.bodyMedium
    )
    Text(
        text = "Director: ${detail.director}",
        style = MaterialTheme.typography.bodyMedium
    )

    Text(
        text = "Plot",
        style = MaterialTheme.typography.titleMedium
    )
    Text(
        text = detail.plot,
        style = MaterialTheme.typography.bodyMedium
    )
}
