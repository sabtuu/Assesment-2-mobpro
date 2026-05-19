package com.sabilpangestu0079.resepku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sabilpangestu0079.resepku.navigation.Screen
import com.sabilpangestu0079.resepku.ui.components.EmptyState
import com.sabilpangestu0079.resepku.ui.components.RecipeCard
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: RecipeViewModel) {
    val recipes by viewModel.filteredRecipes.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val isGridMode by viewModel.isGridMode.collectAsState()

    val categories = listOf("Semua", "Makanan", "Minuman", "Kue", "Camilan")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ResepKu 🥣") },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.Favorite.route) }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favorit")
                    }
                    IconButton(onClick = { navController.navigate(Screen.Trash.route) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Sampah")
                    }
                    IconButton(onClick = { navController.navigate(Screen.Settings.route) }) {
                        Icon(Icons.Default.Settings, contentDescription = "Pengaturan")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Screen.AddRecipe.route) }) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Resep")
            }
        }
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues).padding(16.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.searchQuery.value = it },
                label = { Text("Cari Resep...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            ScrollableTabRow(selectedTabIndex = categories.indexOf(selectedCategory)) {
                categories.forEach { cat ->
                    Tab(
                        selected = selectedCategory == cat,
                        onClick = { viewModel.selectedCategory.value = cat },
                        text = { Text(cat) }
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))

            if (recipes.isEmpty()) {
                EmptyState("Resep tidak ditemukan atau masih kosong.")
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(if (isGridMode) 2 else 1),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(recipes) { item ->
                        RecipeCard(item) {
                            navController.navigate(Screen.DetailRecipe.createRoute(item.recipe.id))
                        }
                    }
                }
            }
        }
    }
}