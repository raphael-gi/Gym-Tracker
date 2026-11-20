package com.kenji.gym.tracker.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    inversePrimary = inversePrimaryLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    surfaceTint = surfaceTintLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    surfaceBright = surfaceBrightLight,
    surfaceDim = surfaceDimLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val DarkColorScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    inversePrimary = inversePrimaryDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    surfaceTint = surfaceTintDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    surfaceBright = surfaceBrightDark,
    surfaceDim = surfaceDimDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

@Composable
fun GymTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = getTypography(),
        content = content
    )
}

@get:Composable
val ColorScheme.chestContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFF4A332F) else Color(0xFFF5E3DF)

@get:Composable
val ColorScheme.chestOnContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFF2DDD8) else Color(0xFF4A2620)

@get:Composable
val ColorScheme.chestAccent: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFE0B3A9) else Color(0xFF9A5A4E)

@get:Composable
val ColorScheme.backContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFF2E3A4A) else Color(0xFFE1E8F2)

@get:Composable
val ColorScheme.backOnContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFDCE4F0) else Color(0xFF1F3047)

@get:Composable
val ColorScheme.backAccent: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFA9BCD6) else Color(0xFF4F6A8E)

@get:Composable
val ColorScheme.legsContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFF313D2B) else Color(0xFFE2EBDA)

@get:Composable
val ColorScheme.legsOnContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFDDE8D4) else Color(0xFF23331B)

@get:Composable
val ColorScheme.legsAccent: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFB0C69F) else Color(0xFF5A7449)

@get:Composable
val ColorScheme.shouldersContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFF463C29) else Color(0xFFF1E9D8)

@get:Composable
val ColorScheme.shouldersOnContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFEFE5D1) else Color(0xFF3A2E14)

@get:Composable
val ColorScheme.shouldersAccent: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFD2Be8E) else Color(0xFF85703F)

@get:Composable
val ColorScheme.armsContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFF3A3348) else Color(0xFFE8E3F1)

@get:Composable
val ColorScheme.armsOnContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFE6DFF0) else Color(0xFF2F2546)

@get:Composable
val ColorScheme.armsAccent: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFC2B5DD) else Color(0xFF6E5F92)

@get:Composable
val ColorScheme.coreContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFF46303D) else Color(0xFFF1E2E9)

@get:Composable
val ColorScheme.coreOnContainer: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFF0DDE6) else Color(0xFF43263A)

@get:Composable
val ColorScheme.coreAccent: Color
    get() = if (isSystemInDarkTheme()) Color(0xFFD7AEC4) else Color(0xFF8C5C78)
