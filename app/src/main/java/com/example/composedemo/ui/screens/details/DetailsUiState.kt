package com.example.composedemo.ui.screens.details

import com.example.composedemo.model.Movie

sealed interface DetailsUiState {
	object Loading : DetailsUiState
	data class Success(val movie: Movie, val isFavorite: Boolean) : DetailsUiState
	object NotFound : DetailsUiState
}