package com.softserveacademy.moviematch.data

import com.softserveacademy.moviematch.data.local.dao.FavoriteMovieDao
import com.softserveacademy.moviematch.data.local.entity.FavoriteMovie
import com.softserveacademy.moviematch.domain.model.Movie
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoriteMovieRepository(private val dao: FavoriteMovieDao) {

    fun getFavoriteMovies(): Flow<List<Movie>> {
        return dao.getAllFavorites().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }

    fun isFavorite(movieId: String): Flow<Boolean> = dao.isFavorite(movieId)

    suspend fun toggleFavorite(movie: Movie, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            dao.deleteFavoriteById(movie.id)
        } else {
            dao.insertFavorite(movie.toEntity())
        }
    }

    private fun FavoriteMovie.toDomainModel(): Movie {
        return Movie(
            id = movieId,
            title = title,
            year = year,
            genres = emptyList(),
            rating = rating,
            description = "",
            posterUrl = posterUrl,
            backdropUrl = "",
            director = "",
            cast = emptyList(),
            runtime = ""
        )
    }

    private fun Movie.toEntity(): FavoriteMovie {
        return FavoriteMovie(
            movieId = id,
            title = title,
            posterUrl = posterUrl,
            year = year,
            rating = rating
        )
    }
}
