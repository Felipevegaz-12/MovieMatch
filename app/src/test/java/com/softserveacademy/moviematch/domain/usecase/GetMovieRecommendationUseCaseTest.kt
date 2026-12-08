package com.softserveacademy.moviematch.domain.usecase

import com.softserveacademy.moviematch.domain.repository.MovieAgentRepository
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetMovieRecommendationUseCaseTest {

    @Test
    fun `invoke delegates to repository and returns success`() = runBlocking {
        val fakeRepository = object : MovieAgentRepository {
            override suspend fun getRecommendation(request: String): Result<String> {
                return Result.success("Recommendation for $request")
            }
        }

        val useCase = GetMovieRecommendationUseCase(fakeRepository)
        val result = useCase("Interstellar")

        assertTrue(result.isSuccess)
        assertEquals("Recommendation for Interstellar", result.getOrNull())
    }
}
