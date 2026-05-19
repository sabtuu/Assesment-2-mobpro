package com.sabilpangestu0079.resepku.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sabilpangestu0079.resepku.navigation.Screen
import com.sabilpangestu0079.resepku.ui.components.EmptyState
import com.sabilpangestu0079.resepku.ui.components.RecipeCard
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteScreen(navController: NavController, viewModel: RecipeViewModel) {
    val favRecipes by viewModel.favoriteRecipes.collectAsState()
    val isGridMode by viewModel.isGridMode.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Resep Favorit ❤️") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            if (favRecipes.isEmpty()) {
                EmptyState("Belum ada resep favorit.")
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(if (isGridMode) 2 else 1),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(favRecipes) { item ->
                        RecipeCard(item) {
                            navController.navigate(Screen.DetailRecipe.createRoute(item.recipe.id))
                        }
                    }
                }
            }
        }
    }
}