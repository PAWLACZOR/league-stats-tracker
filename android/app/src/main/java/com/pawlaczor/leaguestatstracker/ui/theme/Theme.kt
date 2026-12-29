package com.pawlaczor.leaguestatstracker.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = HextechGold,
    onPrimary = HextechNavyDark,
    primaryContainer = HextechGoldDark,
    onPrimaryContainer = HextechGoldBright,
    secondary = HextechCyan,
    onSecondary = HextechNavyDark,
    background = HextechNavyDark,
    onBackground = HextechGoldBright,
    surface = HextechNavySurface,
    onSurface = HextechGoldBright,
    surfaceVariant = HextechNavySurfaceVariant,
    onSurfaceVariant = Color(0xFFA3B4CC),
    outline = HextechOutline,
    error = LossRed,
    onError = Color.White,
)

private val LightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF3E7CE),
    onPrimaryContainer = Color(0xFF362506),
    secondary = LightSecondary,
    onSecondary = Color.White,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = Color(0xFFC5D2E3),
    error = Color(0xFFC62839),
    onError = Color.White,
)

@Composable
fun LeagueStatsTrackerTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
