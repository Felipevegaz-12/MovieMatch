package com.softserveacademy.moviematch.presentation.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.softserveacademy.moviematch.data.FavoriteMovieRepository
import com.softserveacademy.moviematch.domain.model.Movie
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class SavedMoviesViewModel(
    private val favoriteRepository: FavoriteMovieRepository
) : ViewModel() {

    val favoriteMovies: StateFlow<List<Movie>> = favoriteRepository.getFavoriteMovies()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
