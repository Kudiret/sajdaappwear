package com.example.sajdaappwear.presentation.theme

import androidx.compose.ui.graphics.Color
import androidx.wear.compose.material.Colors
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Islamic Modern palette: Deep Green / Gold on Pure Black (OLED)
private val PrimaryGreen = Color(0xFF0D7377)      // Emerald / Teal
private val PrimaryVariant = Color(0xFF095456)
private val SecondaryGold = Color(0xFFD4A84B)      // Gold / Amber accent
private val SecondaryVariant = Color(0xFFB8923D)
private val BackgroundBlack = Color(0xFF000000)     // Pure black for OLED
private val SurfaceDark = Color(0xFF0D1117)
private val OnPrimary = Color(0xFF000000)
private val OnSecondary = Color(0xFF000000)
private val OnBackground = Color(0xFFE6EDF3)
private val OnSurface = Color(0xFFE6EDF3)
private val Outline = Color(0xFF30363D)

private val SajdaColors = Colors(
    primary = PrimaryGreen,
    primaryVariant = PrimaryVariant,
    secondary = SecondaryGold,
    secondaryVariant = SecondaryVariant,
    background = BackgroundBlack,
    surface = SurfaceDark,
    onPrimary = OnPrimary,
    onSecondary = OnSecondary,
    onBackground = OnBackground,
    onSurface = OnSurface,
    onSurfaceVariant = OnSurface.copy(alpha = 0.8f),
    error = Color(0xFFCF6679),
    onError = Color(0xFF000000)
)

private val SajdaTypography = Typography(
    display1 = TextStyle(
        fontWeight = FontWeight.Light,
        fontSize = 34.sp
    ),
    display2 = TextStyle(
        fontWeight = FontWeight.Light,
        fontSize = 45.sp
    ),
    display3 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 56.sp
    ),
    title1 = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 24.sp
    ),
    title2 = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp
    ),
    title3 = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp
    ),
    body1 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    body2 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp
    ),
    button = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    ),
    caption1 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp
    ),
    caption2 = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp
    )
)

@Composable
fun SajdaAppWearTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colors = SajdaColors,
        typography = SajdaTypography,
        content = content
    )
}
