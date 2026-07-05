package com.example.ui.theme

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

// -------------------------------------------------------------
// 1. ROYAL CRIMSON THEME (Default)
// -------------------------------------------------------------
private val RoyalCrimsonLight = lightColorScheme(
    primary = Color(0xFF570000), // Deep Crimson
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF800000),
    onPrimaryContainer = Color(0xFFFF8371),
    secondary = Color(0xFF705D00), // Marigold / Gold
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFCD400),
    onSecondaryContainer = Color(0xFF4B3E00),
    background = Color(0xFFFEFCCF), // Warm Ivory
    onBackground = Color(0xFF1D1D03),
    surface = Color(0xFFFEFCCF),
    onSurface = Color(0xFF1D1D03),
    surfaceVariant = Color(0xFFE6E5B9),
    onSurfaceVariant = Color(0xFF5A413D)
)

private val RoyalCrimsonDark = darkColorScheme(
    primary = Color(0xFFB22B1D),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF570000),
    onPrimaryContainer = Color(0xFFFFDAD4),
    secondary = Color(0xFFE9C400),
    onSecondary = Color(0xFF3A3000),
    secondaryContainer = Color(0xFF544600),
    onSecondaryContainer = Color(0xFFFFE16D),
    background = Color(0xFF1C1C02),
    onBackground = Color(0xFFFEFCCF),
    surface = Color(0xFF1C1C02),
    onSurface = Color(0xFFFEFCCF)
)

// -------------------------------------------------------------
// 2. SAFFRON ORANGE THEME
// -------------------------------------------------------------
private val SaffronOrangeLight = lightColorScheme(
    primary = Color(0xFFD84315), // Deep Saffron Orange
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFFF8A50),
    onPrimaryContainer = Color(0xFFFFF3E0),
    secondary = Color(0xFFF57C00), // Amber-Orange Accent
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFFD54F), // Golden Marigold Yellow
    onSecondaryContainer = Color(0xFF3E2723),
    background = Color(0xFFFFFDE7), // Custard Cream Warm Background
    onBackground = Color(0xFF261D12),
    surface = Color(0xFFFFFDE7),
    onSurface = Color(0xFF261D12),
    surfaceVariant = Color(0xFFFFF9C4),
    onSurfaceVariant = Color(0xFF4E342E)
)

private val SaffronOrangeDark = darkColorScheme(
    primary = Color(0xFFFF8A50),
    onPrimary = Color(0xFF3E2723),
    primaryContainer = Color(0xFFD84315),
    onPrimaryContainer = Color(0xFFFFD180),
    secondary = Color(0xFFFFD54F),
    onSecondary = Color(0xFF261D12),
    secondaryContainer = Color(0xFF5D4037),
    onSecondaryContainer = Color(0xFFFFE082),
    background = Color(0xFF1A120B),
    onBackground = Color(0xFFFFFDE7),
    surface = Color(0xFF1A120B),
    onSurface = Color(0xFFFFFDE7)
)

// -------------------------------------------------------------
// 3. MEWAR EMERALD THEME
// -------------------------------------------------------------
private val MewarEmeraldLight = lightColorScheme(
    primary = Color(0xFF0F5244), // Mewar Emerald Green
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF116F5D),
    onPrimaryContainer = Color(0xFFE8F8F5),
    secondary = Color(0xFF997300), // Palace Gold
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF1C40F), // Shiny Saffron Gold
    onSecondaryContainer = Color(0xFF2C3E50),
    background = Color(0xFFF4F6F6), // Diamond Pearl White
    onBackground = Color(0xFF1A252C),
    surface = Color(0xFFF4F6F6),
    onSurface = Color(0xFF1A252C),
    surfaceVariant = Color(0xFFE2E4E4),
    onSurfaceVariant = Color(0xFF2E4053)
)

private val MewarEmeraldDark = darkColorScheme(
    primary = Color(0xFF48C9B0),
    onPrimary = Color(0xFF114F44),
    primaryContainer = Color(0xFF0F5244),
    onPrimaryContainer = Color(0xFFD1F2EB),
    secondary = Color(0xFFF4D03F),
    onSecondary = Color(0xFF1A252C),
    secondaryContainer = Color(0xFF1A4A3E),
    onSecondaryContainer = Color(0xFFFCF3CF),
    background = Color(0xFF111A1E),
    onBackground = Color(0xFFF4F6F6),
    surface = Color(0xFF111A1E),
    onSurface = Color(0xFFF4F6F6)
)

// -------------------------------------------------------------
// 4. LOTUS PINK THEME
// -------------------------------------------------------------
private val LotusPinkLight = lightColorScheme(
    primary = Color(0xFFC2185B), // Festive Lotus Pink
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFD81B60),
    onPrimaryContainer = Color(0xFFFCE4EC),
    secondary = Color(0xFF880E4F), // Velvet Pink
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFFF80AB), // Accent Soft Pink
    onSecondaryContainer = Color(0xFF4A148C),
    background = Color(0xFFFFF0F5), // Lavender Blush/Soft Rose
    onBackground = Color(0xFF2D001F),
    surface = Color(0xFFFFF0F5),
    onSurface = Color(0xFF2D001F),
    surfaceVariant = Color(0xFFF8BBD0),
    onSurfaceVariant = Color(0xFF4A1235)
)

private val LotusPinkDark = darkColorScheme(
    primary = Color(0xFFFF4081),
    onPrimary = Color(0xFF4A002F),
    primaryContainer = Color(0xFFC2185B),
    onPrimaryContainer = Color(0xFFFCE4EC),
    secondary = Color(0xFFFF80AB),
    onSecondary = Color(0xFF4A002F),
    secondaryContainer = Color(0xFF880E4F),
    onSecondaryContainer = Color(0xFFFFD54F),
    background = Color(0xFF2A081C),
    onBackground = Color(0xFFFFF0F5),
    surface = Color(0xFF2A081C),
    onSurface = Color(0xFFFFF0F5)
)

@Composable
fun VivahSyncTheme(
    themeName: String = "Royal Crimson",
    fontName: String = "Serif",
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when (themeName) {
        "Saffron Orange" -> if (darkTheme) SaffronOrangeDark else SaffronOrangeLight
        "Mewar Emerald" -> if (darkTheme) MewarEmeraldDark else MewarEmeraldLight
        "Lotus Pink" -> if (darkTheme) LotusPinkDark else LotusPinkLight
        else -> if (darkTheme) RoyalCrimsonDark else RoyalCrimsonLight // Default "Royal Crimson"
    }

    val typography = getTypography(fontName)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = typography,
        content = content
    )
}
