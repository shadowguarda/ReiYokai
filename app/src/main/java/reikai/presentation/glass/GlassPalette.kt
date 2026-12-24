package reikai.presentation.glass

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

/** Shared foreground and surface colors for custom glass components. */
data class GlassPalette(
    val surface: Color,
    val border: Color,
    val divider: Color,
    val content: Color,
    val contentSecondary: Color,
    val sheen: Color,
)

@Composable
@ReadOnlyComposable
fun glassPalette(): GlassPalette {
    val dark = MaterialTheme.colorScheme.surface.luminance() < 0.5f
    return if (dark) {
        GlassPalette(
            surface = Color(0xFF141418).copy(alpha = 0.84f),
            border = Color.White.copy(alpha = 0.14f),
            divider = Color.White.copy(alpha = 0.08f),
            content = Color(0xFFF5F5F7),
            contentSecondary = Color(0xFFB7B7C2),
            sheen = Color.White.copy(alpha = 0.055f),
        )
    } else {
        GlassPalette(
            surface = Color.White.copy(alpha = 0.86f),
            border = Color.Black.copy(alpha = 0.10f),
            divider = Color.Black.copy(alpha = 0.07f),
            content = Color(0xFF111114),
            contentSecondary = Color(0xFF555560),
            sheen = Color.White.copy(alpha = 0.52f),
        )
    }
}
