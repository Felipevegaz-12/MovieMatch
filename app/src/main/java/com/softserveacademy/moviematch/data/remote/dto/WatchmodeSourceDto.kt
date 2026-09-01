package com.softserveacademy.moviematch.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WatchmodeSourceDto(
    @SerialName("source_id") val sourceId: Int,
    val name: String,
    val type: String,
    val region: String,
    @SerialName("ios_url") val iosUrl: String? = null,
    @SerialName("android_url") val androidUrl: String? = null,
    @SerialName("web_url") val webUrl: String? = null,
    val format: String? = null,
    val price: Double? = null
)
