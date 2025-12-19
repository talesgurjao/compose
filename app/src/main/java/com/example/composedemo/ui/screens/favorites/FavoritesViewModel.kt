package com.example.composedemo.ui.screens.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composedemo.data.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class FavoritesViewModel(
	repository: MovieRepository
) : ViewModel() {

	val title = MutableStateFlow("Favorites")

	val uiState: StateFlow<FavoritesUiState> =
		repository.favorites()
			.map { movies ->
				FavoritesUiState(movies)
			}
			.stateIn(
				viewModelScope,
				SharingStarted.WhileSubscribed(5_000),
				FavoritesUiState()
			)
}