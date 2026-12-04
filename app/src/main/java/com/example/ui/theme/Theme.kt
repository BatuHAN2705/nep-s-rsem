package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
  primary = WarmOrange,
  onPrimary = Color.White,
  primaryContainer = WarmOrangeContainer,
  onPrimaryContainer = OnWarmOrangeContainer,
  secondary = DarkGreen,
  onSecondary = Color.White,
  secondaryContainer = DarkGreenContainer,
  onSecondaryContainer = OnDarkGreenContainer,
  background = CreamyBackground,
  onBackground = TextPrimary,
  surface = CreamySurface,
  onSurface = TextPrimary,
  surfaceVariant = CreamySurfaceVariant,
  onSurfaceVariant = TextSecondary,
  outline = OutlineColor,
  outlineVariant = OutlineVariantColor
)

private val DarkColorScheme = darkColorScheme(
  primary = WarmOrangeLight,
  onPrimary = Color(0xFF451100),
  primaryContainer = WarmOrangeDark,
  onPrimaryContainer = Color(0xFFFFDBCD),
  secondary = DarkGreenLight,
  onSecondary = Color.White,
  secondaryContainer = Color(0xFF13381E),
  onSecondaryContainer = Color(0xFFC7E8CE),
  background = Color(0xFF191614),
  onBackground = Color(0xFFEDE5DF),
  surface = Color(0xFF221E1B),
  onSurface = Color(0xFFEDE5DF),
  surfaceVariant = Color(0xFF2E2925),
  onSurfaceVariant = Color(0xFFCFC4BA),
  outline = Color(0xFF47413B)
)

val AppShapes = Shapes(
  extraSmall = RoundedCornerShape(8.dp),
  small = RoundedCornerShape(12.dp),
  medium = RoundedCornerShape(18.dp),
  large = RoundedCornerShape(24.dp),
  extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(
    colorScheme = colorScheme,
    typography = Typography,
    shapes = AppShapes,
    content = content
  )
}
