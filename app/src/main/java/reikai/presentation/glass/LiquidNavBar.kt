package reikai.presentation.glass

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.zIndex
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import kotlin.math.max
import kotlin.math.min
import reikai.domain.library.ContentType
import dev.chrisbanes.haze.HazeState

/**
 * Detached floating navigation dock: a stretched, spring-driven glass capsule plus a separate
 * circular mode button. The capsule draws its moving lens in the draw phase to avoid per-frame
 * composition work.
 */
@Composable
fun LiquidNavBar(
    itemCount: Int,
    selectedIndex: Int,
    reduceEffects: Boolean,
    modifier: Modifier = Modifier,
    selectedContentType: ContentType = ContentType.ALL,
    onModeSelected: ((ContentType) -> Unit)? = null,
    hazeState: HazeState? = null,
    content: @Composable RowScope.() -> Unit,
) {
    var menuExpanded by remember { mutableStateOf(false) }
    val haptics = LocalHapticFeedback.current
    val target = selectedIndex.coerceAtLeast(0).toFloat()
    val lead by animateFloatAsState(
        targetValue = target,
        animationSpec = if (reduceEffects) snap() else spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMedium),
        label = "navIndicatorLead",
    )
    val trail by animateFloatAsState(
        targetValue = target,
        animationSpec = if (reduceEffects) snap() else spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMedium),
        label = "navIndicatorTrail",
    )
    val palette = glassPalette()
    val lensTint = MaterialTheme.colorScheme.primary.copy(alpha = 0.20f)

    Row(
        modifier = modifier
            .windowInsetsPadding(
                WindowInsets.navigationBars.only(WindowInsetsSides.Bottom + WindowInsetsSides.Horizontal),
            )
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(9.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .liquidGlass(RoundedCornerShape(32.dp), hazeState = hazeState)
                .padding(4.dp)
                .drawBehind {
                    if (itemCount == 0 || selectedIndex < 0) return@drawBehind
                    val itemWidth = size.width / itemCount
                    val from = min(lead, trail)
                    val to = max(lead, trail) + 1f
                    val width = (to - from) * itemWidth
                    val left = if (layoutDirection == LayoutDirection.Rtl) {
                        size.width - to * itemWidth
                    } else {
                        from * itemWidth
                    }
                    val topLeft = Offset(left, 0f)
                    val lensSize = Size(width, size.height)
                    val radius = CornerRadius(size.height / 2f)
                    drawRoundRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.White.copy(alpha = 0.16f),
                                lensTint,
                                Color.White.copy(alpha = 0.045f),
                            ),
                            startY = 0f,
                            endY = size.height,
                        ),
                        topLeft = topLeft,
                        size = lensSize,
                        cornerRadius = radius,
                    )
                    drawRoundRect(
                        color = palette.border,
                        topLeft = topLeft,
                        size = lensSize,
                        cornerRadius = radius,
                        style = Stroke(width = 1.dp.toPx()),
                    )
                    drawLine(
                        color = palette.border,
                        start = Offset(left + size.height * 0.45f, 1.dp.toPx()),
                        end = Offset(left + width - size.height * 0.45f, 1.dp.toPx()),
                        strokeWidth = 1.dp.toPx(),
                    )
                },
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically,
                content = content,
            )
        }

        Box {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .liquidGlass(CircleShape, hazeState = hazeState)
                    .selectable(
                        selected = menuExpanded,
                        onClick = { menuExpanded = !menuExpanded },
                        role = Role.Button,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "☰",
                    color = palette.content,
                    style = MaterialTheme.typography.titleLarge,
                )
            }
            ModeSwitcherPopover(
                expanded = menuExpanded,
                selectedContentType = selectedContentType,
                hazeState = hazeState,
                onSelect = { type ->
                    menuExpanded = false
                    haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onModeSelected?.invoke(type)
                },
            )
        }
    }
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
        animationSpec = spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMedium),
        label = "navIconScale",
    )
    val color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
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
        BadgedBox(badge = { if (badge != null) Badge { badge() } }) {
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


@Composable
private fun ModeSwitcherPopover(
    expanded: Boolean,
    selectedContentType: ContentType,
    hazeState: HazeState?,
    onSelect: (ContentType) -> Unit,
) {
    val palette = glassPalette()
    AnimatedVisibility(
        visible = expanded,
        modifier = Modifier
            .offset(y = (-66).dp)
            .zIndex(3f),
        enter = scaleIn(
            initialScale = 0.88f,
            transformOrigin = TransformOrigin(1f, 1f),
            animationSpec = spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMedium),
        ) + fadeIn(),
        exit = scaleOut(
            targetScale = 0.94f,
            transformOrigin = TransformOrigin(1f, 1f),
            animationSpec = spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMedium),
        ) + fadeOut(),
    ) {
        Column(
            modifier = Modifier
                .width(148.dp)
                .liquidGlass(RoundedCornerShape(20.dp), hazeState = hazeState)
                .padding(6.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            listOf(
                ContentType.ALL to "All",
                ContentType.MANGA to "Manga",
                ContentType.NOVELS to "Novels",
            ).forEach { (type, label) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(13.dp))
                        .clickable { onSelect(type) }
                        .padding(horizontal = 12.dp, vertical = 11.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(text = label, color = palette.content)
                    if (type == selectedContentType) {
                        Text("✓", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}
