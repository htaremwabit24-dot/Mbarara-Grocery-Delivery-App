package com.example.mbararagrocerydeliveryapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = GroceryGreenPrimary,
    onPrimary = Color.White,
    primaryContainer = GroceryGreenContainer,
    onPrimaryContainer = GroceryGreenOnContainer,
    secondary = GroceryGreenSecondary,
    secondaryContainer = GroceryGreenContainer,
    onSecondaryContainer = GroceryGreenOnContainer,
    tertiary = GroceryGreenTertiary,
    background = GroceryBackgroundLight
)

@Composable
fun MbararaGroceryTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}
