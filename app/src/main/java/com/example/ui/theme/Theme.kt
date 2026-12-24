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

private val DarkColorScheme = darkColorScheme(
    primary = TealPrimaryDark,
    onPrimary = TealOnPrimaryDark,
    primaryContainer = TealPrimaryContainerDark,
    onPrimaryContainer = TealOnPrimaryContainerDark,
    secondary = CobaltSecondaryDark,
    onSecondary = CobaltOnSecondaryDark,
    secondaryContainer = CobaltSecondaryContainerDark,
    onSecondaryContainer = CobaltOnSecondaryContainerDark,
    tertiary = AmberTertiaryDark,
    onTertiary = AmberOnTertiaryDark,
    tertiaryContainer = AmberTertiaryContainerDark,
    onTertiaryContainer = AmberOnTertiaryContainerDark,
    background = LabBackgroundDark,
    onBackground = LabOnBackgroundDark,
    surface = LabSurfaceDark,
    onSurface = LabOnSurfaceDark,
    surfaceVariant = LabSurfaceVariantDark,
    onSurfaceVariant = LabOnSurfaceVariantDark,
    outline = LabOutlineDark,
    outlineVariant = LabOutlineVariantDark,
    error = PathogenRedDark,
    errorContainer = PathogenRedContainerDark
)

private val LightColorScheme = lightColorScheme(
    primary = TealPrimaryLight,
    onPrimary = TealOnPrimaryLight,
    primaryContainer = TealPrimaryContainerLight,
    onPrimaryContainer = TealOnPrimaryContainerLight,
    secondary = CobaltSecondaryLight,
    onSecondary = CobaltOnSecondaryLight,
    secondaryContainer = CobaltSecondaryContainerLight,
    onSecondaryContainer = CobaltOnSecondaryContainerLight,
    tertiary = AmberTertiaryLight,
    onTertiary = AmberOnTertiaryLight,
    tertiaryContainer = AmberTertiaryContainerLight,
    onTertiaryContainer = AmberOnTertiaryContainerLight,
    background = LabBackgroundLight,
    onBackground = LabOnBackgroundLight,
    surface = LabSurfaceLight,
    onSurface = LabOnSurfaceLight,
    surfaceVariant = LabSurfaceVariantLight,
    onSurfaceVariant = LabOnSurfaceVariantLight,
    outline = LabOutlineLight,
    outlineVariant = LabOutlineVariantLight,
    error = PathogenRedLight,
    errorContainer = PathogenRedContainerLight
)

val LabShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MicrobiologyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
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
        typography = Typography,
        shapes = LabShapes,
        content = content
    )
}
