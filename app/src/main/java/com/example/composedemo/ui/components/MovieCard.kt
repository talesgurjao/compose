package com.example.composedemo.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composedemo.R
import com.example.composedemo.data.MoviesDB
import com.example.composedemo.model.Movie

@Composable
fun MovieCard(
	movie: Movie,
	modifier: Modifier = Modifier,
	onClick: () -> Unit
) {
	Card(
		modifier = modifier
			.fillMaxWidth()
			.padding(horizontal = 16.dp, vertical = 8.dp)
			.clickable(onClick = onClick),
	) {
		Row(
			modifier = Modifier
				.padding(16.dp)
		) {
			NetworkImage(
				modifier = Modifier
					.size(64.dp, 96.dp)
					.background(
						color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
						shape = RoundedCornerShape(4.dp)
					),
				url = movie.poster,
				placeholder = R.drawable.placeholder,
				error = R.drawable.error
			)

			Spacer(modifier = Modifier.width(16.dp))

			Column(
				modifier = Modifier.weight(1f)
			) {
				Text(
					text = movie.title,
					style = MaterialTheme.typography.bodySmall,
					maxLines = 2,
					overflow = TextOverflow.Ellipsis
				)

				Spacer(Modifier.height(4.dp))

				Text(
					text = "Year: ${movie.year}",
					style = MaterialTheme.typography.bodyMedium
				)
				Spacer(Modifier.height(4.dp))

				Text(
					text = "Cast: ${movie.cast.joinToString(", ")}",
					maxLines = 2,
					overflow = TextOverflow.Ellipsis,
					style = MaterialTheme.typography.bodyMedium
				)
				Spacer(Modifier.height(4.dp))

				Text(
					text = movie.summary,
					maxLines = 2,
					overflow = TextOverflow.Ellipsis,
					style = MaterialTheme.typography.bodyMedium
				)
			}
		}
	}
}

@Preview
@Composable
fun MovieCardPreview() {
	MovieCard(MoviesDB.movies.first(), Modifier, {})
}
