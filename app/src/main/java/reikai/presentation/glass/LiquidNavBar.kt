package reikai.presentation.glass

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlin.math.max
import kotlin.math.min

/**
 * Floating capsule bottom bar with one indicator that slides between tabs. Its two edges follow the
 * selection on springs of different stiffness, which is what stretches it while it moves.
 */
@Composable
fun LiquidNavBar(
    itemCount: Int,
    selectedIndex: Int,
    reduceEffects: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit,
) {
    val target = selectedIndex.coerceAtLeast(0).toFloat()
    val lead = animateFloatAsState(
        targetValue = target,
        animationSpec = if (reduceEffects) snap() else spring(0.72f, Spring.StiffnessMediumLow),
        label = "navIndicatorLead",
    )
    val trail = animateFloatAsState(
        targetValue = target,
        animationSpec = if (reduceEffects) snap() else spring(0.8f, Spring.StiffnessLow),
        label = "navIndicatorTrail",
    )
    val pill = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)

    Row(
        modifier = modifier
            .windowInsetsPadding(
                WindowInsets.navigationBars.only(WindowInsetsSides.Bottom + WindowInsetsSides.Horizontal),
            )
            .padding(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 8.dp)
            .fillMaxWidth()
            .liquidGlass(RoundedCornerShape(32.dp))
            .padding(4.dp)
            // Animation state is read here, in the draw phase, so a moving pill recomposes nothing.
            .drawBehind {
                if (itemCount == 0 || selectedIndex < 0) return@drawBehind
                val itemWidth = size.width / itemCount
                val from = min(lead.value, trail.value)
                val to = max(lead.value, trail.value) + 1f
                val width = (to - from) * itemWidth
                val left = if (layoutDirection == LayoutDirection.Rtl) {
                    size.width - to * itemWidth
                } else {
                    from * itemWidth
                }
                val lensTopLeft = Offset(left, 0f)
                val lensSize = Size(width, size.height)
                val lensRadius = CornerRadius(size.height / 2f)
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.14f),
                            pill,
                            Color.White.copy(alpha = 0.045f),
                        ),
                        startY = 0f,
                        endY = size.height,
                    ),
                    topLeft = lensTopLeft,
                    size = lensSize,
                    cornerRadius = lensRadius,
                )
                drawRoundRect(
                    color = Color.White.copy(alpha = 0.20f),
                    topLeft = lensTopLeft,
                    size = lensSize,
                    cornerRadius = lensRadius,
                    style = Stroke(width = 1.dp.toPx()),
                )
                drawLine(
                    color = Color.White.copy(alpha = 0.16f),
                    start = Offset(left + size.height * 0.45f, 1.dp.toPx()),
                    end = Offset(left + width - size.height * 0.45f, 1.dp.toPx()),
                    strokeWidth = 1.dp.toPx(),
                )
            },
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
        content = content,
    )
}

/** One tab of [LiquidNavBar]; the whole cell is the touch target. */
@Composable
fun RowScope.LiquidNavItem(
    selected: Boolean,
    icon: Painter,
    label: String,
    badge: (@Composable () -> Unit)?,
    reduceEffects: Boolean,
    onClick: () -> Unit,
) {
    val haptics = LocalHapticFeedback.current
    val scale by animateFloatAsState(
        targetValue = if (selected && !reduceEffects) 1.12f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
        label = "navIconScale",
    )
    val color = if (selected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    Column(
        modifier = Modifier
            .weight(1f)
            .height(56.dp)
            .selectable(
                selected = selected,
                onClick = {
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onClick()
                },
                role = Role.Tab,
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        BadgedBox(
            badge = {
                if (badge != null) Badge { badge() }
            },
        ) {
            Box(
                modifier = Modifier.graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                },
            ) {
                Icon(painter = icon, contentDescription = null, tint = color)
            }
        }
        Text(
            text = label,
            color = color,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

private val GlowPurple = Color(0xFF9D4EDD)
private val GlowBlue = Color(0xFF00D4FF)
