package com.example.movieapp.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomNavItem(Screen.Home.route, "Home", Icons.Default.Home)
    object Search : BottomNavItem(Screen.Search.route, "Search", Icons.Default.Search)
    object Favorites : BottomNavItem(Screen.Favorites.route, "Favorites", Icons.Default.Favorite)
}
