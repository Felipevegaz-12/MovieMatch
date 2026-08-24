package com.softserveacademy.moviematch.domain.model

data class UserPreferences(
    val favoriteGenres: List<String> = emptyList(),
    val preferredCountry: String = "All",
    val preferredCountryCode: String = ""
)
