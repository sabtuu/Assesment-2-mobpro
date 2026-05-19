package com.sabilpangestu0079.resepku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.sabilpangestu0079.resepku.data.entity.RecipeWithIngredients
import com.sabilpangestu0079.resepku.navigation.Screen
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailRecipeScreen(navController: NavController, viewModel: RecipeViewModel, recipeId: Long) {
    var recipeWithIngredients by remember { mutableStateOf<RecipeWithIngredients?>(null) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(recipeId) {
        recipeWithIngredients = viewModel.getRecipeById(recipeId)
    }

    if (showDeleteDialog && recipeWithIngredients != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Konfirmasi Hapus") },
            text = { Text("Apakah Anda yakin ingin memindahkan resep ini ke keranjang sampah?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.moveToTrash(recipeWithIngredients!!.recipe)
                    showDeleteDialog = false
                    navController.popBackStack()
                }) { Text("Ya, Hapus", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Batal") }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(recipeWithIngredients?.recipe?.title ?: "Detail Resep") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    recipeWithIngredients?.let { item ->
                        IconButton(onClick = {
                            viewModel.toggleFavorite(item.recipe)
                            recipeWithIngredients = item.copy(recipe = item.recipe.copy(isFavorite = !item.recipe.isFavorite))
                        }) {
                            Icon(
                                imageVector = if (item.recipe.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Favorit"
                            )
                        }
                        IconButton(onClick = { navController.navigate(Screen.EditRecipe.createRoute(item.recipe.id)) }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit")
                        }
                        IconButton(onClick = { showDeleteDialog = true }) {
                            Icon(Icons.Default.Delete, contentDescription = "Hapus")
                        }
                    }
                }
            )
        }
    ) { padding ->
        recipeWithIngredients?.let { data ->
            Column(modifier = Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState())) {
                data.recipe.imageUri?.let { uri ->
                    AsyncImage(model = uri, contentDescription = null, modifier = Modifier.fillMaxWidth().height(220.dp), contentScale = ContentScale.Crop)
                }
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = data.recipe.title, style = MaterialTheme.typography.headlineMedium)
                    Text(text = "Kategori: ${data.recipe.category} | Durasi: ${data.recipe.cookingTime} Menit | Tingkat: ${data.recipe.difficulty}", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(text = "Bahan-Bahan:", style = MaterialTheme.typography.titleLarge)
                    data.ingredients.forEach { ing ->
                        Text(text = "- ${ing.ingredientName} (${ing.quantity})", style = MaterialTheme.typography.bodyLarge)
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Text(text = "Langkah Memasak:", style = MaterialTheme.typography.titleLarge)
                    Text(text = data.recipe.steps, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}