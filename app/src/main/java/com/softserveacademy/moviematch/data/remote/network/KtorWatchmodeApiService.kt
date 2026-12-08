package com.softserveacademy.moviematch.data.remote.network

import com.softserveacademy.moviematch.BuildConfig
import com.softserveacademy.moviematch.data.remote.dto.WatchmodeSourceDto
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*

class KtorWatchmodeApiService(private val client: HttpClient) {

    private val baseUrl = "https://api.watchmode.com/v1"
    private val apiKey = BuildConfig.WATCHMODE_API_KEY

    suspend fun getStreamingSources(tmdbId: String, regions: String): List<WatchmodeSourceDto> {
        val watchmodeId = "movie-$tmdbId"
        return client.get("$baseUrl/title/$watchmodeId/sources/") {
            parameter("apiKey", apiKey)
            parameter("regions", regions)
        }.body()
    }
}
