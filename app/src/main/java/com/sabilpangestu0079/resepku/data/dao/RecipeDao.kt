package com.sabilpangestu0079.resepku.data.dao

import androidx.room.*
import com.sabilpangestu0079.resepku.data.entity.IngredientEntity
import com.sabilpangestu0079.resepku.data.entity.RecipeEntity
import com.sabilpangestu0079.resepku.data.entity.RecipeWithIngredients
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {

    @Transaction
    @Query("SELECT * FROM recipes WHERE isDeleted = 0")
    fun getAllRecipes(): Flow<List<RecipeWithIngredients>>

    @Transaction
    @Query("SELECT * FROM recipes WHERE isDeleted = 0 AND isFavorite = 1")
    fun getFavoriteRecipes(): Flow<List<RecipeWithIngredients>>

    @Transaction
    @Query("SELECT * FROM recipes WHERE isDeleted = 1")
    fun getTrashRecipes(): Flow<List<RecipeWithIngredients>>

    @Transaction
    @Query("SELECT * FROM recipes WHERE id = :recipeId LIMIT 1")
    suspend fun getRecipeById(recipeId: Long): RecipeWithIngredients?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRecipe(recipe: RecipeEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIngredients(ingredients: List<IngredientEntity>)

    @Update
    suspend fun updateRecipe(recipe: RecipeEntity)

    @Query("DELETE FROM ingredients WHERE recipeId = :recipeId")
    suspend fun deleteIngredientsByRecipeId(recipeId: Long)

    @Delete
    suspend fun deleteRecipePermanently(recipe: RecipeEntity)

    @Query("DELETE FROM recipes WHERE isDeleted = 1 AND :currentTime - deletedAt > :expiryTime")
    suspend fun autoDeleteOldTrash(currentTime: Long, expiryTime: Long)

    @Transaction
    suspend fun insertRecipeWithIngredients(recipe: RecipeEntity, ingredients: List<IngredientEntity>) {
        val recipeId = insertRecipe(recipe)
        val updatedIngredients = ingredients.map { it.copy(recipeId = recipeId) }
        insertIngredients(updatedIngredients)
    }

    @Transaction
    suspend fun updateRecipeWithIngredients(recipe: RecipeEntity, ingredients: List<IngredientEntity>) {
        updateRecipe(recipe)
        deleteIngredientsByRecipeId(recipe.id)
        val updatedIngredients = ingredients.map { it.copy(recipeId = recipe.id) }
        insertIngredients(updatedIngredients)
    }
}