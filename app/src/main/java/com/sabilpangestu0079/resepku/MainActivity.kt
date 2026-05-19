package com.sabilpangestu0079.resepku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sabilpangestu0079.resepku.navigation.Screen
import com.sabilpangestu0079.resepku.ui.*
import com.sabilpangestu0079.resepku.ui.theme.ResepKuTheme
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val viewModel: RecipeViewModel = viewModel()
            val isDarkMode by viewModel.isDarkMode.collectAsState()
            val themeColor by viewModel.themeColor.collectAsState()

            ResepKuTheme(darkTheme = isDarkMode, themeColor = themeColor) {
                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = Screen.Home.route
                ) {
                    composable(Screen.Home.route) {
                        HomeScreen(navController, viewModel)
                    }
                    composable(Screen.AddRecipe.route) {
                        AddRecipeScreen(navController, viewModel)
                    }
                    composable(Screen.Favorite.route) {
                        FavoriteScreen(navController, viewModel)
                    }
                    composable(Screen.Trash.route) {
                        TrashScreen(navController, viewModel)
                    }
                    composable(Screen.Settings.route) {
                        SettingsScreen(navController, viewModel)
                    }
                    composable(
                        route = Screen.DetailRecipe.route,
                        arguments = listOf(navArgument("recipeId") { type = NavType.LongType })
                    ) { backStackEntry ->
                        val recipeId = backStackEntry.arguments?.getLong("recipeId") ?: 0L
                        DetailRecipeScreen(navController, viewModel, recipeId)
                    }
                    composable(
                        route = Screen.EditRecipe.route,
                        arguments = listOf(navArgument("recipeId") { type = NavType.LongType })
                    ) { backStackEntry ->
                        val recipeId = backStackEntry.arguments?.getLong("recipeId") ?: 0L
                        EditRecipeScreen(navController, viewModel, recipeId)
                    }
                }
            }
        }
    }
}