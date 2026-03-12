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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

// Orbit app bar colors — deep indigo matching Lotel style
val OrbitAppBarBg = Color(0xFF4338CA)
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
                .background(OrbitAppBarBg),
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
                .background(OrbitAppBarBg),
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
    Column {
        Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
        if (subtitle.isNotBlank()) {
            Text(subtitle, fontSize = 14.sp, color = Color.White.copy(alpha = 0.8f), lineHeight = 16.sp)
        }
    }
}

/**
 * Standard Orbit TopAppBar styled with deep indigo background and rounded bottom corners.
 * Drop-in replacement for Material TopAppBar with the Lotel visual style.
 * Uses windowInsets = WindowInsets(0) on the inner TopAppBar so that status bar
 * insets are handled by the Scaffold (not drawn behind with indigo).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OrbitTopAppBar(
    title: String,
    subtitle: String = "",
    navigationIcon: @Composable (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {},
) {
    OrbitAppBarZone {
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
}
