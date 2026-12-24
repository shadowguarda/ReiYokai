package reikai.presentation.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp

/**
 * Layered translucent surface with a top sheen and a hairline rim. Gradients only, no backdrop blur,
 * so it costs no more than a flat fill. [fill] overrides the default tint where content sits behind.
 */
@Composable
@ReadOnlyComposable
fun Modifier.liquidGlass(shape: Shape, fill: Color? = null): Modifier {
    val scheme = MaterialTheme.colorScheme
    val dark = scheme.surface.luminance() < 0.5f
    val base = fill ?: if (dark) DarkGlass else scheme.surfaceContainer
    val rim = if (dark) Color.White else scheme.outline
    return this
        .clip(shape)
        .background(base)
        .background(Brush.verticalGradient(0f to Color.White.copy(alpha = 0.07f), 0.45f to Color.Transparent))
        .border(1.dp, Brush.verticalGradient(listOf(rim.copy(alpha = 0.18f), rim.copy(alpha = 0.12f))), shape)
}

private val DarkGlass = Color(0xFF0D0D14).copy(alpha = 0.72f)
