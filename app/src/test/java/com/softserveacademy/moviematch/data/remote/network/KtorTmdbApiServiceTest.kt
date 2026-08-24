package com.softserveacademy.moviematch.data.remote.network

import io.ktor.client.*
import io.ktor.client.engine.mock.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Test

class KtorTmdbApiServiceTest {

    @Test
    fun `getPopularMovies returns success`() = runBlocking {
        val mockEngine = MockEngine { _ ->
            respond(
                content = """
                    {
                        "results": [
                            {
                                "id": 1,
                                "title": "Test Movie",
                                "poster_path": "/test.jpg",
                                "backdrop_path": "/back.jpg",
                                "vote_average": 8.5,
                                "release_date": "2024-01-01",
                                "overview": "Test Overview"
                            }
                        ]
                    }
                """.trimIndent(),
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, ContentType.Application.Json.toString())
            )
        }

        val client = HttpClient(mockEngine) {
            install(ContentNegotiation) {
                json(Json { ignoreUnknownKeys = true })
            }
        }

        val apiService = KtorTmdbApiService(client)
        val response = apiService.getPopularMovies()

        assertEquals(1, response.results.size)
        assertEquals("Test Movie", response.results[0].title)
    }
}
