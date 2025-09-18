package com.example.mychat.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mychat.data.model.OpenRouterModel
import com.example.mychat.data.repository.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ModelSelectionViewModel(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ModelSelectionUiState())
    val uiState: StateFlow<ModelSelectionUiState> = _uiState.asStateFlow()

    init {
        loadModels()
    }

    private fun loadModels() {
        _uiState.value = _uiState.value.copy(isLoading = true, error = null)

        viewModelScope.launch {
            try {
                val result = chatRepository.getAvailableModels()
                result.fold(
                    onSuccess = { models ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            models = models,
                            error = null
                        )
                    },
                    onFailure = { exception ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = "Failed to load models: ${exception.message}"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to load models: ${e.message}"
                )
            }
        }
    }

    fun selectModel(model: OpenRouterModel) {
        _uiState.value = _uiState.value.copy(selectedModel = model)
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun refreshModels() {
        loadModels()
    }
}

data class ModelSelectionUiState(
    val models: List<OpenRouterModel> = emptyList(),
    val selectedModel: OpenRouterModel? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)
