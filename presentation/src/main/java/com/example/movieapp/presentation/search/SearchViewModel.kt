package com.example.movieapp.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.domain.model.Movie
import com.example.movieapp.domain.usecase.SearchMoviesUseCase
import com.example.movieapp.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchMoviesUseCase: SearchMoviesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SearchState())
    val state: StateFlow<SearchState> = _state.asStateFlow()

    private var searchJob: Job? = null

    fun onQueryChanged(newQuery: String) {
        _state.update { it.copy(query = newQuery) }
        searchJob?.cancel()
        if (newQuery.length < 2) {
            _state.update { it.copy(movies = emptyList(), error = null, isLoading = false) }
            return
        }
        searchJob = viewModelScope.launch {
            delay(400) // debounce
            _state.update { it.copy(isLoading = true, error = null) }
            val result = searchMoviesUseCase(newQuery)
            result.fold(
                onSuccess = { movies ->
                    _state.update { it.copy(isLoading = false, movies = movies) }
                },
                onFailure = { exception ->
                    _state.update { it.copy(isLoading = false, error = exception.localizedMessage ?: "No results found", movies = emptyList()) }
                }
            )
        }
    }

    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            toggleFavoriteUseCase(movie)
            _state.update { currentState ->
                val updatedMovies = currentState.movies.map {
                    if (it.id == movie.id) it.copy(isFavorite = !it.isFavorite) else it
                }
                currentState.copy(movies = updatedMovies)
            }
        }
    }
}
