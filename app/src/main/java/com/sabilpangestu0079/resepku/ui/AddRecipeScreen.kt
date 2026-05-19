package com.sabilpangestu0079.resepku.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.sabilpangestu0079.resepku.data.RecipeEntity
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel

@Composable
fun AddRecipeScreen(
    navController: NavController,
    viewModel: RecipeViewModel
) {
    val context = LocalContext.current

    var title by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var ingredients by remember { mutableStateOf("") }
    var steps by remember { mutableStateOf("") }

    var isFormSubmitted by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Nama Resep") },
            isError = isFormSubmitted && title.isBlank(),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Kategori") },
            isError = isFormSubmitted && category.isBlank(),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = ingredients,
            onValueChange = { ingredients = it },
            label = { Text("Bahan") },
            isError = isFormSubmitted && ingredients.isBlank(),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = steps,
            onValueChange = { steps = it },
            label = { Text("Langkah") },
            isError = isFormSubmitted && steps.isBlank(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                isFormSubmitted = true

                if (title.isNotBlank() && category.isNotBlank() && ingredients.isNotBlank() && steps.isNotBlank()) {

                    viewModel.insertRecipe(
                        RecipeEntity(
                            id = 0, 
                            title = title,
                            category = category,
                            ingredients = ingredients,
                            steps = steps
                        )
                    )

                    Toast.makeText(context, "Resep berhasil disimpan!", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                } else {
                    Toast.makeText(context, "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan Resep")
        }
    }
}
