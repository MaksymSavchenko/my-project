package com.example.mychat.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mychat.data.repository.ChatRepository
import com.example.mychat.data.security.SecureStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ApiKeyViewModel(
    private val secureStorage: SecureStorage,
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ApiKeyUiState())
    val uiState: StateFlow<ApiKeyUiState> = _uiState.asStateFlow()

    init {
        checkApiKeyStatus()
    }

    private fun checkApiKeyStatus() {
        _uiState.value = _uiState.value.copy(
            hasApiKey = secureStorage.hasApiKey(),
            isLoading = false
        )
    }

    fun saveApiKey(apiKey: String) {
        if (apiKey.isBlank()) {
            _uiState.value = _uiState.value.copy(
                error = "API key cannot be empty"
            )
            return
        }

        _uiState.value = _uiState.value.copy(isLoading = true, error = null)

        viewModelScope.launch {
            try {
                // Test the API key by fetching models
                val result = chatRepository.getAvailableModels()
                result.fold(
                    onSuccess = {
                        secureStorage.saveApiKey(apiKey)
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            hasApiKey = true,
                            error = null
                        )
                    },
                    onFailure = { exception ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = "Invalid API key: ${exception.message}"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to validate API key: ${e.message}"
                )
            }
        }
    }

    fun clearApiKey() {
        secureStorage.clearApiKey()
        _uiState.value = _uiState.value.copy(hasApiKey = false)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class ApiKeyUiState(
    val hasApiKey: Boolean = false,
    val isLoading: Boolean = true,
    val error: String? = null
)
