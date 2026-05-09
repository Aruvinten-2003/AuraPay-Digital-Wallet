package com.example.aurapayai.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = AuraMint,
    secondary = AuraBlue,
    tertiary = AuraWarning,
    background = AuraInk,
    surface = Color(0xFF1F2A31),
    onPrimary = AuraInk,
    onSecondary = Color.White,
    onTertiary = AuraInk,
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = AuraGreen,
    secondary = AuraBlue,
    tertiary = AuraWarning,
    background = AuraBackground,
    surface = AuraSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = AuraInk,
    onBackground = AuraInk,
    onSurface = AuraInk
)

@Composable
fun AuraPayAITheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
