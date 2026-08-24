package com.softserveacademy.moviematch.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.softserveacademy.moviematch.data.MovieRepository
import com.softserveacademy.moviematch.data.UserPreferencesRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: MovieRepository,
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
        observePreferences()
    }

    private fun observePreferences() {
        viewModelScope.launch {
            userPreferencesRepository.preferences.collect { prefs ->
                filterMovies(prefs.favoriteGenres)
            }
        }
    }

    private fun filterMovies(favoriteGenres: List<String>) {
        viewModelScope.launch {
            val allMovies = repository.getMovies()
            val filteredMovies = if (favoriteGenres.isEmpty()) {
                allMovies
            } else {
                allMovies.filter { movie ->
                    movie.genres.any { it in favoriteGenres }
                }
            }
            _uiState.update { it.copy(movies = filteredMovies, currentMovieIndex = 0) }
        }
    }

    private fun loadData() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val movies = repository.getMovies()
            val genres = repository.getGenres()
            _uiState.update { 
                it.copy(
                    movies = movies,
                    genres = genres,
                    isLoading = false
                ) 
            }
        }
    }

    fun onGenreSelected(genre: String) {
        _uiState.update { it.copy(selectedGenre = genre, currentMovieIndex = 0) }
        viewModelScope.launch {
            // In a real app, we would filter from repository
            val allMovies = repository.getMovies()
            val filteredMovies = if (genre == "All") {
                allMovies
            } else {
                allMovies.filter { it.genres.contains(genre) }
            }
            _uiState.update { it.copy(movies = filteredMovies) }
        }
    }

    fun onLike() {
        val currentMovie = _uiState.value.currentMovie ?: return
        _uiState.update { 
            it.copy(
                likedMovies = it.likedMovies + currentMovie.id,
                currentMovieIndex = it.currentMovieIndex + 1
            )
        }
    }

    fun onReject() {
        val currentMovie = _uiState.value.currentMovie ?: return
        _uiState.update { 
            it.copy(
                rejectedMovies = it.rejectedMovies + currentMovie.id,
                currentMovieIndex = it.currentMovieIndex + 1
            )
        }
    }
    
    fun resetMovies() {
        _uiState.update { it.copy(currentMovieIndex = 0) }
    }
}

class HomeViewModelFactory(
    private val repository: MovieRepository,
    private val userPreferencesRepository: UserPreferencesRepository
) : androidx.lifecycle.ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HomeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HomeViewModel(repository, userPreferencesRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
