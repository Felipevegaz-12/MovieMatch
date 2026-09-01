package com.softserveacademy.moviematch.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.softserveacademy.moviematch.data.MovieRepository
import com.softserveacademy.moviematch.data.UserPreferencesRepository
import com.softserveacademy.moviematch.domain.model.UserPreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ProfileViewModel(
    private val repository: UserPreferencesRepository,
    private val movieRepository: MovieRepository
) : ViewModel() {

    val uiState: StateFlow<UserPreferences> = repository.preferences
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserPreferences()
        )

    val availableGenres: List<String> = movieRepository.getGenres().filter { it != "All" }
    
    val availableCountries = listOf(
        CountryOption("All", ""),
        CountryOption("Chile", "CL"),
        CountryOption("USA", "US"),
        CountryOption("Italy", "IT")
    )

    fun toggleGenre(genre: String) {
        val currentGenres = uiState.value.favoriteGenres
        val newGenres = if (currentGenres.contains(genre)) {
            currentGenres - genre
        } else {
            currentGenres + genre
        }
        repository.updateGenres(newGenres)
    }

    fun selectCountry(country: String, code: String) {
        repository.updateCountry(country, code)
    }
}

data class CountryOption(val name: String, val code: String)
