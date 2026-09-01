package com.softserveacademy.moviematch.data.remote.mapper

import com.softserveacademy.moviematch.data.remote.dto.WatchmodeSourceDto
import com.softserveacademy.moviematch.domain.model.CountryStreaming

object WatchmodeMapper {

    fun toDomain(dtos: List<WatchmodeSourceDto>): List<CountryStreaming> {
        val regions = listOf("CL", "US", "IT")
        val countryNames = mapOf("CL" to "Chile", "US" to "United States", "IT" to "Italy")

        return regions.map { region ->
            val platforms = dtos
                .filter { it.region == region }
                .map { dto ->
                    val typeLabel = when (dto.type) {
                        "sub" -> "Subscription"
                        "purchase" -> "Rent / Buy"
                        "free" -> "Free"
                        "tve" -> "TV App"
                        else -> dto.type.replaceFirstChar { it.uppercase() }
                    }
                    "${dto.name} ($typeLabel)"
                }
                .distinct()

            CountryStreaming(
                country = countryNames[region] ?: region,
                countryCode = region,
                platforms = platforms
            )
        }
    }
}
