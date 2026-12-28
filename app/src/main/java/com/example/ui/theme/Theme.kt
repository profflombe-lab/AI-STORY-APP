package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = AmberSpark,
    onPrimary = Color(0xFF1A120A),
    primaryContainer = AmberContainerDark,
    onPrimaryContainer = Color(0xFFFFDCC2),
    secondary = TealWave,
    onSecondary = Color(0xFF06211F),
    secondaryContainer = TealContainerDark,
    onSecondaryContainer = Color(0xFFB5F2EC),
    tertiary = RoseHeart,
    onTertiary = Color(0xFF280A13),
    tertiaryContainer = RoseContainerDark,
    onTertiaryContainer = Color(0xFFFFD6E0),
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceMuted,
    surfaceContainerLowest = Color(0xFF0A0D12),
    surfaceContainerLow = Color(0xFF12161F),
    surfaceContainer = DarkSurface,
    surfaceContainerHigh = DarkSurfaceVariant,
    surfaceContainerHighest = DarkSurfaceElevated,
    outline = DarkBorder,
    outlineVariant = Color(0xFF232B3D),
    error = CoralAlert,
    onError = Color(0xFF2B0E0A)
)

private val LightColorScheme = lightColorScheme(
    primary = AmberDeep,
    onPrimary = Color.White,
    primaryContainer = AmberContainerLight,
    onPrimaryContainer = Color(0xFF472004),
    secondary = TealDeep,
    onSecondary = Color.White,
    secondaryContainer = TealContainerLight,
    onSecondaryContainer = Color(0xFF083935),
    tertiary = RoseHeart,
    onTertiary = Color.White,
    tertiaryContainer = RoseContainerLight,
    onTertiaryContainer = Color(0xFF4A1021),
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceMuted,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFF6F2EB),
    surfaceContainer = LightSurface,
    surfaceContainerHigh = LightSurfaceVariant,
    surfaceContainerHighest = LightSurfaceElevated,
    outline = LightBorder,
    outlineVariant = Color(0xFFE7DFD2),
    error = CoralAlert,
    onError = Color.White
)

private val TalkDeckShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

val LocalTextScale = staticCompositionLocalOf { TextSizeOption.NORMAL }
val LocalIsDarkTheme = staticCompositionLocalOf { true }

@Composable
fun TalkDeckTheme(
    darkTheme: Boolean = true,
    textSizeOption: TextSizeOption = TextSizeOption.NORMAL,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val typography = buildTalkDeckTypography(textSizeOption.scale)

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = !darkTheme
                controller.isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalTextScale provides textSizeOption,
        LocalIsDarkTheme provides darkTheme
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = TalkDeckShapes,
            content = content
        )
    }
}
