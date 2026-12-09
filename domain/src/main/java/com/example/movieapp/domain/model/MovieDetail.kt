package com.example.movieapp.domain.model

data class MovieDetail(
    val id: String,
    val title: String,
    val year: String,
    val rated: String,
    val released: String,
    val runtime: String,
    val genre: String,
    val director: String,
    val writer: String,
    val actors: String, // Cast short description
    val plot: String,
    val poster: String,
    val imdbRating: String,
    val imdbVotes: String,
    val type: String,
    val isFavorite: Boolean = false
)
