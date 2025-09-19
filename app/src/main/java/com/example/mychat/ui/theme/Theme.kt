package com.example.mychat.ui.theme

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
    primary = DeepNavyDark,
    secondary = CharcoalDark,
    tertiary = BurgundyDark,
    background = Color(0xFF1A1A1A),        // Deep charcoal background
    surface = Color(0xFF2A2A2A),           // Slightly lighter surface
    surfaceVariant = Color(0xFF3A3A3A),    // Even lighter for cards
    onPrimary = Color(0xFFE8E8E8),         // Light gray on primary
    onSecondary = Color(0xFFE8E8E8),       // Light gray on secondary
    onTertiary = Color(0xFFE8E8E8),        // Light gray on tertiary
    onBackground = Color(0xFFE8E8E8),      // Light gray text
    onSurface = Color(0xFFE8E8E8),         // Light gray on surface
    onSurfaceVariant = Color(0xFFB8B8B8),  // Muted text on surface variant
    primaryContainer = Color(0xFF1A2A4A),  // Primary container
    onPrimaryContainer = Color(0xFFE8E8E8), // Text on primary container
    secondaryContainer = Color(0xFF2A2A2A), // Secondary container
    onSecondaryContainer = Color(0xFFE8E8E8) // Text on secondary container
)

private val LightColorScheme = lightColorScheme(
    primary = DeepNavy40,
    secondary = Charcoal40,
    tertiary = Burgundy40,
    background = Color(0xFFF5F5F5),        // Light gray background
    surface = Color(0xFFFFFFFF),           // Pure white surface
    surfaceVariant = Color(0xFFE8E8E8),    // Very light gray tint
    onPrimary = Color(0xFFFFFFFF),         // White on primary
    onSecondary = Color(0xFFFFFFFF),       // White on secondary
    onTertiary = Color(0xFFFFFFFF),        // White on tertiary
    onBackground = Color(0xFF2A2A2A),      // Dark charcoal text
    onSurface = Color(0xFF2A2A2A),         // Dark charcoal on surface
    onSurfaceVariant = Color(0xFF4A4A4A),  // Muted charcoal text
    primaryContainer = Color(0xFF4A5A7B),  // Light navy container
    onPrimaryContainer = Color(0xFFE8E8E8), // Light text on primary container
    secondaryContainer = Color(0xFF6B6B6B), // Light charcoal container
    onSecondaryContainer = Color(0xFFE8E8E8), // Light text on secondary container
    error = Color(0xFF8B4A5A),             // Burgundy for errors
    onError = Color(0xFFFFFFFF),           // White on error
    errorContainer = Color(0xFFFFE8E8),    // Light burgundy error container
    onErrorContainer = Color(0xFF5A2A3A)   // Dark burgundy on error container
)

@Composable
fun MyChatTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disabled to use our custom colors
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