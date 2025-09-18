package com.example.mychat.data.model

data class OpenRouterModel(
    val id: String,
    val name: String,
    val description: String? = null,
    val context_length: Int? = null,
    val pricing: Pricing? = null
)

data class Pricing(
    val prompt: String? = null,
    val completion: String? = null
)

data class OpenRouterModelsResponse(
    val data: List<OpenRouterModel>
)
