package com.sabilpangestu0079.resepku.data

class RecipeRepository(private val dao: RecipeDao) {

    fun getAllRecipes() = dao.getAllRecipes()

    suspend fun insertRecipe(recipe: RecipeEntity) {
        dao.insertRecipe(recipe)
    }

    suspend fun updateRecipe(recipe: RecipeEntity) {
        dao.updateRecipe(recipe)
    }

    suspend fun deleteRecipe(recipe: RecipeEntity) {
        dao.deleteRecipe(recipe)
    }

    suspend fun getRecipeById(id: Int) = dao.getRecipeById(id)
}
