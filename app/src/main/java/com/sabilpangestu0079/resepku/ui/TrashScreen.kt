package com.sabilpangestu0079.resepku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sabilpangestu0079.resepku.ui.components.EmptyState
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrashScreen(navController: NavController, viewModel: RecipeViewModel) {
    val trashRecipes by viewModel.trashRecipes.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tempat Sampah 🗑️") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            if (trashRecipes.isEmpty()) {
                EmptyState("Tempat sampah kosong.")
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(trashRecipes) { item ->
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(item.recipe.title, style = MaterialTheme.typography.titleMedium)
                                    Text("Kategori: ${item.recipe.category}", style = MaterialTheme.typography.bodySmall)
                                }
                                Row {
                                    IconButton(onClick = { viewModel.restoreFromTrash(item.recipe) }) {
                                        Icon(Icons.Default.Refresh, contentDescription = "Pulihkan")
                                    }
                                    IconButton(onClick = { viewModel.deletePermanently(item) }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Hapus Permanen", tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}