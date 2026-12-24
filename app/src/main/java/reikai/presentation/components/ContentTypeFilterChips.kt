package reikai.presentation.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Badge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import reikai.presentation.glass.glassPalette
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.ScrollState
import reikai.domain.library.ContentType
import reikai.domain.library.labelRes
import tachiyomi.presentation.core.i18n.stringResource

/**
 * Animated glass selector shared by content-type filter rows. A single spring-driven lens moves
 * underneath the selected label; the type-specific content and badge counts remain caller-owned.
 */
@Composable
fun ContentTypeFilterChips(
    selected: ContentType,
    onSelect: (ContentType) -> Unit,
    modifier: Modifier = Modifier,
    types: List<ContentType> = ContentType.entries,
    badges: Map<ContentType, Int> = emptyMap(),
) {
    if (types.isEmpty()) return
    val selectedIndex = types.indexOf(selected).coerceAtLeast(0)\n    val glass = glassPalette()
    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
    ) {
        val itemWidth = maxWidth / types.size
        val indicatorOffset = animateDpAsState(
            targetValue = itemWidth * selectedIndex,
            animationSpec = spring(
                dampingRatio = 0.72f,
                stiffness = Spring.StiffnessMediumLow,
            ),
            label = "contentTypeGlassLens",
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
                .clip(RoundedCornerShape(19.dp))
                .background(Color(0xFF101016))
                .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(19.dp)),
        ) {
            Box(
                modifier = Modifier
                    .offset(x = indicatorOffset.value)
                    .width(itemWidth)
                    .fillMaxHeight()
                    .padding(3.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.White.copy(alpha = 0.14f),
                                Color(0xFF9D4EDD).copy(alpha = 0.18f),
                                Color(0xFF00D4FF).copy(alpha = 0.08f),
                            ),
                        ),
                    )
                    .border(1.dp, glass.border, RoundedCornerShape(16.dp)),
            )
            Row(
                modifier = Modifier.fillMaxWidth().fillMaxHeight(),
                horizontalArrangement = Arrangement.spacedBy(0.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                types.forEach { type ->
                    val isSelected = type == selected
                    val count = badges[type] ?: 0
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { onSelect(type) }
                            .padding(horizontal = 6.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(type.labelRes),
                            color = if (isSelected) glass.content else glass.contentSecondary,
                            fontSize = 13.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            maxLines = 1,
                        )
                        if (count > 0) {
                            Badge(modifier = Modifier.padding(start = 5.dp)) { Text("$count") }
                        }
                    }
                }
            }
        }
    }
}

/**
 * The scroll position of the list under a [ContentTypeFilterChips] row, which starts at the top whenever
 * [selected] changes.
 */
@Composable
fun rememberChipListState(selected: ContentType): LazyListState =
    rememberSaveable(selected, saver = LazyListState.Saver) { LazyListState() }

/** [rememberChipListState] for a plain scrolling column under the chip row. */
@Composable
fun rememberChipScrollState(selected: ContentType): ScrollState =
    rememberSaveable(selected, saver = ScrollState.Saver) { ScrollState(0) }
