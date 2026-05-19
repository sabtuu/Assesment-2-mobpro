package com.sabilpangestu0079.resepku.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sabilpangestu0079.resepku.ui.AddRecipeScreen
import com.sabilpangestu0079.resepku.ui.HomeScreen
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: RecipeViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable(route = Screen.Add.route) {
            AddRecipeScreen(
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}