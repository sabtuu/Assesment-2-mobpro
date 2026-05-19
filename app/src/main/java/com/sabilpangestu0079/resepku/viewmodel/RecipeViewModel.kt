package com.sabilpangestu0079.resepku.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.sabilpangestu0079.resepku.data.database.RecipeDatabase
import com.sabilpangestu0079.resepku.data.datastore.SettingsDataStore
import com.sabilpangestu0079.resepku.data.entity.IngredientEntity
import com.sabilpangestu0079.resepku.data.entity.RecipeEntity
import com.sabilpangestu0079.resepku.data.entity.RecipeWithIngredients
import com.sabilpangestu0079.resepku.data.repository.RecipeRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class RecipeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: RecipeRepository
    val settingsDataStore: SettingsDataStore

    // States dari DataStore
    val isDarkMode: StateFlow<Boolean>
    val themeColor: StateFlow<String>
    val isGridMode: StateFlow<Boolean>

    // Query pencarian & filter kategori
    val searchQuery = MutableStateFlow("")
    val selectedCategory = MutableStateFlow("Semua")

    // State penampung data resep utama
    val filteredRecipes: StateFlow<List<RecipeWithIngredients>>
    val favoriteRecipes: StateFlow<List<RecipeWithIngredients>>
    val trashRecipes: StateFlow<List<RecipeWithIngredients>>

    init {
        val dao = RecipeDatabase.getDatabase(application).recipeDao()
        repository = RecipeRepository(dao)
        settingsDataStore = SettingsDataStore(application)

        isDarkMode = settingsDataStore.isDarkMode.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)
        themeColor = settingsDataStore.themeColor.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "Orange")
        isGridMode = settingsDataStore.isGridMode.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

        favoriteRecipes = repository.favoriteRecipes.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        trashRecipes = repository.trashRecipes.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        filteredRecipes = combine(repository.allRecipes, searchQuery, selectedCategory) { list, query, cat ->
            list.filter { item ->
                (cat == "Semua" || item.recipe.category.equals(cat, ignoreCase = true)) &&
                        item.recipe.title.contains(query, ignoreCase = true)
            }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        // Bersihkan sampah otomatis > 7 hari setiap aplikasi dibuka
        viewModelScope.launch {
            repository.cleanOldTrash()
        }
    }

    fun insertRecipe(title: String, category: String, time: Int, diff: String, steps: String, uri: String?, ingredients: List<Pair<String, String>>) {
        viewModelScope.launch {
            val recipe = RecipeEntity(title = title, category = category, cookingTime = time, difficulty = diff, steps = steps, imageUri = uri)
            val ingEntities = ingredients.map { IngredientEntity(recipeId = 0, ingredientName = it.first, quantity = it.second) }
            repository.insertRecipe(recipe, ingEntities)
        }
    }

    fun updateRecipe(id: Long, title: String, category: String, time: Int, diff: String, steps: String, uri: String?, ingredients: List<Pair<String, String>>, isFav: Boolean) {
        viewModelScope.launch {
            val recipe = RecipeEntity(id = id, title = title, category = category, cookingTime = time, difficulty = diff, steps = steps, imageUri = uri, isFavorite = isFav)
            val ingEntities = ingredients.map { IngredientEntity(recipeId = id, ingredientName = it.first, quantity = it.second) }
            repository.updateRecipe(recipe, ingEntities)
        }
    }

    fun moveToTrash(recipe: RecipeEntity) = viewModelScope.launch { repository.moveToTrash(recipe) }
    fun restoreFromTrash(recipe: RecipeEntity) = viewModelScope.launch { repository.restoreFromTrash(recipe) }
    fun toggleFavorite(recipe: RecipeEntity) = viewModelScope.launch { repository.toggleFavorite(recipe) }
    fun deletePermanently(recipe: RecipeWithIngredients) = viewModelScope.launch { repository.deletePermanently(recipe) }
    suspend fun getRecipeById(id: Long): RecipeWithIngredients? = repository.getRecipeById(id)

    fun setDarkMode(enabled: Boolean) = viewModelScope.launch { settingsDataStore.saveDarkMode(enabled) }
    fun setThemeColor(color: String) = viewModelScope.launch { settingsDataStore.saveThemeColor(color) }
    fun setGridMode(isGrid: Boolean) = viewModelScope.launch { settingsDataStore.saveGridMode(isGrid) }
}