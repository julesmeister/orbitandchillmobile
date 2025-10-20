package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.Person

/**
 * SHARED UI COMPONENTS LIBRARY
 * Extracted from Chart, Moon, and Synastry screens for consistent design
 */

// ============================================================================
// CARD DESIGNS
// ============================================================================

/**
 * Primary container card with gradient background
 * Used for: Headers, featured content, person selectors
 */
@Composable
fun GradientCard(
    modifier: Modifier = Modifier,
    gradientColors: List<Color> = listOf(
        Color(0xFFE3F2FD), // Light blue
        Color(0xFFF3E5F5)  // Light purple
    ),
    cornerRadius: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(cornerRadius))
            .background(
                brush = Brush.verticalGradient(colors = gradientColors)
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = content
        )
    }
}

/**
 * Surface container card (solid color)
 * Used for: Compact views, secondary content
 */
@Composable
fun SurfaceCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    backgroundColor: Color = MaterialTheme.colorScheme.surfaceContainerHigh,
    padding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(cornerRadius))
            .background(backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(padding),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = content
        )
    }
}

/**
 * Info bubble with colored background
 * Used for: Birth details, metadata display
 */
@Composable
fun InfoBubble(
    modifier: Modifier = Modifier,
    color: Color,
    label: String,
    value: String,
    straightEdgeOnLeft: Boolean = false
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(
                if (straightEdgeOnLeft) {
                    RoundedCornerShape(
                        topStart = 4.dp,
                        topEnd = 16.dp,
                        bottomStart = 4.dp,
                        bottomEnd = 16.dp
                    )
                } else {
                    RoundedCornerShape(
                        topStart = 16.dp,
                        topEnd = 4.dp,
                        bottomStart = 16.dp,
                        bottomEnd = 4.dp
                    )
                }
            )
            .background(color)
            .padding(12.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = Color.White.copy(alpha = 0.85f),
                fontWeight = FontWeight.Medium
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

// ============================================================================
// HEADER COMPONENTS
// ============================================================================

/**
 * Section header with icon
 * Used for: Screen titles, section headers
 */
@Composable
fun SectionHeader(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(32.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            subtitle?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}

// ============================================================================
// TAB COMPONENTS
// ============================================================================

/**
 * Split button tab selector
 * Used for: Moon screen tabs, section switching
 */
@Composable
fun SplitButtonTabs(
    tabs: List<String>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        tabs.forEachIndexed { index, tab ->
            val isFirst = index == 0
            val isLast = index == tabs.lastIndex
            val isSelected = selectedIndex == index

            Surface(
                onClick = { onTabSelected(index) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = if (isFirst) 16.dp else 4.dp,
                    bottomStart = if (isFirst) 16.dp else 4.dp,
                    topEnd = if (isLast) 16.dp else 4.dp,
                    bottomEnd = if (isLast) 16.dp else 4.dp
                ),
                color = if (isSelected)
                    MaterialTheme.colorScheme.primaryContainer
                else
                    MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = if (isSelected) 3.dp else 1.dp
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = tab,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected)
                            MaterialTheme.colorScheme.onPrimaryContainer
                        else
                            MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

// ============================================================================
// PERSON CARDS
// ============================================================================

/**
 * Compact person card for lists
 * Used for: Person selection, lists
 */
@Composable
fun CompactPersonCard(
    person: Person,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = person.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = person.birthPlace,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = person.birthDateTime.toLocalDate().toString(),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
    }
}

/**
 * Detailed person card with birth info bubbles
 */
@Composable
fun DetailedPersonCard(
    person: Person,
    modifier: Modifier = Modifier,
    gradientColors: List<Color> = listOf(
        Color(0xFFE3F2FD),
        Color(0xFFF3E5F5)
    )
) {
    GradientCard(
        modifier = modifier,
        gradientColors = gradientColors
    ) {
        Text(
            text = person.name,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1a1a1a)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Birth Date
        InfoBubble(
            color = Color(0xFF1976D2),
            label = "Birth Date",
            value = person.birthDateTime.toLocalDate().toString(),
            straightEdgeOnLeft = false
        )

        // Birth Time
        InfoBubble(
            color = Color(0xFF7B1FA2),
            label = "Birth Time",
            value = person.birthDateTime.toLocalTime().toString(),
            straightEdgeOnLeft = true
        )

        // Location
        InfoBubble(
            color = Color(0xFFD32F2F),
            label = "Location",
            value = person.birthPlace,
            straightEdgeOnLeft = false
        )
    }
}

// ============================================================================
// EMPTY/LOADING/ERROR STATES
// ============================================================================

/**
 * Centered empty state with icon and message
 * Standard pattern across all screens
 */
@Composable
fun CenteredEmptyState(
    icon: ImageVector,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    actionButton: @Composable (() -> Unit)? = null
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        if (actionButton != null) {
            Spacer(modifier = Modifier.height(32.dp))
            actionButton()
        }
    }
}

/**
 * Centered loading state with cosmic-themed design
 * Standard pattern across all screens
 */
@Composable
fun CenteredLoadingState(
    message: String = "Loading...",
    modifier: Modifier = Modifier
) {
    val windowAdaptiveInfo = androidx.compose.material3.adaptive.currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == androidx.window.core.layout.WindowWidthSizeClass.EXPANDED

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surface
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(if (isTablet) 0.5f else 0.85f)
                .padding(if (isTablet) 48.dp else 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(if (isTablet) 32.dp else 24.dp)
        ) {
            // Wavy progress indicator
            WavyCircularProgressIndicator(
                modifier = Modifier.size(if (isTablet) 120.dp else 100.dp),
                size = if (isTablet) 120.dp else 100.dp,
                strokeWidth = if (isTablet) 8.dp else 6.dp
            )

            // Message card with gradient background
            SurfaceCard(
                backgroundColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                cornerRadius = 20.dp,
                padding = if (isTablet) 24.dp else 20.dp
            ) {
                // Parse message into lines
                val lines = message.split("\n\n")

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(if (isTablet) 16.dp else 12.dp)
                ) {
                    lines.forEach { line ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Animated dot indicator
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(
                                        MaterialTheme.colorScheme.primary,
                                        shape = androidx.compose.foundation.shape.CircleShape
                                    )
                            )

                            Text(
                                text = line,
                                style = if (isTablet)
                                    MaterialTheme.typography.titleMedium
                                else
                                    MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Start,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Subtle hint text
            Text(
                text = "This may take a moment...",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )
        }
    }
}

/**
 * Centered error state
 * Standard pattern across all screens
 */
@Composable
fun CenteredErrorState(
    message: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Error",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

// ============================================================================
// COLOR SCHEMES
// ============================================================================

object AppColors {
    // Person selector gradients
    val Person1Gradient = listOf(
        Color(0xFFE3F2FD), // Light blue
        Color(0xFFF3E5F5)  // Light purple
    )

    val Person2Gradient = listOf(
        Color(0xFFFCE4EC), // Light pink
        Color(0xFFFFF3E0)  // Light orange
    )

    // Info bubble colors
    val BlueBubble = Color(0xFF1976D2)
    val PurpleBubble = Color(0xFF7B1FA2)
    val RedBubble = Color(0xFFD32F2F)
    val GreenBubble = Color(0xFF388E3C)
    val OrangeBubble = Color(0xFFFF9800)
    val TealBubble = Color(0xFF00897B)
}
