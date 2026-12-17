package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = PrimarySage,
    onPrimary = OnPrimaryCream,
    primaryContainer = PrimaryContainerMint,
    onPrimaryContainer = OnPrimaryContainerDeep,
    secondary = SecondaryTerracotta,
    onSecondary = OnSecondaryCream,
    secondaryContainer = SecondaryContainerBlush,
    onSecondaryContainer = OnSecondaryContainerDeep,
    tertiary = TertiaryGold,
    onTertiary = OnTertiaryCream,
    tertiaryContainer = TertiaryContainerGold,
    onTertiaryContainer = OnTertiaryContainerDeep,
    background = BackgroundAlabaster,
    onBackground = OnSurfaceEspresso,
    surface = SurfaceWarm,
    onSurface = OnSurfaceEspresso,
    surfaceVariant = SurfaceContainerLow,
    onSurfaceVariant = OnSurfaceMuted,
    surfaceContainerLowest = SurfaceWarm,
    surfaceContainerLow = SurfaceContainerLow,
    surfaceContainer = SurfaceContainerLow,
    surfaceContainerHigh = SurfaceContainerHigh,
    outline = OutlineSand,
    outlineVariant = OutlineSubtle
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimarySage,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondaryTerracotta,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = DarkTertiaryGold,
    onTertiary = DarkOnTertiary,
    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkOnTertiaryContainer,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceContainerLow,
    onSurfaceVariant = DarkOnSurfaceMuted,
    surfaceContainerLow = DarkSurfaceContainerLow,
    surfaceContainer = DarkSurfaceContainerLow,
    surfaceContainerHigh = DarkSurfaceContainerHigh,
    outline = DarkOutline
)

val BloomShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun BloomRibbonTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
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
        typography = BloomTypography,
        shapes = BloomShapes,
        content = content
    )
}
