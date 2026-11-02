
package com.example.bouwtje_lopen.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

private val FieldLightColorScheme = lightColorScheme(

    primary = FieldColors.Primary,
    onPrimary = FieldColors.OnPrimary,

    secondary = Color(0xFF465967),
    onSecondary = Color.White,

    background = FieldColors.BackgroundLight,
    onBackground = FieldColors.TextPrimaryLight,

    surface = FieldColors.SurfaceLight,
    onSurface = FieldColors.TextPrimaryLight,

    surfaceVariant = FieldColors.SurfaceVariantLight,
    onSurfaceVariant = FieldColors.TextSecondaryLight,

    outline = FieldColors.BorderLight,

    error = FieldColors.Error,
    onError = FieldColors.OnError
)

private val FieldDarkColorScheme = darkColorScheme(

    primary = FieldColors.Primary,
    onPrimary = FieldColors.OnPrimary,

    secondary = Color(0xFFB7C9D5),
    onSecondary = FieldColors.BackgroundDark,

    background = FieldColors.BackgroundDark,
    onBackground = FieldColors.TextPrimaryDark,

    surface = FieldColors.SurfaceDark,
    onSurface = FieldColors.TextPrimaryDark,

    surfaceVariant = FieldColors.SurfaceVariantDark,
    onSurfaceVariant = FieldColors.TextSecondaryDark,

    outline = FieldColors.BorderDark,

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

private val FieldShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(20.dp)
)

@Composable
fun FieldTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme = if (darkTheme) {
        FieldDarkColorScheme
    } else {
        FieldLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = FieldTypography,
        shapes = FieldShapes,
        content = content
    )
}
