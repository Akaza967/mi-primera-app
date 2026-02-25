package com.example.myfirstapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myfirstapp.ui.screens.AddEditCategoryScreen
import com.example.myfirstapp.ui.screens.AddEditGameScreen
import com.example.myfirstapp.ui.screens.CategoryListScreen
import com.example.myfirstapp.ui.screens.GameListScreen
import com.example.myfirstapp.ui.viewmodel.GameViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: GameViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.CategoryList.route
    ) {
        composable(Screen.CategoryList.route) {
            CategoryListScreen(
                viewModel = viewModel,
                onCategoryClick = { categoryId ->
                    navController.navigate(Screen.GameList.createRoute(categoryId))
                },
                onEditCategoryClick = { categoryId ->
                    navController.navigate(Screen.AddEditCategory.createRoute(categoryId))
                },
                onAddCategoryClick = {
                    navController.navigate(Screen.AddEditCategory.createRoute())
                }
            )
        }

        composable(
            route = Screen.AddEditCategory.route,
            arguments = listOf(navArgument("categoryId") { 
                type = NavType.IntType
                defaultValue = -1 
            })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: -1
            AddEditCategoryScreen(
                viewModel = viewModel,
                categoryId = categoryId,
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.GameList.route,
            arguments = listOf(navArgument("categoryId") { type = NavType.IntType })
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: return@composable
            GameListScreen(
                viewModel = viewModel,
                categoryId = categoryId,
                onBackClick = { navController.popBackStack() },
                onAddGameClick = { catId ->
                    navController.navigate(Screen.AddEditGame.createRoute(catId))
                },
                onEditGameClick = { catId, gameId ->
                    navController.navigate(Screen.AddEditGame.createRoute(catId, gameId))
                }
            )
        }

        composable(
            route = Screen.AddEditGame.route,
            arguments = listOf(
                navArgument("categoryId") { type = NavType.IntType },
                navArgument("gameId") { 
                    type = NavType.IntType
                    defaultValue = -1 
                }
            )
        ) { backStackEntry ->
            val categoryId = backStackEntry.arguments?.getInt("categoryId") ?: return@composable
            val gameId = backStackEntry.arguments?.getInt("gameId") ?: -1
            AddEditGameScreen(
                viewModel = viewModel,
                categoryId = categoryId,
                gameId = gameId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
