package com.softserveacademy.moviematch.domain.usecase

import com.softserveacademy.moviematch.domain.repository.MovieAgentRepository

class GetMovieRecommendationUseCase(
    private val repository: MovieAgentRepository
) {
    suspend operator fun invoke(request: String): Result<String> {
        return repository.getRecommendation(request)
    }
}
