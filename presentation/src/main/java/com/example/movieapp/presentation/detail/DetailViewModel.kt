package com.example.movieapp.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.domain.model.Movie
import com.example.movieapp.domain.usecase.GetMovieDetailsUseCase
import com.example.movieapp.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val getMovieDetailsUseCase: GetMovieDetailsUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(DetailState())
    val state: StateFlow<DetailState> = _state.asStateFlow()

    init {
        val movieId = savedStateHandle.get<String>("movieId") ?: ""
        if (movieId.isNotBlank()) {
            loadMovieDetails(movieId)
        }
    }

    fun loadMovieDetails(id: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            val result = getMovieDetailsUseCase(id)
            result.fold(
                onSuccess = { detail ->
                    _state.update { it.copy(isLoading = false, movieDetail = detail) }
                },
                onFailure = { exception ->
                    _state.update { it.copy(isLoading = false, error = exception.localizedMessage ?: "Failed to load details") }
                }
            )
        }
    }

    fun toggleFavorite() {
        val detail = _state.value.movieDetail ?: return
        viewModelScope.launch {
            val movie = Movie(
                id = detail.id,
                title = detail.title,
                year = detail.year,
                poster = detail.poster,
                type = detail.type,
                isFavorite = detail.isFavorite
            )
            toggleFavoriteUseCase(movie)
            _state.update { currentState ->
                currentState.copy(
                    movieDetail = currentState.movieDetail?.copy(isFavorite = !currentState.movieDetail.isFavorite)
                )
            }
        }
    }
}
