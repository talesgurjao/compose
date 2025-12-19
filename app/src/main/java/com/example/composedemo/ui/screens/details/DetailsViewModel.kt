package com.example.composedemo.ui.screens.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composedemo.data.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailsViewModel(
	private val repository: MovieRepository
) : ViewModel() {

	val title = MutableStateFlow("Details")

	private val _uiState =
		MutableStateFlow<DetailsUiState>(DetailsUiState.Loading)
	val uiState: StateFlow<DetailsUiState> = _uiState

	fun load(movieId: String) {
		viewModelScope.launch {
			repository.getMovie(movieId)
				.collect { movie ->
					_uiState.value =
						movie?.let { DetailsUiState.Success(movie = it, isFavorite = repository.isFavorite(movieId)) }
							?: DetailsUiState.NotFound
				}
		}
	}

	fun toggleFavorite(movieId: String) {
		viewModelScope.launch {
			repository.toggleFavorite(movieId)

			(_uiState.value as? DetailsUiState.Success)?.let {
				_uiState.value = it.copy(isFavorite = repository.isFavorite(movieId))
			}
		}
	}
}