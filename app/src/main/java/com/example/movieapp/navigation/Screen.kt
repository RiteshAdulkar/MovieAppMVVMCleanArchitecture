package com.example.movieapp.navigation

import kotlinx.serialization.Serializable

sealed interface Screen {
    @Serializable
    data object Home : Screen

    @Serializable
    data object Search : Screen

    @Serializable
    data object Favorites : Screen

    @Serializable
    data class Detail(val movieId: String) : Screen
}
