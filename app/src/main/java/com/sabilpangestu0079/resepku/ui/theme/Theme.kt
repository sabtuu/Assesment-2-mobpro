package com.sabilpangestu0079.resepku.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = OrangePrimary,
    background = DarkGrey,
    surface = Color(0xFF1E1E1E),
    error = SoftRed
)

private val LightColorScheme = lightColorScheme(
    primary = OrangePrimary,
    background = Color(0xFFFDFBF7),
    surface = Color.White,
    error = SoftRed
)

@Composable
fun ResepKuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    themeColor: String = "Orange",
    content: @Composable () -> Unit
) {
    val baseScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val customizedScheme = if (!darkTheme && themeColor == "Cream") {
        baseScheme.copy(background = CreamBackground, surface = Color(0xFFFFFEEA))
    } else {
        baseScheme
    }

    MaterialTheme(
        colorScheme = customizedScheme,
        content = content
    )
}