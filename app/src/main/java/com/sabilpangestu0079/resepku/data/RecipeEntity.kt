package com.sabilpangestu0079.resepku.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val category: String,
    val ingredients: String,
    val steps: String,
    val imageUri: String = ""
)
