package com.softserveacademy.moviematch.presentation.home

import com.softserveacademy.moviematch.domain.model.Movie

data class HomeUiState(
    val movies: List<Movie> = emptyList(),
    val currentMovieIndex: Int = 0,
    val genres: List<String> = emptyList(),
    val selectedGenre: String = "All",
    val isLoading: Boolean = false,
    val likedMovies: Set<String> = emptySet(),
    val rejectedMovies: Set<String> = emptySet()
) {
    val currentMovie: Movie? get() = movies.getOrNull(currentMovieIndex)
    val isEndOfList: Boolean get() = currentMovieIndex >= movies.size && movies.isNotEmpty()
}
