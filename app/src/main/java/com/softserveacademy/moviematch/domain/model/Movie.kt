package com.softserveacademy.moviematch.domain.model

data class Movie(
    val id: String,
    val title: String,
    val year: Int,
    val genres: List<String>,
    val rating: Double,
    val description: String,
    val posterUrl: String,
    val backdropUrl: String,
    val director: String,
    val cast: List<String>,
    val runtime: String,
    val streamingAvailability: List<CountryStreaming> = emptyList()
)

data class CountryStreaming(
    val country: String,
    val countryCode: String,
    val platforms: List<String>
)
