package com.varuna.rustify.ui.theme

import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Shapes
import androidx.compose.ui.graphics.compositeOver
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import com.varuna.rustify.ui.AppPlatform
import com.varuna.rustify.ui.LocalAppPlatform
import com.varuna.rustify.ui.LocalAppServices

@Composable
fun RustifyTheme(
    content: @Composable () -> Unit
) {
    val prefs = LocalAppPlatform.current.prefs()
    val services = LocalAppServices.current
    remember(prefs) { Look.load(prefs, services.systemAccent()) }
    val accent = AccentColor
    val background = AppBackground
    val colorScheme = remember(accent, background, Look.theme) {
        darkColorScheme(
            primary = accent,
            secondary = accent,
            tertiary = accent,
            background = background,
            surface = DarkSurface.copy(alpha = 0.72f),
            surfaceVariant = DarkSurfaceVariant.copy(alpha = 0.66f),
            onPrimary = OnAccent,
            onSecondary = OnAccent,
            onTertiary = OnAccent,
            onBackground = LightText,
            onSurface = LightText,
            onSurfaceVariant = SecondaryText,
            // A chosen chip and the empty part of a slider.
            secondaryContainer = accent.copy(alpha = 0.32f).compositeOver(background),
            onSecondaryContainer = LightText,
            // Menus, sheets and dialogs.
            surfaceContainerLow = tone(0x1E).copy(alpha = 0.78f),
            surfaceContainer = DarkSurface.copy(alpha = 0.82f),
            surfaceContainerHigh = tone(0x23).copy(alpha = 0.88f),
            surfaceContainerHighest = tone(0x2E).copy(alpha = 0.92f),
            outline = Color.White.copy(alpha = 0.22f),
            outlineVariant = Color.White.copy(alpha = 0.12f),
        )
    }

    val real = LocalDensity.current
    val scaled = if (Look.size == 100 || LocalAppPlatform.current.kind != AppPlatform.Kind.DESKTOP) real
        else remember(real, Look.size) { Density(real.density * Look.size / 100f, real.fontScale) }
    CompositionLocalProvider(
        LocalDensity provides scaled,
        // No default-browser blue anywhere: text selection is silver on doff black glass.
        LocalTextSelectionColors provides TextSelectionColors(
            handleColor = accent,
            backgroundColor = accent.copy(alpha = 0.32f),
        ),
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = SHAPES,
            content = content
        )
    }
}

/** Menus and text fields, chips, and then the larger ones. */
private val SHAPES = Shapes(
    extraSmall = RoundedCornerShape(16.dp),
    small = RoundedCornerShape(50),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp),
)
