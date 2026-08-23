package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.spring
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.julesmeister.orbitandchill.ui.theme.OutfitFamily
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Velocity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

// Orbit app bar colors — soft M3 gradient matching cosmic theme
val OrbitAppBarGradient = Brush.linearGradient(
    colors = listOf(
        Color(0xFF7E5FE8),
        Color(0xFF7B5FD4),
        Color(0xFF5E44B0),
    ),
    start = Offset(0f, 0f),
    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
)
private val AppBarButtonBg = Color.White.copy(alpha = 0.15f)
private val AppBarShape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)

/**
 * Unified app bar zone with rounded bottom corners and deep indigo background.
 * An opaque white strip fills the status bar area so scrolling content never
 * shows through, then the indigo bar sits below it.
 */
@Composable
fun OrbitAppBarZone(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)   // opaque status bar backing
    ) {
        Spacer(Modifier.statusBarsPadding())
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(elevation = 4.dp, shape = AppBarShape, clip = false)
                .clip(AppBarShape)
                .background(OrbitAppBarGradient),
            content = content,
        )
    }
}

// ── Collapsible App Bar State ─────────────────────────────────────────────────

/**
 * Manages collapse/expand offset for collapsible content inside OrbitAppBarZone.
 * Attach [nestedScrollConnection] to the Scaffold modifier.
 */
@Stable
class CollapsibleAppBarState {
    var collapsibleHeightPx by mutableFloatStateOf(0f)
        internal set
    var offsetPx by mutableFloatStateOf(0f)
        internal set

    val nestedScrollConnection = object : NestedScrollConnection {
        override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
            if (collapsibleHeightPx <= 0f) return Offset.Zero
            val newOffset = (offsetPx + available.y).coerceIn(-collapsibleHeightPx, 0f)
            val consumed = newOffset - offsetPx
            if (consumed != 0f) {
                offsetPx = newOffset
                return Offset(0f, consumed)
            }
            return Offset.Zero
        }
    }
}

@Composable
fun rememberCollapsibleAppBarState(): CollapsibleAppBarState {
    return remember { CollapsibleAppBarState() }
}

// ── Hideable App Bar State ────────────────────────────────────────────────────

/**
 * Manages hide/show offset for the entire app bar.
 * The bar hides when scrolling down and reappears when scrolling up,
 * with a smooth spring snap animation when the user lifts their finger.
 * Attach [nestedScrollConnection] to the Scaffold modifier.
 */
@Stable
class HideableAppBarState {
    var heightPx by mutableFloatStateOf(0f)
        internal set
    var offsetPx by mutableFloatStateOf(0f)
        internal set

    internal fun updateHeight(height: Int) {
        heightPx = height.toFloat()
        offsetPx = offsetPx.coerceIn(-heightPx, 0f)
    }

    val nestedScrollConnection = object : NestedScrollConnection {
        override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
            if (heightPx <= 0f) return Offset.Zero
            val prev = offsetPx
            val newOffset = (offsetPx + available.y).coerceIn(-heightPx, 0f)
            val consumed = newOffset - prev
            if (consumed != 0f) {
                offsetPx = newOffset
            }
            return Offset(0f, consumed)
        }

        override suspend fun onPostFling(consumed: Velocity, available: Velocity): Velocity {
            val target = if (offsetPx < -heightPx / 2f) -heightPx else 0f
            if (offsetPx != target && heightPx > 0f) {
                animate(
                    initialValue = offsetPx,
                    targetValue = target,
                    initialVelocity = 0f,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMedium
                    )
                ) { value, _ ->
                    offsetPx = value
                }
            }
            return Velocity.Zero
        }
    }
}

@Composable
fun rememberHideableAppBarState(): HideableAppBarState {
    return remember { HideableAppBarState() }
}

/**
 * Hideable app bar zone — the indigo bar smoothly slides off-screen when the
 * user scrolls down and back into view when they scroll up.
 * The status bar area stays pinned so content never overlaps it.
 * Attach [hideableState.nestedScrollConnection] to the Scaffold modifier.
 */
@Composable
fun OrbitAppBarZone(
    hideableState: HideableAppBarState,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(modifier = modifier.fillMaxWidth().background(Color.White)) {
        Spacer(Modifier.statusBarsPadding())
        Layout(
            content = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .onSizeChanged { hideableState.updateHeight(it.height) }
                        .shadow(elevation = 4.dp, shape = AppBarShape, clip = false)
                        .clip(AppBarShape)
                        .background(OrbitAppBarGradient),
                    content = content,
                )
            },
            modifier = Modifier.clipToBounds(),
        ) { measurables, constraints ->
            val placeable = measurables.first().measure(constraints)
            val visibleHeight = (placeable.height + hideableState.offsetPx.roundToInt()).coerceAtLeast(0)
            layout(constraints.maxWidth, visibleHeight) {
                placeable.place(0, hideableState.offsetPx.roundToInt())
            }
        }
    }
}

/**
 * App bar zone with collapsible content that hides on scroll.
 * [pinnedContent] stays visible; [collapsibleContent] slides up/down.
 */
@Composable
fun OrbitAppBarZone(
    collapsibleState: CollapsibleAppBarState,
    modifier: Modifier = Modifier,
    pinnedContent: @Composable ColumnScope.() -> Unit,
    collapsibleContent: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White),
    ) {
        Spacer(Modifier.statusBarsPadding())
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(elevation = 4.dp, shape = AppBarShape, clip = false)
                .clip(AppBarShape)
                .background(OrbitAppBarGradient),
        ) {
        pinnedContent()
        Layout(
            content = {
                Column {
                    collapsibleContent()
                    Spacer(Modifier.height(8.dp))
                }
            },
            modifier = Modifier.clipToBounds(),
        ) { measurables, constraints ->
            val placeable = measurables.first().measure(constraints)
            collapsibleState.collapsibleHeightPx = placeable.height.toFloat()
            val visibleHeight =
                (placeable.height + collapsibleState.offsetPx.roundToInt()).coerceAtLeast(0)
            layout(constraints.maxWidth, visibleHeight) {
                placeable.place(0, collapsibleState.offsetPx.roundToInt())
            }
        }
        }
    }
}

/**
 * Circular back button with semi-transparent white background for dark app bars.
 */
@Composable
fun OrbitBackButton(onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier.padding(start = 4.dp),
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(AppBarButtonBg),
            contentAlignment = Alignment.Center,
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
        }
    }
}

/**
 * Circular action button with semi-transparent white background for dark app bars.
 */
@Composable
fun OrbitAppBarAction(
    icon: ImageVector,
    contentDescription: String? = null,
    onClick: () -> Unit,
    tint: Color = Color.White,
) {
    IconButton(onClick = onClick) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(AppBarButtonBg),
            contentAlignment = Alignment.Center,
        ) {
            Icon(icon, contentDescription, modifier = Modifier.size(18.dp), tint = tint)
        }
    }
}

/**
 * App bar title with optional subtitle — white text for dark app bars.
 */
@Composable
fun OrbitAppBarTitle(
    title: String,
    subtitle: String = "",
) {
    Column(Modifier.fillMaxWidth()) {
        Text(
            title,
            fontFamily = OutfitFamily,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        if (subtitle.isNotBlank()) {
            Text(
                subtitle,
                modifier = Modifier.offset(y = (-2).dp),
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.8f),
                lineHeight = 16.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Standard Orbit TopAppBar styled with deep indigo background and rounded bottom corners.
 * Drop-in replacement for Material TopAppBar with the Lotel visual style.
 * Uses windowInsets = WindowInsets(0) on the inner TopAppBar so that status bar
 * insets are handled by the Scaffold (not drawn behind with indigo).
 *
 * Pass [hideableState] to enable hide-on-scroll behaviour; attach
 * [HideableAppBarState.nestedScrollConnection] to the Scaffold modifier.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrbitTopAppBar(
    title: String,
    subtitle: String = "",
    navigationIcon: @Composable (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
    hideableState: HideableAppBarState? = null,
) {
    val barContent: @Composable ColumnScope.() -> Unit = {
        TopAppBar(
            title = { OrbitAppBarTitle(title, subtitle) },
            navigationIcon = { navigationIcon?.invoke() },
            actions = actions,
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent,
                titleContentColor = Color.White,
                navigationIconContentColor = Color.White,
                actionIconContentColor = Color.White,
            ),
            windowInsets = WindowInsets(0),
        )
        Spacer(Modifier.height(8.dp))
    }

    if (hideableState != null) {
        OrbitAppBarZone(hideableState = hideableState, content = barContent)
    } else {
        OrbitAppBarZone(content = barContent)
    }
}
