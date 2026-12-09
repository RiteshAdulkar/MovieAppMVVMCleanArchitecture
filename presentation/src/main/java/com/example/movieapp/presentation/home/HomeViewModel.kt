package com.example.movieapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.domain.model.Movie
import com.example.movieapp.domain.usecase.GetPopularMoviesUseCase
import com.example.movieapp.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getPopularMoviesUseCase: GetPopularMoviesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    init {
        loadMovies("marvel")
    }

    fun loadMovies(query: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null, selectedCategory = query) }
            val result = getPopularMoviesUseCase(query)
            result.fold(
                onSuccess = { movies ->
                    _state.update { it.copy(isLoading = false, movies = movies) }
                },
                onFailure = { exception ->
                    _state.update { it.copy(isLoading = false, error = exception.localizedMessage ?: "Unknown error") }
                }
            )
        }
    }

    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            toggleFavoriteUseCase(movie)
            // Update local state
            _state.update { currentState ->
                val updatedMovies = currentState.movies.map {
                    if (it.id == movie.id) it.copy(isFavorite = !it.isFavorite) else it
                }
                currentState.copy(movies = updatedMovies)
            }
        }
    }
}
