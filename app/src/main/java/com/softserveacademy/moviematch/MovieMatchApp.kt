package com.softserveacademy.moviematch

import android.app.Application
import androidx.room.Room
import com.softserveacademy.moviematch.data.FavoriteMovieRepository
import com.softserveacademy.moviematch.data.MovieRepository
import com.softserveacademy.moviematch.data.UserPreferencesRepository
import com.softserveacademy.moviematch.data.local.MovieMatchDatabase
import com.softserveacademy.moviematch.data.remote.network.KtorClientFactory
import com.softserveacademy.moviematch.data.remote.network.KtorTmdbApiService
import com.softserveacademy.moviematch.data.remote.network.KtorWatchmodeApiService

class MovieMatchApp : Application() {

    private val httpClient by lazy { KtorClientFactory.create() }
    private val tmdbApiService by lazy { KtorTmdbApiService(httpClient) }
    private val watchmodeApiService by lazy { KtorWatchmodeApiService(httpClient) }

    private val database by lazy {
        Room.databaseBuilder(
            this,
            MovieMatchDatabase::class.java,
            "movie_match_db"
        ).build()
    }
    
    val movieRepository by lazy { MovieRepository(tmdbApiService, watchmodeApiService) }
    val favoriteMovieRepository by lazy { FavoriteMovieRepository(database.favoriteMovieDao()) }
    val userPreferencesRepository by lazy { UserPreferencesRepository() }
}
