package com.softserveacademy.moviematch.presentation.recommendation

data class AiRecommendationUiState(
    val query: String = "",
    val response: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)
