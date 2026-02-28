package com.meowmate.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.meowmate.ui.screens.cattv.CatTVScreen
import com.meowmate.ui.screens.games.GamePlayScreen
import com.meowmate.ui.screens.games.GamesScreen
import com.meowmate.ui.screens.home.HomeScreen
import com.meowmate.ui.screens.knowledge.ChatScreen
import com.meowmate.ui.screens.knowledge.KnowledgeScreen
import com.meowmate.ui.screens.settings.SettingsScreen
import com.meowmate.ui.screens.sounds.SoundsScreen
import com.meowmate.ui.screens.translator.TranslatorScreen
import com.meowmate.util.SettingsManager

@Composable
fun MeowMateNavGraph(settingsManager: SettingsManager) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(onNavigate = { route -> navController.navigate(route) })
        }
        composable(Screen.Knowledge.route) {
            KnowledgeScreen(
                onNavigateToChat = { navController.navigate(Screen.Chat.route) },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Chat.route) {
            ChatScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Sounds.route) {
            SoundsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Translator.route) {
            TranslatorScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Games.route) {
            GamesScreen(
                onNavigateToGame = { gameId ->
                    navController.navigate(Screen.GamePlay.createRoute(gameId))
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            Screen.GamePlay.route,
            arguments = listOf(navArgument("gameId") { type = NavType.StringType })
        ) { backStackEntry ->
            GamePlayScreen(
                gameId = backStackEntry.arguments?.getString("gameId") ?: "",
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.CatTV.route) {
            CatTVScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(
                settingsManager = settingsManager,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
