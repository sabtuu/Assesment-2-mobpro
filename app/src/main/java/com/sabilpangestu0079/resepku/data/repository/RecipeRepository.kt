package com.sabilpangestu0079.resepku.data.repository

import com.sabilpangestu0079.resepku.data.dao.RecipeDao
import com.sabilpangestu0079.resepku.data.entity.IngredientEntity
import com.sabilpangestu0079.resepku.data.entity.RecipeEntity
import com.sabilpangestu0079.resepku.data.entity.RecipeWithIngredients
import kotlinx.coroutines.flow.Flow

class RecipeRepository(private val recipeDao: RecipeDao) {

    val allRecipes: Flow<List<RecipeWithIngredients>> = recipeDao.getAllRecipes()
    val favoriteRecipes: Flow<List<RecipeWithIngredients>> = recipeDao.getFavoriteRecipes()
    val trashRecipes: Flow<List<RecipeWithIngredients>> = recipeDao.getTrashRecipes()

    suspend fun getRecipeById(id: Long): RecipeWithIngredients? = recipeDao.getRecipeById(id)

    suspend fun insertRecipe(recipe: RecipeEntity, ingredients: List<IngredientEntity>) {
        recipeDao.insertRecipeWithIngredients(recipe, ingredients)
    }

    suspend fun updateRecipe(recipe: RecipeEntity, ingredients: List<IngredientEntity>) {
        recipeDao.updateRecipeWithIngredients(recipe, ingredients)
    }

    suspend fun moveToTrash(recipe: RecipeEntity) {
        recipeDao.updateRecipe(recipe.copy(isDeleted = true, deletedAt = System.currentTimeMillis()))
    }

    suspend fun restoreFromTrash(recipe: RecipeEntity) {
        recipeDao.updateRecipe(recipe.copy(isDeleted = false, deletedAt = null))
    }

    suspend fun toggleFavorite(recipe: RecipeEntity) {
        recipeDao.updateRecipe(recipe.copy(isFavorite = !recipe.isFavorite))
    }

    suspend fun deletePermanently(recipe: RecipeWithIngredients) {
        recipeDao.deleteIngredientsByRecipeId(recipe.recipe.id)
        recipeDao.deleteRecipePermanently(recipe.recipe)
    }

    suspend fun cleanOldTrash() {
        val sevenDaysInMillis = 7 * 24 * 60 * 60 * 1000L
        recipeDao.autoDeleteOldTrash(System.currentTimeMillis(), sevenDaysInMillis)
    }
}