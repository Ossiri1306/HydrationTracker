package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkWaterColorScheme = darkColorScheme(
  primary = CyanWaterPrimary,
  secondary = SeaBlueSecondary,
  tertiary = TurquoiseAccent,
  background = DarkWaterBackground,
  surface = DarkWaterSurface,
  surfaceVariant = DarkWaterSurfaceVariant,
  onPrimary = OnCyanWaterPrimary,
  onBackground = OnDarkWaterBackground,
  onSurface = OnDarkWaterSurface,
  onSurfaceVariant = AquaTextSecondary,
  error = ErrorRed,
  outline = AquaTextSecondary
)

@Composable
fun DarkWaterTheme(
  content: @Composable () -> Unit
) {
  MaterialTheme(
    colorScheme = DarkWaterColorScheme,
    typography = Typography,
    content = content
  )
}

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = true,
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  // Always use the customized Dark Water Theme for this application
  DarkWaterTheme(content = content)
}

