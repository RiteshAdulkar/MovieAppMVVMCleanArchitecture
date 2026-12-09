package com.example.movieapp.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_movies")
data class FavoriteMovieEntity(
    @PrimaryKey val id: String,
    val title: String,
    val year: String,
    val poster: String,
    val type: String
)
