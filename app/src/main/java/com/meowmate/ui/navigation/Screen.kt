package com.meowmate.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Knowledge : Screen("knowledge")
    object Chat : Screen("chat")
    object Sounds : Screen("sounds")
    object Translator : Screen("translator")
    object Games : Screen("games")
    object GamePlay : Screen("gameplay/{gameId}") {
        fun createRoute(gameId: String) = "gameplay/$gameId"
    }
    object CatTV : Screen("cattv")
    object Settings : Screen("settings")
}
