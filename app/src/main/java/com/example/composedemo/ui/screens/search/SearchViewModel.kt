package com.example.composedemo.ui.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.composedemo.data.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn

class SearchViewModel(
	private val repository: MovieRepository
) : ViewModel() {

	val query = MutableStateFlow("")

	val title = MutableStateFlow("Search")

	val uiState: StateFlow<SearchUiState> =
		query
			.debounce(300)
			.flatMapLatest { q ->
				if (q.isBlank()) {
					flowOf(SearchUiState())
				} else {
					repository.searchMovies(q)
						.map { movies ->
							SearchUiState(
								movies = movies
							)
						}
						.onStart {
							emit(
								SearchUiState(
									isLoading = true
								)
							)
						}
				}
			}
			.stateIn(
				viewModelScope,
				SharingStarted.WhileSubscribed(5_000),
				SearchUiState()
			)

	fun onQueryChange(newQuery: String) {
		query.value = newQuery
	}
}