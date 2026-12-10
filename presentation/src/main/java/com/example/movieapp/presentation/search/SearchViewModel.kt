package com.example.movieapp.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.domain.model.Movie
import com.example.movieapp.domain.usecase.SearchMoviesUseCase
import com.example.movieapp.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchMoviesUseCase: SearchMoviesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")

    private val _state = MutableStateFlow(SearchState())
    val state: StateFlow<SearchState> = _state.asStateFlow()

    init {
        observeSearchQuery()
    }

    private fun observeSearchQuery() {
        _searchQuery
            .debounce(400L.milliseconds)
            .distinctUntilChanged()
            .flatMapLatest { query ->
                flow {
                    if (query.length < 2) {
                        emit(SearchState(query = query))
                    } else {
                        emit(_state.value.copy(query = query, isLoading = true, error = null))
                        val result = searchMoviesUseCase(query)
                        result.fold(
                            onSuccess = { movies ->
                                emit(_state.value.copy(query = query, isLoading = false, movies = movies, error = null))
                            },
                            onFailure = { exception ->
                                emit(_state.value.copy(query = query, isLoading = false, error = exception.localizedMessage ?: "No results found", movies = emptyList()))
                            }
                        )
                    }
                }
            }
            .onEach { newState ->
                _state.value = newState
            }
            .launchIn(viewModelScope)
    }

    fun onQueryChanged(newQuery: String) {
        _state.update { it.copy(query = newQuery) }
        _searchQuery.value = newQuery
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
