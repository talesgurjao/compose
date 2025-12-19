package com.example.composedemo.data

import com.example.composedemo.model.Movie
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class FakeMovieRepository : MovieRepository {

	private val favoriteIds = MutableStateFlow<Set<String>>(emptySet())

	override fun searchMovies(query: String): Flow<List<Movie>> =
		flow {
			delay(500) // simulate network delay
			emit(
				MoviesDB.movies.filter {
					it.title.contains(query, ignoreCase = true)
				}
			)
		}

	override fun getMovie(id: String): Flow<Movie?> = flowOf(MoviesDB.movies.find { it.id == id })

	override suspend fun isFavorite(id: String): Boolean = favoriteIds.value.contains(id)

	override fun favorites(): Flow<List<Movie>> =
		favoriteIds.map { ids ->
			MoviesDB.movies.filter { it.id in ids }
		}

	override suspend fun toggleFavorite(movieId: String) {
		favoriteIds.update { current ->
			if (movieId in current) current - movieId
			else current + movieId
		}
	}
}