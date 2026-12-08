package com.softserveacademy.moviematch.presentation.recommendation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.softserveacademy.moviematch.domain.usecase.GetMovieRecommendationUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AiRecommendationViewModel(
    private val getMovieRecommendationUseCase: GetMovieRecommendationUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AiRecommendationUiState())
    val uiState: StateFlow<AiRecommendationUiState> = _uiState.asStateFlow()

    fun onQueryChanged(newQuery: String) {
        _uiState.update { it.copy(query = newQuery) }
    }

    fun getRecommendation(prompt: String? = null) {
        val currentQuery = (prompt ?: _uiState.value.query).trim()
        if (currentQuery.isBlank()) return

        _uiState.update {
            it.copy(
                query = currentQuery,
                isLoading = true,
                error = null,
                response = ""
            )
        }

        viewModelScope.launch {
            val result = getMovieRecommendationUseCase(currentQuery)
            result.fold(
                onSuccess = { recommendation ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            response = recommendation,
                            error = null
                        )
                    }
                },
                onFailure = { throwable ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = throwable.localizedMessage ?: "An error occurred while fetching recommendation."
                        )
                    }
                }
            )
        }
    }
}

class AiRecommendationViewModelFactory(
    private val useCase: GetMovieRecommendationUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AiRecommendationViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AiRecommendationViewModel(useCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
