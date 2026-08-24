package com.softserveacademy.moviematch.data

import com.softserveacademy.moviematch.domain.model.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Simple in-memory repository for user preferences.
 * In a real app, this would use DataStore or a Database.
 */
class UserPreferencesRepository {
    private val _preferences = MutableStateFlow(UserPreferences())
    val preferences: StateFlow<UserPreferences> = _preferences.asStateFlow()

    fun updateGenres(genres: List<String>) {
        _preferences.update { it.copy(favoriteGenres = genres) }
    }

    fun updateCountry(country: String, code: String) {
        _preferences.update { it.copy(preferredCountry = country, preferredCountryCode = code) }
    }
}
