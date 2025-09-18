package com.example.mychat.network

import com.example.mychat.data.model.ChatRequest
import com.example.mychat.data.model.ChatResponse
import com.example.mychat.data.model.OpenRouterModelsResponse
import retrofit2.Response
import retrofit2.http.*

interface OpenRouterApi {
    @GET("models")
    suspend fun getModels(): Response<OpenRouterModelsResponse>

    @POST("chat/completions")
    suspend fun sendMessage(
        @Header("Authorization") authorization: String,
        @Body request: ChatRequest
    ): Response<ChatResponse>
}
