package com.example.mychat.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mychat.data.model.ChatMessage
import com.example.mychat.data.model.ChatSession
import com.example.mychat.data.model.Message
import com.example.mychat.data.repository.ChatRepository
import com.example.mychat.data.security.SecureStorage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ChatViewModel(
    private val chatRepository: ChatRepository,
    private val secureStorage: SecureStorage,
    private val sessionId: Long? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    private var currentSessionId: Long? = sessionId

    init {
        if (sessionId != null) {
            loadExistingSession(sessionId)
        }
    }

    private fun loadExistingSession(sessionId: Long) {
        viewModelScope.launch {
            try {
                val session = chatRepository.getSessionById(sessionId)
                if (session != null) {
                    _uiState.value = _uiState.value.copy(
                        session = session,
                        selectedModel = com.example.mychat.data.model.OpenRouterModel(
                            id = session.modelId,
                            name = session.modelName
                        )
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        error = "Session not found"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to load session: ${e.message}"
                )
            }
        }
    }

    fun initializeNewSession(selectedModel: com.example.mychat.data.model.OpenRouterModel) {
        viewModelScope.launch {
            try {
                val session = ChatSession(
                    title = "New Chat",
                    modelId = selectedModel.id,
                    modelName = selectedModel.name
                )
                currentSessionId = chatRepository.insertSession(session)
                _uiState.value = _uiState.value.copy(
                    session = session.copy(id = currentSessionId!!),
                    selectedModel = selectedModel
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    error = "Failed to create session: ${e.message}"
                )
            }
        }
    }

    fun sendMessage(content: String) {
        if (content.isBlank() || currentSessionId == null) return

        val userMessage = Message(
            sessionId = currentSessionId!!,
            content = content,
            isFromUser = true
        )

        viewModelScope.launch {
            // Add user message to database
            chatRepository.insertMessage(userMessage)

            // Update session title if this is the first message
            val currentSession = _uiState.value.session
            if (currentSession != null && currentSession.title == "New Chat") {
                val shortTitle = generateShortTitle(content)
                val updatedSession = currentSession.copy(
                    title = shortTitle,
                    lastMessageAt = System.currentTimeMillis()
                )
                chatRepository.updateSession(updatedSession)
                _uiState.value = _uiState.value.copy(session = updatedSession)
            }

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )

            try {
                val apiKey = secureStorage.getApiKey()
                if (apiKey == null) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "API key not found"
                    )
                    return@launch
                }

                // Get conversation history
                val messagesFlow = chatRepository.getMessagesBySessionId(currentSessionId!!)
                val messages = messagesFlow.first()
                val chatMessages = messages.map { message ->
                    ChatMessage(
                        role = if (message.isFromUser) "user" else "assistant",
                        content = message.content
                    )
                }

                val result = chatRepository.sendMessage(
                    apiKey = apiKey,
                    model = _uiState.value.selectedModel?.id ?: "",
                    messages = chatMessages
                )

                result.fold(
                    onSuccess = { response ->
                        val aiMessage = Message(
                            sessionId = currentSessionId!!,
                            content = response,
                            isFromUser = false
                        )
                        chatRepository.insertMessage(aiMessage)

                        // Update session timestamp
                        val currentSession = _uiState.value.session
                        if (currentSession != null) {
                            chatRepository.updateSession(
                                currentSession.copy(lastMessageAt = System.currentTimeMillis())
                            )
                        }

                        _uiState.value = _uiState.value.copy(isLoading = false)
                    },
                    onFailure = { exception ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = "Failed to send message: ${exception.message}"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to send message: ${e.message}"
                )
            }
        }
    }
    
    private fun generateShortTitle(content: String): String {
        // Take first 50 characters and clean up
        val cleaned = content.trim()
            .replace("\n", " ")
            .replace(Regex("\\s+"), " ")
        
        return if (cleaned.length <= 50) {
            cleaned
        } else {
            cleaned.take(47) + "..."
        }
    }

    fun editMessage(messageId: Long, newContent: String) {
        if (newContent.isBlank() || currentSessionId == null) return

        viewModelScope.launch {
            try {
                // Get all messages to find the one to edit and subsequent messages
                val messagesFlow = chatRepository.getMessagesBySessionId(currentSessionId!!)
                val messages = messagesFlow.first()
                
                val messageIndex = messages.indexOfFirst { it.id == messageId }
                if (messageIndex == -1) return@launch
                
                val messageToEdit = messages[messageIndex]
                if (!messageToEdit.isFromUser) return@launch // Can only edit user messages
                
                // Update the user message
                val updatedMessage = messageToEdit.copy(content = newContent)
                chatRepository.updateMessage(updatedMessage)
                
                // Delete all messages after the edited message (AI responses)
                val messagesToDelete = messages.subList(messageIndex + 1, messages.size)
                messagesToDelete.forEach { message ->
                    chatRepository.deleteMessage(message)
                }
                
                // Regenerate AI response
                _uiState.value = _uiState.value.copy(
                    isLoading = true,
                    error = null
                )
                
                val apiKey = secureStorage.getApiKey()
                if (apiKey == null) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "API key not found"
                    )
                    return@launch
                }
                
                // Get updated conversation history
                val updatedMessagesFlow = chatRepository.getMessagesBySessionId(currentSessionId!!)
                val updatedMessages = updatedMessagesFlow.first()
                val chatMessages = updatedMessages.map { message ->
                    ChatMessage(
                        role = if (message.isFromUser) "user" else "assistant",
                        content = message.content
                    )
                }
                
                val result = chatRepository.sendMessage(
                    apiKey = apiKey,
                    model = _uiState.value.selectedModel?.id ?: "",
                    messages = chatMessages
                )
                
                result.fold(
                    onSuccess = { response ->
                        val aiMessage = Message(
                            sessionId = currentSessionId!!,
                            content = response,
                            isFromUser = false
                        )
                        chatRepository.insertMessage(aiMessage)
                        
                        // Update session timestamp
                        val currentSession = _uiState.value.session
                        if (currentSession != null) {
                            chatRepository.updateSession(
                                currentSession.copy(lastMessageAt = System.currentTimeMillis())
                            )
                        }
                        
                        _uiState.value = _uiState.value.copy(isLoading = false)
                    },
                    onFailure = { exception ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = "Failed to regenerate response: ${exception.message}"
                        )
                    }
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Failed to edit message: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class ChatUiState(
    val session: ChatSession? = null,
    val selectedModel: com.example.mychat.data.model.OpenRouterModel? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
