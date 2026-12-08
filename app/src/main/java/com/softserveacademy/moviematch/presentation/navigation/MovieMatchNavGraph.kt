package com.softserveacademy.moviematch.presentation.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.softserveacademy.moviematch.MovieMatchApp
import com.softserveacademy.moviematch.presentation.details.MovieDetailsScreen
import com.softserveacademy.moviematch.presentation.home.HomeScreen
import com.softserveacademy.moviematch.presentation.profile.ProfileScreen
import com.softserveacademy.moviematch.presentation.recommendation.AiRecommendationScreen
import com.softserveacademy.moviematch.presentation.recommendation.AiRecommendationViewModel
import com.softserveacademy.moviematch.presentation.recommendation.AiRecommendationViewModelFactory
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
                onChatClick = { prompt ->
                    navController.navigate(Screen.Chat.createRoute(prompt))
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
        composable(
            route = Screen.Chat.route,
            arguments = listOf(
                navArgument("prompt") {
                    type = NavType.StringType
                    defaultValue = ""
                    nullable = true
                }
            )
        ) { backStackEntry ->
            val prompt = backStackEntry.arguments?.getString("prompt") ?: ""
            val context = LocalContext.current.applicationContext as MovieMatchApp
            val viewModel: AiRecommendationViewModel = viewModel(
                factory = AiRecommendationViewModelFactory(context.getMovieRecommendationUseCase)
            )
            AiRecommendationScreen(
                prompt = prompt,
                viewModel = viewModel
            )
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
            if (Screen.bottomNavItems.any { it.route == currentDestination?.route || currentDestination?.route?.startsWith("chat") == true }) {
                NavigationBar {
                    Screen.bottomNavItems.forEach { screen ->
                        NavigationBarItem(
                            icon = { screen.icon?.let { Icon(it, contentDescription = null) } },
                            label = { Text(screen.title) },
                            selected = currentDestination?.hierarchy?.any { it.route == screen.route || (screen == Screen.Discover && it.route?.startsWith("chat") == true) } == true,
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
