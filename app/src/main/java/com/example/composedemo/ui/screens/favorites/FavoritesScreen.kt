package com.example.composedemo.ui.screens.favorites

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.composedemo.ui.components.MovieCard

@Composable
fun FavoritesScreen(
	viewModel: FavoritesViewModel,
	onMovieClick: (String) -> Unit,
	onTitleChanged: (String) -> Unit
) {
	val state by viewModel.uiState.collectAsState()

	val title by viewModel.title.collectAsState()

	LaunchedEffect(title) {
		onTitleChanged(title)
	}

	if (state.movies.isEmpty()) {
		Box(
			modifier = Modifier.fillMaxSize(),
			contentAlignment = Alignment.Center
		) {
			Text("No favorites yet")
		}
	} else {
		LazyColumn {
			items(
				items = state.movies,
				key = { it.id }
			) { movie ->
				MovieCard(
					movie = movie,
					onClick = { onMovieClick(movie.id) }
				)
			}
		}
	}
}
