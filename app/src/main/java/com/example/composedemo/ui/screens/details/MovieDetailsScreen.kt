package com.example.composedemo.ui.screens.details

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composedemo.data.MoviesDB
import com.example.composedemo.model.Movie
import com.example.composedemo.ui.components.NetworkImage

@Composable
fun MovieDetailsScreen(
	movieId: String,
	viewModel: DetailsViewModel,
	onBack: () -> Unit,
	onTitleChanged: (String) -> Unit
) {
	val title by viewModel.title.collectAsState()

	LaunchedEffect(movieId) {
		viewModel.load(movieId)
	}

	LaunchedEffect(title) {
		onTitleChanged(title)
	}

	BackHandler {
		onBack()
	}

	val state by viewModel.uiState.collectAsState()

	when (state) {
		DetailsUiState.Loading -> {
			MovieDetailsLoading()
		}

		DetailsUiState.NotFound -> {
			MovieDetailsNotFound()
		}

		is DetailsUiState.Success -> {
			val movie = (state as DetailsUiState.Success).movie
			val favorite = (state as DetailsUiState.Success).isFavorite
			MovieDetailsLoaded(movie, favorite, viewModel::toggleFavorite)
		}
	}
}

@Composable
fun MovieDetailsNotFound() {
	Box(
		modifier = Modifier.fillMaxSize(),
		contentAlignment = Alignment.Center
	) {
		Text("Movie not found")
	}
}

@Composable
fun MovieDetailsLoading() {
	Box(
		modifier = Modifier.fillMaxSize(),
		contentAlignment = Alignment.Center
	) {
		CircularProgressIndicator()
	}
}

@Composable
fun MovieDetailsLoaded(movie: Movie, favorite: Boolean, toggleFavorite: (String) -> Unit) {
	Column(
		modifier = Modifier
			.fillMaxSize()
			.padding(16.dp)
	) {
		Box(
			modifier = Modifier
				.fillMaxWidth()
				.height(420.dp)
		) {
			NetworkImage(Modifier.fillMaxSize(), movie.poster)

			// Gradient overlay
			Box(
				modifier = Modifier
					.fillMaxSize()
					.background(
						Brush.verticalGradient(
							colors = listOf(
								Color.Transparent,
								Color.Black.copy(alpha = 0.7f)
							),
							startY = 300f
						)
					)
			)

			Column(
				modifier = Modifier
					.align(Alignment.BottomStart)
					.padding(16.dp)
			) {
				Text(
					text = movie.title,
					style = MaterialTheme.typography.headlineLarge,
					color = Color.White
				)
				Text(
					text = movie.year.toString(),
					style = MaterialTheme.typography.bodyLarge,
					color = Color.White.copy(alpha = 0.8f)
				)
			}
		}






		Text(
			text = "Cast",
			style = MaterialTheme.typography.titleMedium
		)
		Spacer(modifier = Modifier.height(8.dp))

		LazyRow(
			horizontalArrangement = Arrangement.spacedBy(12.dp)
		) {
			items(movie.cast) { actor ->
				CastItem(name = actor)
			}
		}

		Spacer(Modifier.height(16.dp))

		Text(movie.summary)

		Spacer(Modifier.height(24.dp))

		FavoriteToggleButton(favorite) { toggleFavorite(movie.id) }
	}
}

@Composable
fun FavoriteToggleButton(
	isFavorite: Boolean,
	onToggle: (Boolean) -> Unit
) {
	IconButton(
		onClick = { onToggle(!isFavorite) }
	) {
		Icon(
			imageVector = if (isFavorite)
				Icons.Filled.Favorite
			else
				Icons.Outlined.FavoriteBorder,
			contentDescription = if (isFavorite)
				"Remove from favorites"
			else
				"Add to favorites",
			tint = if (isFavorite)
				MaterialTheme.colorScheme.error
			else
				MaterialTheme.colorScheme.onSurface
		)
	}
}

@Composable
fun CastItem(name: String) {
	Column(
		horizontalAlignment = Alignment.CenterHorizontally,
		modifier = Modifier.width(80.dp)
	) {
		Box(
			modifier = Modifier
				.size(64.dp)
				.clip(CircleShape)
				.background(MaterialTheme.colorScheme.surfaceVariant),
			contentAlignment = Alignment.Center
		) {
			Icon(
				imageVector = Icons.Default.Person,
				contentDescription = null,
				tint = MaterialTheme.colorScheme.onSurfaceVariant
			)
		}

		Spacer(modifier = Modifier.height(8.dp))

		Text(
			text = name,
			style = MaterialTheme.typography.bodySmall,
			maxLines = 2,
			overflow = TextOverflow.Ellipsis,
			textAlign = TextAlign.Center
		)
	}
}

@Preview
@Composable
fun MovieDetailsPreview() {
	MovieDetailsLoaded(MoviesDB.movies.first(), true, {})
}
