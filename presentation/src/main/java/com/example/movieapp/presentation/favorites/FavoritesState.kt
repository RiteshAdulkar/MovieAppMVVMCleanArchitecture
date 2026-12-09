package com.example.movieapp.presentation.favorites

import com.example.movieapp.domain.model.Movie

data class FavoritesState(
    val favorites: List<Movie> = emptyList()
)
