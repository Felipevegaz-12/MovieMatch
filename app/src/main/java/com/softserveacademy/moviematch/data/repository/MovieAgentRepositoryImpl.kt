package com.softserveacademy.moviematch.data.repository

import com.softserveacademy.moviematch.data.agent.MovieAgent
import com.softserveacademy.moviematch.domain.repository.MovieAgentRepository

class MovieAgentRepositoryImpl(
    private val movieAgent: MovieAgent
) : MovieAgentRepository {

    override suspend fun getRecommendation(request: String): Result<String> {
        return runCatching {
            movieAgent.getRecommendation(request)
        }
    }
}
