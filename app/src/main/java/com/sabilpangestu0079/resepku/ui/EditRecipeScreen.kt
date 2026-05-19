package com.sabilpangestu0079.resepku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sabilpangestu0079.resepku.navigation.Screen
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditRecipeScreen(navController: NavController, viewModel: RecipeViewModel, recipeId: Long) {
    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Makanan") }
    var cookingTime by remember { mutableStateOf("") }
    var difficulty by remember { mutableStateOf("Mudah") }
    var steps by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<String?>(null) }
    var isFavorite by remember { mutableStateOf(false) }

    val ingredients = remember { mutableStateListOf<Pair<String, String>>() }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(recipeId) {
        viewModel.getRecipeById(recipeId)?.let { data ->
            title = data.recipe.title
            category = data.recipe.category
            cookingTime = data.recipe.cookingTime.toString()
            difficulty = data.recipe.difficulty
            steps = data.recipe.steps
            imageUri = data.recipe.imageUri
            isFavorite = data.recipe.isFavorite
            ingredients.clear()
            ingredients.addAll(data.ingredients.map { Pair(it.ingredientName, it.quantity) })
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Edit Resep") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState())) {
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Nama Resep *") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))

            Text("Kategori:")
            Row {
                listOf("Makanan", "Minuman", "Kue", "Camilan").forEach { cat ->
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(end = 8.dp)) {
                        RadioButton(selected = category == cat, onClick = { category = cat })
                        Text(cat)
                    }
                }
            }

            OutlinedTextField(value = cookingTime, onValueChange = { cookingTime = it }, label = { Text("Waktu Memasak (Menit) *") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))

            Text("Kesulitan:")
            Row {
                listOf("Mudah", "Sedang", "Sulit").forEach { diff ->
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(end = 8.dp)) {
                        RadioButton(selected = difficulty == diff, onClick = { difficulty = diff })
                        Text(diff)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text("Bahan-Bahan *", style = MaterialTheme.typography.titleMedium)
            ingredients.forEachIndexed { index, pair ->
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    OutlinedTextField(value = pair.first, onValueChange = { ingredients[index] = pair.copy(first = it) }, label = { Text("Nama Bahan") }, modifier = Modifier.weight(1f))
                    Spacer(modifier = Modifier.width(4.dp))
                    OutlinedTextField(value = pair.second, onValueChange = { ingredients[index] = pair.copy(second = it) }, label = { Text("Jumlah") }, modifier = Modifier.weight(1f))
                    IconButton(onClick = { if (ingredients.size > 1) ingredients.removeAt(index) }) {
                        Icon(Icons.Default.Delete, contentDescription = null)
                    }
                }
            }
            Button(onClick = { ingredients.add(Pair("", "")) }) { Text("Tambah Bahan") }

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = steps, onValueChange = { steps = it }, label = { Text("Langkah-Langkah Memasak *") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    val timeParsed = cookingTime.toIntOrNull()
                    if (title.isBlank() || cookingTime.isBlank() || steps.isBlank() || timeParsed == null || ingredients.any { it.first.isBlank() || it.second.isBlank() }) {
                        scope.launch { snackbarHostState.showSnackbar("Mohon isi semua data dengan valid!") }
                    } else {
                        viewModel.updateRecipe(recipeId, title, category, timeParsed, difficulty, steps, imageUri, ingredients.toList(), isFavorite)
                        scope.launch {
                            snackbarHostState.showSnackbar("Resep berhasil di-update!")
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Home.route) { inclusive = true }
                            }
                        }
                    }
                }
            ) { Text("Perbarui Resep") }
        }
    }
}