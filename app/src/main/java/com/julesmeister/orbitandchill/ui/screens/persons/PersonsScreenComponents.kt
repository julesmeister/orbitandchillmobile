package com.julesmeister.orbitandchill.ui.screens.persons

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.stringResource
import com.julesmeister.orbitandchill.R
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.OrbitListCard
import com.julesmeister.orbitandchill.ui.components.OrbitListRowInitial
import java.time.format.DateTimeFormatter

// Hue palette for person initials — warm, vibrant pastels
internal val INITIAL_HUES = floatArrayOf(
    0f, 25f, 45f, 70f, 120f, 160f, 195f, 220f, 260f, 290f, 320f, 345f,
    15f, 35f, 55f, 90f, 140f, 180f, 210f, 240f, 275f, 305f, 335f, 355f,
    10f, 50f
)

internal fun letterColor(letter: Char): Pair<Color, Color> {
    val idx = (letter.uppercaseChar() - 'A').coerceIn(0, 25)
    val hue = INITIAL_HUES[idx]
    return Pair(
        Color.hsv(hue, 0.75f, 0.40f), // text color (deep; >= 4.5:1 on the pastel bg for every hue)
        Color.hsv(hue, 0.20f, 0.95f)  // background (light pastel)
    )
}

/**
 * Empty state shown when no persons are added yet
 */
@Composable
fun EmptyPersonsState(
    onAddPersonClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = null,
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.persons_empty_title),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = stringResource(R.string.persons_empty_message),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onAddPersonClick,
            modifier = Modifier.fillMaxWidth(0.6f)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(stringResource(R.string.persons_add_action))
        }
    }
}

/**
 * Swipeable person item with edit/delete actions — now uses M3 animated card style
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeablePersonItem(
    person: Person,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onAlarmClick: () -> Unit = {}
) {
    val dismissState = rememberSwipeToDismissBoxState(
        confirmValueChange = { dismissValue ->
            when (dismissValue) {
                SwipeToDismissBoxValue.StartToEnd -> {
                    onEdit()
                    false
                }
                SwipeToDismissBoxValue.EndToStart -> {
                    onDelete()
                    false
                }
                SwipeToDismissBoxValue.Settled -> false
            }
        }
    )

    SwipeToDismissBox(
        state = dismissState,
        // Swipe is not reachable with TalkBack/switch access, so expose the same actions semantically.
        modifier = Modifier.semantics {
            customActions = listOf(
                CustomAccessibilityAction("Edit ${person.name}") { onEdit(); true },
                CustomAccessibilityAction("Delete ${person.name}") { onDelete(); true },
            )
        },
        backgroundContent = {
            val color = when (dismissState.dismissDirection) {
                SwipeToDismissBoxValue.StartToEnd -> Color(0xFFE0E7FF) // indigo container
                SwipeToDismissBoxValue.EndToStart -> Color(0xFFFEE2E2) // red container
                SwipeToDismissBoxValue.Settled -> Color.Transparent
            }

            val icon = when (dismissState.dismissDirection) {
                SwipeToDismissBoxValue.StartToEnd -> Icons.Default.Edit
                SwipeToDismissBoxValue.EndToStart -> Icons.Default.Delete
                SwipeToDismissBoxValue.Settled -> Icons.Default.Person
            }

            val alignment = when (dismissState.dismissDirection) {
                SwipeToDismissBoxValue.StartToEnd -> Alignment.CenterStart
                SwipeToDismissBoxValue.EndToStart -> Alignment.CenterEnd
                SwipeToDismissBoxValue.Settled -> Alignment.Center
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color, shape = RoundedCornerShape(20.dp))
                    .padding(horizontal = 24.dp),
                contentAlignment = alignment
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp),
                    tint = when (dismissState.dismissDirection) {
                        SwipeToDismissBoxValue.StartToEnd -> Color(0xFF4F46E5)
                        SwipeToDismissBoxValue.EndToStart -> Color(0xFFEF4444)
                        SwipeToDismissBoxValue.Settled -> Color.Transparent
                    }
                )
            }
        }
    ) {
        PersonItemContent(person = person, onClick = onClick, onAlarmClick = onAlarmClick)
    }
}

/**
 * Person item content — M3 animated card with initial, badges, and clean typography
 */
@Composable
fun PersonItemContent(
    person: Person,
    onClick: () -> Unit,
    onAlarmClick: () -> Unit = {}
) {
    val firstLetter = person.name.firstOrNull()?.uppercaseChar() ?: 'A'
    val (initialColor, initialBg) = remember(firstLetter) { letterColor(firstLetter) }

    val dateTimeFormatter = remember { DateTimeFormatter.ofPattern("MMM dd, yyyy • h:mm a") }
    val formattedDateTime = remember(person.birthDateTime) {
        person.birthDateTime.format(dateTimeFormatter)
    }

    OrbitListCard {
        OrbitListRowInitial(
            initial = firstLetter.toString(),
            initialColor = initialColor,
            initialBg = initialBg,
            label = person.name,
            description = formattedDateTime,
            onClick = onClick,
            trailing = {
                // Alarm icon wrapped in circle - light M3 styling
                IconButton(
                    onClick = onAlarmClick,
                    modifier = Modifier
                        .size(40.dp)
                        .background(
                            color = androidx.compose.ui.graphics.Color(0xFFF3EFF8),
                            shape = RoundedCornerShape(20.dp)
                        )
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Set birthday alarm for ${person.name}",
                        modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        )
    }
}

/**
 * Sticky header showing the first letter of person names — clean M3 style
 */
@Composable
fun AlphabetHeader(letter: Char) {
    val (textColor, _) = remember(letter) { letterColor(letter) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 6.dp)
            .semantics { heading() },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = letter.toString(),
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = textColor,
            letterSpacing = 0.5.sp,
        )
    }
}

/**
 * Scrolling bubble that appears when the user scrolls through the list
 */
@Composable
fun ScrollingBubble(letter: Char) {
    Box(
        modifier = Modifier
            .width(72.dp)
            .height(56.dp)
            .shadow(4.dp, shape = RoundedCornerShape(28.dp))
            .background(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(28.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = letter.toString(),
            fontSize = 32.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onPrimaryContainer
        )
    }
}
