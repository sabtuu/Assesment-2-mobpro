package com.sabilpangestu0079.resepku.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String,
    val cookingTime: Int, // dalam menit
    val difficulty: String, // Mudah, Sedang, Sulit
    val steps: String, // Gabungan langkah yang dipisah separator (misal Newline)
    val imageUri: String?,
    val isFavorite: Boolean = false,
    val isDeleted: Boolean = false,
    val deletedAt: Long? = null
)