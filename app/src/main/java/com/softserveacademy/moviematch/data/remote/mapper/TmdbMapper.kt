package com.softserveacademy.moviematch.data.remote.mapper

import com.softserveacademy.moviematch.data.remote.dto.*
import com.softserveacademy.moviematch.domain.model.Movie

object TmdbMapper {
    private const val IMAGE_BASE_URL = "https://image.tmdb.org/t/p/"

    fun toDomain(dto: TmdbMovieDto): Movie {
        return Movie(
            id = dto.id.toString(),
            title = dto.title,
            year = extractYear(dto.releaseDate),
            genres = emptyList(), // Discover results don't have genre names, just IDs
            rating = dto.voteAverage,
            description = dto.overview,
            posterUrl = dto.posterPath?.let { "${IMAGE_BASE_URL}w500$it" } ?: "",
            backdropUrl = dto.backdropPath?.let { "${IMAGE_BASE_URL}w1280$it" } ?: "",
            director = "",
            cast = emptyList(),
            runtime = ""
        )
    }

    fun toDomain(detailsDto: TmdbMovieDetailsDto, creditsDto: TmdbCreditsDto): Movie {
        val director = creditsDto.crew.find { it.job == "Director" }?.name ?: "Unknown"
        val cast = creditsDto.cast.take(10).map { it.name }
        val runtimeHours = detailsDto.runtime?.let { it / 60 } ?: 0
        val runtimeMinutes = detailsDto.runtime?.let { it % 60 } ?: 0
        val runtimeString = if (runtimeHours > 0) "${runtimeHours}h ${runtimeMinutes}m" else "${runtimeMinutes}m"

        return Movie(
            id = detailsDto.id.toString(),
            title = detailsDto.title,
            year = extractYear(detailsDto.releaseDate),
            genres = detailsDto.genres.map { it.name },
            rating = detailsDto.voteAverage,
            description = detailsDto.overview,
            posterUrl = detailsDto.posterPath?.let { "${IMAGE_BASE_URL}w500$it" } ?: "",
            backdropUrl = detailsDto.backdropPath?.let { "${IMAGE_BASE_URL}w1280$it" } ?: "",
            director = director,
            cast = cast,
            runtime = runtimeString
        )
    }

    private fun extractYear(date: String?): Int {
        return try {
            date?.split("-")?.firstOrNull()?.toInt() ?: 0
        } catch (e: Exception) {
            0
        }
    }
}
