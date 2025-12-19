package com.example.composedemo.ui.screens.search

import com.example.composedemo.model.Movie

data class SearchUiState(
	val isLoading: Boolean = false,
	val movies: List<Movie> = emptyList(),
	val error: String? = null
)