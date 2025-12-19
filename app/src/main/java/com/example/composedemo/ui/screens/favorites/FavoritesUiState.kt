package com.example.composedemo.ui.screens.favorites

import com.example.composedemo.model.Movie

data class FavoritesUiState(
	val movies: List<Movie> = emptyList()
)