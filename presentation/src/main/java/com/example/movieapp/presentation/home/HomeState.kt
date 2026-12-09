package com.example.movieapp.presentation.home

import com.example.movieapp.domain.model.Movie

data class HomeState(
    val isLoading: Boolean = false,
    val movies: List<Movie> = emptyList(),
    val error: String? = null,
    val selectedCategory: String = "marvel"
)
