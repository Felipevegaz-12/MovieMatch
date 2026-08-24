package com.softserveacademy.moviematch.data

import com.softserveacademy.moviematch.data.remote.mapper.TmdbMapper
import com.softserveacademy.moviematch.data.remote.network.KtorTmdbApiService
import com.softserveacademy.moviematch.domain.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MovieRepository(private val apiService: KtorTmdbApiService) {

    suspend fun getMovies(): List<Movie> = withContext(Dispatchers.IO) {
        try {
            val response = apiService.discoverMovies()
            response.results.map { TmdbMapper.toDomain(it) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getMovieById(id: String): Movie? = withContext(Dispatchers.IO) {
        try {
            val movieId = id.toInt()
            val details = apiService.getMovieDetails(movieId)
            val credits = apiService.getMovieCredits(movieId)
            TmdbMapper.toDomain(details, credits)
        } catch (e: Exception) {
            null
        }
    }

    fun getGenres(): List<String> = listOf("All", "Action", "Comedy", "Drama", "Horror", "Sci-Fi", "Romance", "Adventure", "Crime")
}
