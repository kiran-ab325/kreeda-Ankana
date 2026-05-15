package com.kreedaankana.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = ElectricLime,
    secondary = MutedGreen,
    tertiary = FieldLine,
    background = Charcoal,
    surface = Panel,
    surfaceVariant = PanelAlt,
    error = WarningCrimson,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onBackground = FieldLine,
    onSurface = FieldLine,
    onSurfaceVariant = MutedText,
    outline = Outline,
    outlineVariant = PanelHigh
)

@Composable
fun KreedaAnkanaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography = KreedaTypography,
        content = content
    )
}
