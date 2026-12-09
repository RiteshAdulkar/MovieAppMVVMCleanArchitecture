package com.example.movieapp.domain.model

data class Movie(
    val id: String,
    val title: String,
    val year: String,
    val poster: String,
    val type: String,
    val isFavorite: Boolean = false
)
