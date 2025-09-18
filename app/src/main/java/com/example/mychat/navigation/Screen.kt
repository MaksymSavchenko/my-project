package com.example.mychat.navigation

sealed class Screen(val route: String) {
    object ApiKeySetup : Screen("api_key_setup")
    object ModelSelection : Screen("model_selection")
    object Chat : Screen("chat/{sessionId}") {
        fun createRoute(sessionId: Long) = "chat/$sessionId"
    }
    object NewChat : Screen("new_chat/{modelId}/{modelName}") {
        fun createRoute(modelId: String, modelName: String) = "new_chat/$modelId/$modelName"
    }
    object SessionList : Screen("session_list")
    object News : Screen("news")
    object Library : Screen("library")
    object About : Screen("about")
}
