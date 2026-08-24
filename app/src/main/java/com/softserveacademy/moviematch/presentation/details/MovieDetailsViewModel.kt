package com.softserveacademy.moviematch.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.softserveacademy.moviematch.data.FavoriteMovieRepository
import com.softserveacademy.moviematch.data.MovieRepository
import com.softserveacademy.moviematch.domain.model.Movie
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieDetailsViewModel(
    private val repository: MovieRepository,
    private val favoriteRepository: FavoriteMovieRepository
) : ViewModel() {

    private val _movie = MutableStateFlow<Movie?>(null)
    val movie: StateFlow<Movie?> = _movie.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    fun loadMovie(movieId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _movie.value = repository.getMovieById(movieId)
            _isLoading.value = false
        }
    }

    fun isFavorite(movieId: String) = favoriteRepository.isFavorite(movieId)

    fun toggleFavorite(movie: Movie, currentlyFavorite: Boolean) {
        viewModelScope.launch {
            favoriteRepository.toggleFavorite(movie, currentlyFavorite)
        }
    }
}
