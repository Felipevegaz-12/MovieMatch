package com.softserveacademy.moviematch.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.softserveacademy.moviematch.data.FavoriteMovieRepository
import com.softserveacademy.moviematch.data.MovieRepository
import com.softserveacademy.moviematch.domain.model.CountryStreaming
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

    private val _streamingAvailability = MutableStateFlow<List<CountryStreaming>>(emptyList())
    val streamingAvailability: StateFlow<List<CountryStreaming>> = _streamingAvailability.asStateFlow()

    private val _isStreamingLoading = MutableStateFlow(false)
    val isStreamingLoading: StateFlow<Boolean> = _isStreamingLoading.asStateFlow()

    private val _streamingError = MutableStateFlow<String?>(null)
    val streamingError: StateFlow<String?> = _streamingError.asStateFlow()

    fun loadMovie(movieId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            val movieResult = repository.getMovieById(movieId)
            _movie.value = movieResult
            _isLoading.value = false

            if (movieResult != null) {
                loadStreamingAvailability(movieResult.id)
            }
        }
    }

    private fun loadStreamingAvailability(tmdbId: String) {
        viewModelScope.launch {
            _isStreamingLoading.value = true
            _streamingError.value = null
            try {
                val availability = repository.getStreamingAvailability(tmdbId)
                _streamingAvailability.value = availability
            } catch (e: Exception) {
                _streamingError.value = "Unable to load streaming availability right now."
            } finally {
                _isStreamingLoading.value = false
            }
        }
    }

    fun isFavorite(movieId: String) = favoriteRepository.isFavorite(movieId)

    fun toggleFavorite(movie: Movie, currentlyFavorite: Boolean) {
        viewModelScope.launch {
            favoriteRepository.toggleFavorite(movie, currentlyFavorite)
        }
    }
}
