package com.example.movieapp.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.movieapp.ui.detail.DetailScreen
import com.example.movieapp.ui.favorites.FavoritesScreen
import com.example.movieapp.ui.home.HomeScreen
import com.example.movieapp.ui.search.SearchScreen

@Composable
fun MovieNavGraph(
    navController: NavHostController = rememberNavController()
) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Search,
        BottomNavItem.Favorites
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val showBottomBar = items.any { item ->
        currentDestination?.hierarchy?.any { it.hasRoute(item.destination::class) } == true
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    items.forEach { item ->
                        val isSelected = currentDestination?.hierarchy?.any { it.hasRoute(item.destination::class) } == true
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.title) },
                            label = { Text(item.title) },
                            selected = isSelected,
                            onClick = {
                                if (!isSelected) {
                                    navController.navigate(item.destination) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable<Screen.Home> {
                HomeScreen(
                    viewModel = hiltViewModel(),
                    onMovieClick = { movieId ->
                        navController.navigate(Screen.Detail(movieId))
                    }
                )
            }
            composable<Screen.Search> {
                SearchScreen(
                    viewModel = hiltViewModel(),
                    onMovieClick = { movieId ->
                        navController.navigate(Screen.Detail(movieId))
                    }
                )
            }
            composable<Screen.Favorites> {
                FavoritesScreen(
                    viewModel = hiltViewModel(),
                    onMovieClick = { movieId ->
                        navController.navigate(Screen.Detail(movieId))
                    }
                )
            }
            composable<Screen.Detail> {
                DetailScreen(
                    viewModel = hiltViewModel(),
                    onBackClick = { navController.popBackStack() }
                )
            }
        }
    }
}
