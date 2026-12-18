package com.julesmeister.orbitandchill.ui.screens.persons

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.Person
import kotlinx.coroutines.launch
import java.time.format.DateTimeFormatter

/**
 * Tablet-optimized alphabetical grid — horizontally scrolling card grid with
 * adaptive row count so it scales gracefully across small, medium, and large tablets.
 */
@Composable
fun PersonsGridView(
    persons: List<Person>,
    onPersonClick: (Person) -> Unit,
    onPersonEdit: ((Person) -> Unit)? = null,
    onPersonDelete: ((Person) -> Unit)? = null,
    onPersonAlarmClick: ((Person) -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val sortedPersons = remember(persons) { persons.sortedBy { it.name.lowercase() } }
    val groupedPersons = remember(sortedPersons) {
        sortedPersons.groupBy { it.name.first().uppercaseChar() }
    }
    // Flattened sequence of grid entries (header + person cards) mirrors the grid's own item order,
    // letting us map a letter directly to its scroll index.
    val flatEntries = remember(groupedPersons) {
        buildList {
            groupedPersons.forEach { (letter, personsInSection) ->
                add(GridEntry.Header(letter))
                personsInSection.forEach { add(GridEntry.PersonItem(it)) }
            }
        }
    }
    val letterStartIndex = remember(flatEntries) {
        val map = LinkedHashMap<Char, Int>()
        flatEntries.forEachIndexed { index, entry ->
            if (entry is GridEntry.Header) map[entry.letter] = index
        }
        map
    }

    val gridState = rememberLazyGridState()
    val coroutineScope = rememberCoroutineScope()

    Column(modifier = modifier.fillMaxSize()) {
        LazyHorizontalGrid(
            rows = GridCells.Adaptive(minSize = 108.dp),
            state = gridState,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        ) {
            itemsIndexed(
                items = flatEntries,
                span = { _, entry ->
                    if (entry is GridEntry.Header) GridItemSpan(maxLineSpan) else GridItemSpan(1)
                },
                key = { _, entry ->
                    when (entry) {
                        is GridEntry.Header -> "header_${entry.letter}"
                        is GridEntry.PersonItem -> entry.person.id
                    }
                },
            ) { _, entry ->
                when (entry) {
                    is GridEntry.Header -> SectionHeaderColumn(letter = entry.letter, count = groupedPersons[entry.letter]?.size ?: 0)
                    is GridEntry.PersonItem -> PersonGridCard(
                        person = entry.person,
                        onClick = { onPersonClick(entry.person) },
                        onEdit = { onPersonEdit?.invoke(entry.person) },
                        onDelete = { onPersonDelete?.invoke(entry.person) },
                        onAlarmClick = { onPersonAlarmClick?.invoke(entry.person) },
                    )
                }
            }
        }

        HorizontalAlphabetScroller(
            availableLetters = groupedPersons.keys.toList(),
            onLetterSelected = { letter ->
                letterStartIndex[letter]?.let { targetIndex ->
                    coroutineScope.launch {
                        gridState.animateScrollToItem(targetIndex)
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 10.dp),
        )
    }
}

private sealed class GridEntry {
    data class Header(val letter: Char) : GridEntry()
    data class PersonItem(val person: Person) : GridEntry()
}

/**
 * Tall section divider spanning the full column height for a letter group.
 */
@Composable
private fun SectionHeaderColumn(letter: Char, count: Int) {
    val (textColor, bg) = remember(letter) { letterColor(letter) }

    Box(
        modifier = Modifier
            .width(64.dp)
            .fillMaxHeight()
            .semantics(mergeDescendants = true) { heading() }
            .background(
                brush = Brush.verticalGradient(listOf(bg, bg.copy(alpha = 0.55f))),
                shape = RoundedCornerShape(20.dp),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = letter.toString(),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
            )
            Text(
                text = count.toString(),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = textColor.copy(alpha = 0.7f),
            )
        }
    }
}

/**
 * Compact vertical card sized for a horizontally scrolling grid cell.
 */
@Composable
private fun PersonGridCard(
    person: Person,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onAlarmClick: () -> Unit,
) {
    val firstLetter = person.name.firstOrNull()?.uppercaseChar() ?: 'A'
    val (initialColor, initialBg) = remember(firstLetter) { letterColor(firstLetter) }
    val dateTimeFormatter = remember { DateTimeFormatter.ofPattern("MMM dd, yyyy") }
    val formattedDate = remember(person.birthDateTime) { person.birthDateTime.format(dateTimeFormatter) }
    var menuExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .width(210.dp)
            .fillMaxHeight()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(initialBg, shape = RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = firstLetter.toString(),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = initialColor,
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Box {
                    IconButton(onClick = { menuExpanded = true }, modifier = Modifier.size(32.dp)) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More options",
                            modifier = Modifier.size(18.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    DropdownMenu(expanded = menuExpanded, onDismissRequest = { menuExpanded = false }) {
                        DropdownMenuItem(
                            text = { Text("Edit") },
                            leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) },
                            onClick = { menuExpanded = false; onEdit() },
                        )
                        DropdownMenuItem(
                            text = { Text("Delete") },
                            leadingIcon = { Icon(Icons.Default.Delete, contentDescription = null) },
                            onClick = { menuExpanded = false; onDelete() },
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = person.name,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurface,
            )

            Text(
                text = formattedDate,
                fontSize = 12.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(modifier = Modifier.weight(1f))

            IconButton(
                onClick = onAlarmClick,
                modifier = Modifier
                    .size(34.dp)
                    .background(color = Color(0xFFF3EFF8), shape = RoundedCornerShape(17.dp)),
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Set birthday alarm for ${person.name}",
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}

/**
 * Horizontal A-Z strip letting the user jump to a letter section by tap or drag.
 */
@Composable
private fun HorizontalAlphabetScroller(
    availableLetters: List<Char>,
    onLetterSelected: (Char) -> Unit,
    modifier: Modifier = Modifier,
) {
    val allLetters = remember { ('A'..'Z').toList() }
    val accentColor = Color(0xFF4F46E5) // indigo-600: 6.3:1 on white
    var isDragging by remember { mutableStateOf(false) }
    var selectedLetter by remember { mutableStateOf<Char?>(null) }

    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        AnimatedVisibility(
            visible = isDragging && selectedLetter != null,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut(),
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .shadow(8.dp, RoundedCornerShape(24.dp))
                    .background(accentColor, RoundedCornerShape(24.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = selectedLetter?.toString() ?: "",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0x05000000), RoundedCornerShape(18.dp))
                .padding(horizontal = 8.dp, vertical = 6.dp)
                // Touch-only index; TalkBack users navigate by the letter headings instead.
                .clearAndSetSemantics {}
                .pointerInput(availableLetters) {
                    detectHorizontalDragGestures(
                        onDragStart = { offset ->
                            isDragging = true
                            val fraction = (offset.x / size.width).coerceIn(0f, 1f)
                            val index = (fraction * allLetters.size).toInt().coerceIn(0, allLetters.lastIndex)
                            val letter = allLetters[index]
                            if (letter in availableLetters) {
                                selectedLetter = letter
                                onLetterSelected(letter)
                            }
                        },
                        onHorizontalDrag = { change, _ ->
                            change.consume()
                            val fraction = (change.position.x / size.width).coerceIn(0f, 1f)
                            val index = (fraction * allLetters.size).toInt().coerceIn(0, allLetters.lastIndex)
                            val letter = allLetters[index]
                            if (letter in availableLetters) {
                                selectedLetter = letter
                                onLetterSelected(letter)
                            }
                        },
                        onDragEnd = { isDragging = false },
                        onDragCancel = { isDragging = false },
                    )
                },
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            allLetters.forEach { letter ->
                val isAvailable = letter in availableLetters
                val isSelected = letter == selectedLetter && isDragging

                // Slot is the full-height tap area; the circle is only the visual.
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(40.dp)
                        .clickable(enabled = isAvailable) {
                            selectedLetter = letter
                            onLetterSelected(letter)
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .size(if (isSelected) 28.dp else 22.dp)
                            .background(
                                color = if (isSelected) accentColor else Color.Transparent,
                                shape = CircleShape,
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = letter.toString(),
                            fontSize = if (isSelected) 13.sp else 11.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            color = when {
                                isSelected -> Color.White
                                isAvailable -> accentColor
                                else -> Color(0x30000000) // disabled: exempt from contrast
                            },
                        )
                    }
                }
            }
        }
    }
}

