package com.example.mychat.data.repository

import com.example.mychat.data.dao.ChatSessionDao
import com.example.mychat.data.dao.MessageDao
import com.example.mychat.data.model.ChatSession
import com.example.mychat.data.model.Message
import com.example.mychat.data.model.OpenRouterModel
import com.example.mychat.network.NetworkModule
import kotlinx.coroutines.flow.Flow

class ChatRepository constructor(
    private val chatSessionDao: ChatSessionDao,
    private val messageDao: MessageDao
) {
    private val openRouterApi = NetworkModule.openRouterApi

    // Session operations
    fun getAllSessions(): Flow<List<ChatSession>> = chatSessionDao.getAllSessions()
    
    suspend fun getSessionById(sessionId: Long): ChatSession? = 
        chatSessionDao.getSessionById(sessionId)
    
    suspend fun insertSession(session: ChatSession): Long = 
        chatSessionDao.insertSession(session)
    
    suspend fun updateSession(session: ChatSession) = 
        chatSessionDao.updateSession(session)
    
    suspend fun deleteSession(session: ChatSession) = 
        chatSessionDao.deleteSession(session)
    
    suspend fun deleteAllSessions() = 
        chatSessionDao.deleteAllSessions()

    // Message operations
    fun getMessagesBySessionId(sessionId: Long): Flow<List<Message>> = 
        messageDao.getMessagesBySessionId(sessionId)
    
    suspend fun insertMessage(message: Message): Long = 
        messageDao.insertMessage(message)
    
    suspend fun insertMessages(messages: List<Message>) = 
        messageDao.insertMessages(messages)
    
    suspend fun updateMessage(message: Message) = 
        messageDao.updateMessage(message)
    
    suspend fun deleteMessage(message: Message) = 
        messageDao.deleteMessage(message)
    
    suspend fun deleteMessagesBySessionId(sessionId: Long) = 
        messageDao.deleteMessagesBySessionId(sessionId)

    // API operations
    suspend fun getAvailableModels(): Result<List<OpenRouterModel>> {
        return try {
            val response = openRouterApi.getModels()
            if (response.isSuccessful) {
                Result.success(response.body()?.data ?: emptyList())
            } else {
                Result.failure(Exception("Failed to fetch models: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun sendMessage(
        apiKey: String,
        model: String,
        messages: List<com.example.mychat.data.model.ChatMessage>
    ): Result<String> {
        return try {
            val request = com.example.mychat.data.model.ChatRequest(
                model = model,
                messages = messages
            )
            val response = openRouterApi.sendMessage("Bearer $apiKey", request)
            if (response.isSuccessful) {
                val content = response.body()?.choices?.firstOrNull()?.message?.content
                if (content != null) {
                    Result.success(content)
                } else {
                    Result.failure(Exception("No response content received"))
                }
            } else {
                Result.failure(Exception("API request failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
