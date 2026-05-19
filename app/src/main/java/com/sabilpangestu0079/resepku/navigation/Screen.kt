package com.sabilpangestu0079.resepku.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object AddRecipe : Screen("add_recipe")
    object Favorite : Screen("favorite")
    object Trash : Screen("trash")
    object Settings : Screen("settings")
    object DetailRecipe : Screen("detail/{recipeId}") {
        fun createRoute(recipeId: Long) = "detail/$recipeId"
    }
    object EditRecipe : Screen("edit/{recipeId}") {
        fun createRoute(recipeId: Long) = "edit/$recipeId"
    }
}