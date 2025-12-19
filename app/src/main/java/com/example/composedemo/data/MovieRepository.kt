package com.example.composedemo.data

import com.example.composedemo.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
	fun searchMovies(query: String): Flow<List<Movie>>
	fun getMovie(id: String): Flow<Movie?>
	suspend fun isFavorite(id: String): Boolean
	fun favorites(): Flow<List<Movie>>
	suspend fun toggleFavorite(movieId: String)
}