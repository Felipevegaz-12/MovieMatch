package com.softserveacademy.moviematch

import com.softserveacademy.moviematch.data.remote.network.KtorClientFactory
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class KtorNetworkTest {

    @Test
    fun testHttpGetRequest() = runBlocking {
        val client = KtorClientFactory.create()
        try {
            // Using a simple public endpoint
            val response: HttpResponse = client.get("https://www.google.com")
            
            assertEquals(HttpStatusCode.OK, response.status)
            println("Response status: ${response.status}")
        } catch (e: Exception) {
            println("Error during network request: ${e.message}")
            throw e
        } finally {
            client.close()
        }
    }
}
