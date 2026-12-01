package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        loadSavedAppColorThemePreset(context)
    }

    val colorScheme = if (isLightThemeMode) {
        lightColorScheme(
            primary = PrimaryAccent,
            onPrimary = Color.White,
            primaryContainer = PrimaryAccentSoft,
            onPrimaryContainer = PrimaryAccentDark,
            secondary = Cyan500,
            onSecondary = Color.White,
            secondaryContainer = Cyan950,
            onSecondaryContainer = Cyan300,
            tertiary = Indigo500,
            onTertiary = Color.White,
            background = Slate950,
            onBackground = Slate100,
            surface = Slate900,
            onSurface = Slate100,
            surfaceVariant = Slate800,
            onSurfaceVariant = Slate300,
            outline = BankingHairline,
            error = Rose600,
            onError = Color.White
        )
    } else {
        darkColorScheme(
            primary = PrimaryAccent,
            onPrimary = Color.White,
            primaryContainer = PrimaryAccentSoft,
            onPrimaryContainer = Gold300,
            secondary = Cyan400,
            onSecondary = Slate950,
            secondaryContainer = Cyan950,
            onSecondaryContainer = Cyan300,
            tertiary = Indigo400,
            onTertiary = Slate950,
            background = Slate950,
            onBackground = Slate100,
            surface = Slate900,
            onSurface = Slate100,
            surfaceVariant = Slate800,
            onSurfaceVariant = Slate300,
            outline = BankingHairline,
            error = Rose500,
            onError = Color.White
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography
    ) {
        ProvideTextStyle(
            value = TextStyle(
                fontFamily = CairoFontFamily,
                fontFeatureSettings = "tnum"
            ),
            content = content
        )
    }
}
