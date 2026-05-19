package com.sabilpangestu0079.resepku.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavController, viewModel: RecipeViewModel) {
    val isDarkMode by viewModel.isDarkMode.collectAsState()
    val themeColor by viewModel.themeColor.collectAsState()
    val isGridMode by viewModel.isGridMode.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pengaturan ⚙️") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Mode Gelap (Dark Mode)")
                Switch(checked = isDarkMode, onCheckedChange = { viewModel.setDarkMode(it) })
            }

            Divider()

            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Tampilan Kisi (Grid Mode)")
                Switch(checked = isGridMode, onCheckedChange = { viewModel.setGridMode(it) })
            }

            Divider()

            Spacer(modifier = Modifier.height(16.dp))
            Text("Pilihan Warna Tema:", style = MaterialTheme.typography.titleMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = themeColor == "Orange", onClick = { viewModel.setThemeColor("Orange") })
                Text("Jingga / Orange")
                Spacer(modifier = Modifier.width(16.dp))
                RadioButton(selected = themeColor == "Cream", onClick = { viewModel.setThemeColor("Cream") })
                Text("Krem / Soft Cream")
            }
        }
    }
}