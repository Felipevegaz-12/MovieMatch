package com.softserveacademy.moviematch.domain.repository

interface MovieAgentRepository {
    suspend fun getRecommendation(request: String): Result<String>
}
