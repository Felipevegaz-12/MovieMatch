package com.softserveacademy.moviematch.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TmdbResponseDto<T>(
    val results: List<T>
)

@Serializable
data class TmdbMovieDto(
    val id: Int,
    val title: String,
    @SerialName("poster_path") val posterPath: String?,
    @SerialName("backdrop_path") val backdropPath: String?,
    @SerialName("vote_average") val voteAverage: Double,
    @SerialName("release_date") val releaseDate: String?,
    val overview: String
)

@Serializable
data class TmdbMovieDetailsDto(
    val id: Int,
    val title: String,
    @SerialName("poster_path") val posterPath: String?,
    @SerialName("backdrop_path") val backdropPath: String?,
    @SerialName("vote_average") val voteAverage: Double,
    @SerialName("release_date") val releaseDate: String?,
    val overview: String,
    val runtime: Int?,
    val genres: List<TmdbGenreDto>
)

@Serializable
data class TmdbGenreDto(
    val id: Int,
    val name: String
)

@Serializable
data class TmdbCreditsDto(
    val cast: List<TmdbCastDto>,
    val crew: List<TmdbCrewDto>
)

@Serializable
data class TmdbCastDto(
    val name: String
)

@Serializable
data class TmdbCrewDto(
    val name: String,
    val job: String
)
