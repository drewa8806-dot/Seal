package com.junkfood.seal.ui.theme

import android.os.Build
import android.view.WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.style.LineBreak
import androidx.compose.ui.text.style.TextDirection
import com.google.android.material.color.MaterialColors
import com.junkfood.seal.ui.common.LocalFixedColorRoles

fun Color.applyOpacity(enabled: Boolean): Color {
    return if (enabled) this else this.copy(alpha = 0.62f)
}

@Composable
@ReadOnlyComposable
fun Color.harmonizeWith(other: Color) =
    Color(MaterialColors.harmonize(this.toArgb(), other.toArgb()))

@Composable
@ReadOnlyComposable
fun Color.harmonizeWithPrimary(): Color =
    this.harmonizeWith(other = MaterialTheme.colorScheme.primary)

/**
 * Laqta Design System tokens — deep slate ground (#0D1117), warm amber accent (#F59E0B) and
 * emerald (#10B981) for healthy / completed transfers.
 */
object LaqtaColors {
    val Amber = Color(0xFFF59E0B)
    val Emerald = Color(0xFF10B981)
    val Coral = Color(0xFFEF4444)
    val CoralTextDark = Color(0xFFFF8982)
    val SlateInk = Color(0xFF0D1117)
    val OutlineDark = Color(0xFF30363D)
    val OnSurfaceDark = Color(0xFFEEF0F9)
    val OnSurfaceVariantDark = Color(0xFFA8ABB4)
}

/** Dark-first token map from the Stitch design system. */
val LaqtaDarkColorScheme =
    darkColorScheme(
        primary = Color(0xFFF59E0B),
        onPrimary = Color(0xFF0D1117),
        primaryContainer = Color(0xFF472A00),
        onPrimaryContainer = Color(0xFFFFDDB8),
        secondary = Color(0xFF10B981),
        onSecondary = Color(0xFF002113),
        secondaryContainer = Color(0xFF003824),
        onSecondaryContainer = Color(0xFF6FFBBE),
        tertiary = Color(0xFF6FFBBE),
        onTertiary = Color(0xFF0D1117),
        tertiaryContainer = Color(0xFF28303D),
        onTertiaryContainer = Color(0xFFEEF0F9),
        error = Color(0xFFEF4444),
        onError = Color(0xFF0D1117),
        errorContainer = Color(0xFF410004),
        onErrorContainer = Color(0xFFFFDAD7),
        surface = Color(0xFF0D1117),
        onSurface = Color(0xFFEEF0F9),
        surfaceVariant = Color(0xFF1E242E),
        onSurfaceVariant = Color(0xFFA8ABB4),
        surfaceContainerLowest = Color(0xFF0B0F14),
        surfaceContainerLow = Color(0xFF12171E),
        surfaceContainer = Color(0xFF161B22),
        surfaceContainerHigh = Color(0xFF1E242E),
        surfaceContainerHighest = Color(0xFF28303D),
        outline = Color(0xFF8D9199),
        outlineVariant = Color(0xFF30363D),
        scrim = Color(0xFF000000),
        background = Color(0xFF0D1117),
        onBackground = Color(0xFFEEF0F9),
    )

/** Light counterpart tuned for daylight legibility while keeping the amber identity. */
val LaqtaLightColorScheme =
    lightColorScheme(
        primary = Color(0xFFD97706),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFFFDDB8),
        onPrimaryContainer = Color(0xFF472A00),
        secondary = Color(0xFF0A7F5A),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFBDF5DA),
        onSecondaryContainer = Color(0xFF002113),
        tertiary = Color(0xFF0A7F5A),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFE6E9EE),
        onTertiaryContainer = Color(0xFF1B1B1F),
        error = Color(0xFFD92D20),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        surface = Color(0xFFFFFBF6),
        onSurface = Color(0xFF1B1B1F),
        surfaceVariant = Color(0xFFF1EAE2),
        onSurfaceVariant = Color(0xFF5C5F66),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFFFF8F1),
        surfaceContainer = Color(0xFFF7F0E8),
        surfaceContainerHigh = Color(0xFFF1EAE2),
        surfaceContainerHighest = Color(0xFFEBE4DC),
        outline = Color(0xFF767A81),
        outlineVariant = Color(0xFFE0D8CF),
        scrim = Color(0xFF000000),
        background = Color(0xFFFFFBF6),
        onBackground = Color(0xFF1B1B1F),
    )

@Composable
fun SealTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isHighContrastModeEnabled: Boolean = false,
    content: @Composable () -> Unit,
) {
    val view = LocalView.current

    LaunchedEffect(darkTheme) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (darkTheme) {
                view.windowInsetsController?.setSystemBarsAppearance(
                    0,
                    APPEARANCE_LIGHT_STATUS_BARS,
                )
            } else {
                view.windowInsetsController?.setSystemBarsAppearance(
                    APPEARANCE_LIGHT_STATUS_BARS,
                    APPEARANCE_LIGHT_STATUS_BARS,
                )
            }
        }
    }

    val colorScheme =
        if (darkTheme) {
            if (isHighContrastModeEnabled)
                LaqtaDarkColorScheme.copy(
                    surface = Color.Black,
                    background = Color.Black,
                    surfaceContainerLowest = Color.Black,
                    surfaceContainerLow = Color.Black,
                    surfaceContainer = Color.Black,
                    surfaceContainerHigh = Color(0xFF101010),
                    surfaceContainerHighest = Color(0xFF1A1A1A),
                )
            else LaqtaDarkColorScheme
        } else {
            LaqtaLightColorScheme
        }

    val textStyle =
        LocalTextStyle.current.copy(
            lineBreak = LineBreak.Paragraph,
            textDirection = TextDirection.Content,
        )

    CompositionLocalProvider(
        LocalFixedColorRoles provides
            FixedColorRoles.fromColorSchemes(
                lightColors = LaqtaLightColorScheme,
                darkColors = LaqtaDarkColorScheme,
            ),
        LocalTextStyle provides textStyle,
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content,
        )
    }
}

@Composable
@Deprecated("Use SealTheme instead", replaceWith = ReplaceWith("SealTheme(content)"))
fun PreviewThemeLight(content: @Composable () -> Unit) {
    SealTheme(darkTheme = false, content = content)
}
