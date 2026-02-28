package com.meowmate.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.meowmate.util.SettingsManager

private val DarkColorScheme = darkColorScheme(
    primary = CatOrange,
    onPrimary = CatCream,
    secondary = CatPurple,
    onSecondary = CatCream,
    tertiary = CatPink,
    background = DarkBackground,
    surface = DarkSurface,
    onBackground = CatCream,
    onSurface = CatCream
)

private val LightColorScheme = lightColorScheme(
    primary = CatOrange,
    onPrimary = CatCream,
    secondary = CatPurple,
    onSecondary = CatCream,
    tertiary = CatPink,
    background = CatCream,
    surface = Color.White,
    onBackground = CatBrown,
    onSurface = CatBrown
)

@Composable
fun MeowMateTheme(
    settingsManager: SettingsManager? = null,
    content: @Composable () -> Unit
) {
    val darkTheme = if (settingsManager != null) {
        val isDark by settingsManager.isDarkTheme.collectAsState(initial = false)
        isDark
    } else {
        isSystemInDarkTheme()
    }

    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
