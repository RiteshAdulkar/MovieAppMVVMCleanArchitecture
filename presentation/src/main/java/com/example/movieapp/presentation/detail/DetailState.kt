package com.example.movieapp.presentation.detail

import com.example.movieapp.domain.model.MovieDetail

data class DetailState(
    val isLoading: Boolean = false,
    val movieDetail: MovieDetail? = null,
    val error: String? = null
)
