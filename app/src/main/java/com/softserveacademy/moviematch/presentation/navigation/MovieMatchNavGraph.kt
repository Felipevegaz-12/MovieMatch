package com.softserveacademy.moviematch.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.softserveacademy.moviematch.presentation.details.MovieDetailsScreen
import com.softserveacademy.moviematch.presentation.home.HomeScreen
import com.softserveacademy.moviematch.presentation.profile.ProfileScreen
import com.softserveacademy.moviematch.presentation.saved.SavedMoviesScreen

@Composable
fun MovieMatchNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Discover.route,
        modifier = modifier
    ) {
        composable(Screen.Discover.route) {
            HomeScreen(
                onMovieClick = { movieId ->
                    navController.navigate(Screen.Details.createRoute(movieId))
                },
                onChatClick = {
                    navController.navigate(Screen.Chat.route)
                }
            )
        }
        composable(Screen.Saved.route) {
            SavedMoviesScreen(onMovieClick = { movieId ->
                navController.navigate(Screen.Details.createRoute(movieId))
            })
        }
        composable(Screen.Profile.route) {
            ProfileScreen()
        }
        composable(Screen.Chat.route) {
            // Placeholder for ChatScreen
            Surface(modifier = Modifier.fillMaxSize()) {
                Box(contentAlignment = androidx.compose.ui.Alignment.Center) {
                    Text("AI Chat coming soon!")
                }
            }
        }
        composable(Screen.Details.route) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getString("movieId") ?: return@composable
            MovieDetailsScreen(
                movieId = movieId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            if (Screen.bottomNavItems.any { it.route == currentDestination?.route }) {
                NavigationBar {
                    Screen.bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { screen.icon?.let { Icon(it, contentDescription = null) } },
                            label = { Text(screen.title) },
                            selected = currentDestination?.route == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        MovieMatchNavGraph(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
