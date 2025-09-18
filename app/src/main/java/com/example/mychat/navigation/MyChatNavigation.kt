package com.example.mychat.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mychat.ui.screen.AboutScreen
import com.example.mychat.ui.screen.ApiKeySetupScreen
import com.example.mychat.ui.screen.ChatScreen
import com.example.mychat.ui.screen.LibraryScreen
import com.example.mychat.ui.screen.ModelSelectionScreen
import com.example.mychat.ui.screen.NewsScreen
import com.example.mychat.ui.screen.SessionListScreen

@Composable
fun MyChatNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ApiKeySetup.route
    ) {
        composable(Screen.ApiKeySetup.route) {
            ApiKeySetupScreen(
                onApiKeySaved = {
                    navController.navigate(Screen.SessionList.route) {
                        popUpTo(Screen.ApiKeySetup.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.SessionList.route) {
            SessionListScreen(
                onNewChat = {
                    navController.navigate(Screen.ModelSelection.route)
                },
                onChatSelected = { sessionId ->
                    navController.navigate(Screen.Chat.createRoute(sessionId))
                },
                onNewsClicked = {
                    navController.navigate(Screen.News.route)
                },
                onLibraryClicked = {
                    navController.navigate(Screen.Library.route)
                },
                onAboutClicked = {
                    navController.navigate(Screen.About.route)
                }
            )
        }

        composable(Screen.ModelSelection.route) {
            ModelSelectionScreen(
                onModelSelected = { model ->
                    val encodedModelId = java.net.URLEncoder.encode(model.id, "UTF-8")
                    val encodedModelName = java.net.URLEncoder.encode(model.name, "UTF-8")
                    navController.navigate(Screen.NewChat.createRoute(encodedModelId, encodedModelName))
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.NewChat.route) { backStackEntry ->
            val encodedModelId = backStackEntry.arguments?.getString("modelId") ?: ""
            val encodedModelName = backStackEntry.arguments?.getString("modelName") ?: ""
            val modelId = java.net.URLDecoder.decode(encodedModelId, "UTF-8")
            val modelName = java.net.URLDecoder.decode(encodedModelName, "UTF-8")
            ChatScreen(
                sessionId = null,
                selectedModelId = modelId,
                selectedModelName = modelName,
                onBack = {
                    navController.navigate(Screen.SessionList.route) {
                        popUpTo(Screen.SessionList.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Chat.route) { backStackEntry ->
            val sessionId = backStackEntry.arguments?.getString("sessionId")?.toLongOrNull()
            ChatScreen(
                sessionId = sessionId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.News.route) {
            NewsScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Library.route) {
            LibraryScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.About.route) {
            AboutScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
