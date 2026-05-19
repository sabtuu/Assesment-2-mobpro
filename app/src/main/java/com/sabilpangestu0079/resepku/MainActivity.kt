package com.sabilpangestu0079.resepku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.sabilpangestu0079.resepku.navigation.AppNavGraph
import com.sabilpangestu0079.resepku.viewmodel.RecipeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val navController = rememberNavController()
            val viewModel: RecipeViewModel = viewModel()

            AppNavGraph(navController, viewModel)
        }
    }
}
