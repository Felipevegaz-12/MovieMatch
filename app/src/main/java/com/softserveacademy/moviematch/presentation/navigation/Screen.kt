package com.softserveacademy.moviematch.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String = "", val icon: ImageVector? = null) {
    object Discover : Screen("discover", "Discover", Icons.Default.Home)
    object Saved : Screen("saved", "Saved", Icons.Default.Favorite)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
    object Chat : Screen("chat", "AI Assistant")
    object Details : Screen("details/{movieId}") {
        fun createRoute(movieId: String) = "details/$movieId"
    }

    companion object {
        val bottomNavItems = listOf(Discover, Saved, Profile)
    }
}
