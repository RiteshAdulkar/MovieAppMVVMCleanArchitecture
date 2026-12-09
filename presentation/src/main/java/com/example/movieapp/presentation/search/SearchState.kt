package com.example.movieapp.presentation.search

import com.example.movieapp.domain.model.Movie

data class SearchState(
    val query: String = "",
    val isLoading: Boolean = false,
    val movies: List<Movie> = emptyList(),
    val error: String? = null
)
