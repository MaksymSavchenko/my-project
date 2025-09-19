package com.example.mychat.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mychat.data.model.ChatSession
import com.example.mychat.data.repository.ChatRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SessionListViewModel(
    private val chatRepository: ChatRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SessionListUiState())
    val uiState: StateFlow<SessionListUiState> = _uiState.asStateFlow()

    init {
        loadSessions()
    }

    private fun loadSessions() {
        viewModelScope.launch {
            chatRepository.getAllSessions().collect { sessions ->
                _uiState.value = _uiState.value.copy(
                    sessions = sessions,
                    isLoading = false
                )
            }
        }
    }

    fun deleteSession(session: ChatSession) {
        viewModelScope.launch {
            try {
                chatRepository.deleteMessagesBySessionId(session.id)
                chatRepository.deleteSession(session)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to delete session: ${e.message}"
                )
            }
        }
    }

    fun deleteAllSessions() {
        viewModelScope.launch {
            try {
                chatRepository.deleteAllSessions()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to delete all sessions: ${e.message}"
                )
            }
        }
    }

    fun renameSession(session: ChatSession, newTitle: String) {
        viewModelScope.launch {
            try {
                val updatedSession = session.copy(title = newTitle)
                chatRepository.updateSession(updatedSession)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to rename session: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class SessionListUiState(
    val sessions: List<ChatSession> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)
