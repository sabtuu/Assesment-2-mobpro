package com.sabilpangestu0079.resepku.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings_pref")

class SettingsDataStore(private val context: Context) {

    companion object {
        val DARK_MODE_KEY = booleanPreferencesKey("dark_mode")
        val THEME_COLOR_KEY = stringPreferencesKey("theme_color")
        val GRID_MODE_KEY = booleanPreferencesKey("grid_mode")
    }

    val isDarkMode: Flow<Boolean> = context.dataStore.data.map { it[DARK_MODE_KEY] ?: false }
    val themeColor: Flow<String> = context.dataStore.data.map { it[THEME_COLOR_KEY] ?: "Orange" }
    val isGridMode: Flow<Boolean> = context.dataStore.data.map { it[GRID_MODE_KEY] ?: true }

    suspend fun saveDarkMode(enabled: Boolean) {
        context.dataStore.edit { it[DARK_MODE_KEY] = enabled }
    }

    suspend fun saveThemeColor(color: String) {
        context.dataStore.edit { it[THEME_COLOR_KEY] = color }
    }

    suspend fun saveGridMode(isGrid: Boolean) {
        context.dataStore.edit { it[GRID_MODE_KEY] = isGrid }
    }
}