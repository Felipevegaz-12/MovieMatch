package com.softserveacademy.moviematch.data

import com.softserveacademy.moviematch.data.remote.mapper.TmdbMapper
import com.softserveacademy.moviematch.data.remote.mapper.WatchmodeMapper
import com.softserveacademy.moviematch.data.remote.network.KtorTmdbApiService
import com.softserveacademy.moviematch.data.remote.network.KtorWatchmodeApiService
import com.softserveacademy.moviematch.domain.model.CountryStreaming
import com.softserveacademy.moviematch.domain.model.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class MovieRepository(
    private val tmdbApiService: KtorTmdbApiService,
    private val watchmodeApiService: KtorWatchmodeApiService
) {

    suspend fun getMovies(): List<Movie> = withContext(Dispatchers.IO) {
        try {
            val response = tmdbApiService.discoverMovies()
            response.results.map { TmdbMapper.toDomain(it) }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun getMovieById(id: String): Movie? = withContext(Dispatchers.IO) {
        try {
            val movieId = id.toInt()
            val details = tmdbApiService.getMovieDetails(movieId)
            val credits = tmdbApiService.getMovieCredits(movieId)
            TmdbMapper.toDomain(details, credits)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun getStreamingAvailability(tmdbId: String): List<CountryStreaming> = withContext(Dispatchers.IO) {
        try {
            val sources = watchmodeApiService.getStreamingSources(tmdbId, "CL,US,IT")
            WatchmodeMapper.toDomain(sources)
        } catch (e: Exception) {
            // Fallback to empty states for the 3 countries
            listOf("CL", "US", "IT").map { region ->
                CountryStreaming(
                    country = when(region) {
                        "CL" -> "Chile"
                        "US" -> "United States"
                        "IT" -> "Italy"
                        else -> region
                    },
                    countryCode = region,
                    platforms = emptyList()
                )
            }
        }
    }

    fun getGenres(): List<String> = listOf("All", "Action", "Comedy", "Drama", "Horror", "Sci-Fi", "Romance", "Adventure", "Crime")
}
