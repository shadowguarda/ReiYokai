package reikai.presentation.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** Lightweight theme-aware frosted surface without expensive backdrop blur passes. */
@Composable
fun Modifier.liquidGlass(shape: Shape, fill: Color? = null): Modifier {
    val palette = glassPalette()
    return this
        .clip(shape)
        .background(fill ?: palette.surface)
        .background(
            Brush.verticalGradient(
                0f to palette.sheen,
                0.48f to Color.Transparent,
            ),
        )
        .border(
            width = 1.dp,
            brush = Brush.verticalGradient(
                listOf(palette.border, palette.border.copy(alpha = palette.border.alpha * 0.72f)),
            ),
            shape = shape,
        )
}
