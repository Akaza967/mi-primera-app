package com.example.myfirstapp.ui.navigation

sealed class Screen(val route: String) {
    object CategoryList : Screen("category_list")
    object AddEditCategory : Screen("add_edit_category?categoryId={categoryId}") {
        fun createRoute(categoryId: Int? = null) = "add_edit_category?categoryId=$categoryId"
    }
    object GameList : Screen("game_list/{categoryId}") {
        fun createRoute(categoryId: Int) = "game_list/$categoryId"
    }
    object AddEditGame : Screen("add_edit_game/{categoryId}?gameId={gameId}") {
        fun createRoute(categoryId: Int, gameId: Int? = null) = 
            "add_edit_game/$categoryId?gameId=$gameId"
    }
}
