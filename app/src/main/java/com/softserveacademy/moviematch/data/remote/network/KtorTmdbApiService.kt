package com.softserveacademy.moviematch.data.remote.network

import com.softserveacademy.moviematch.BuildConfig
import com.softserveacademy.moviematch.data.remote.dto.*
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

class KtorTmdbApiService(private val client: HttpClient) {

    private val baseUrl = "https://api.themoviedb.org/3"
    private val accessToken = BuildConfig.TMDB_ACCESS_TOKEN

    suspend fun getPopularMovies(page: Int = 1): TmdbResponseDto<TmdbMovieDto> {
        return client.get("$baseUrl/movie/popular") {
            parameter("page", page)
            header(HttpHeaders.Authorization, "Bearer $accessToken")
        }.body()
    }

    suspend fun getMovieDetails(movieId: Int): TmdbMovieDetailsDto {
        return client.get("$baseUrl/movie/$movieId") {
            header(HttpHeaders.Authorization, "Bearer $accessToken")
        }.body()
    }

    suspend fun getMovieCredits(movieId: Int): TmdbCreditsDto {
        return client.get("$baseUrl/movie/$movieId/credits") {
            header(HttpHeaders.Authorization, "Bearer $accessToken")
        }.body()
    }
    
    suspend fun discoverMovies(page: Int = 1): TmdbResponseDto<TmdbMovieDto> {
        return client.get("$baseUrl/discover/movie") {
            parameter("page", page)
            parameter("sort_by", "popularity.desc")
            header(HttpHeaders.Authorization, "Bearer $accessToken")
        }.body()
    }
}
