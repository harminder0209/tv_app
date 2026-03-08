package com.iptvapp.tv.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.darkColorScheme

val DarkBackground = Color(0xFF141414)
val SurfaceColor = Color(0xFF1F1F1F)
val CardColor = Color(0xFF2A2A2A)
val AccentRed = Color(0xFFE50914)
val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFFB3B3B3)
val InputBackground = Color(0xFF333333)
val InputBorder = Color(0xFF555555)
val InputBorderFocused = Color(0xFFE50914)

private val TvDarkColorScheme = darkColorScheme(
    primary = AccentRed,
    onPrimary = Color.White,
    surface = SurfaceColor,
    onSurface = TextPrimary,
    background = DarkBackground,
    onBackground = TextPrimary,
)

@Composable
fun IptvAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TvDarkColorScheme,
        content = content
    )
}
