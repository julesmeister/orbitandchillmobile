package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonSelectorCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selectedPerson: Person?,
    persons: List<Person>,
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onPersonSelected: (Person) -> Unit,
    gradientColors: List<Color>,
    modifier: Modifier = Modifier,
    onCardExpandedChange: (Boolean) -> Unit = {}
) {
    var isExpanded by remember { mutableStateOf(false) }

    val isCompact = selectedPerson != null && !isExpanded

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(if (isCompact) 12.dp else 16.dp))
            .then(
                if (isCompact) {
                    // Solid surface color for compact view
                    Modifier.background(MaterialTheme.colorScheme.surfaceContainerHigh)
                } else {
                    // Gradient for expanded view
                    Modifier.background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = gradientColors
                        )
                    )
                }
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (isCompact) 12.dp else 20.dp),
            verticalArrangement = Arrangement.spacedBy(if (isCompact) 0.dp else 12.dp)
        ) {
            if (isCompact) {
                // Compact collapsed view
                CompactPersonView(
                    title = title,
                    person = selectedPerson,
                    onExpandClick = {
                        isExpanded = true
                        onCardExpandedChange(true)
                    }
                )
            } else {
                // Full expanded view
                ExpandedPersonSelector(
                    title = title,
                    subtitle = subtitle,
                    icon = icon,
                    selectedPerson = selectedPerson,
                    persons = persons,
                    expanded = expanded,
                    onExpandChange = onExpandChange,
                    onPersonSelected = onPersonSelected,
                    isExpanded = isExpanded,
                    onCollapseClick = {
                        if (selectedPerson != null) {
                            isExpanded = false
                            onCardExpandedChange(false)
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun CompactPersonView(
    title: String,
    person: Person,
    onExpandClick: () -> Unit
) {
    Surface(
        onClick = onExpandClick,
        modifier = Modifier.fillMaxWidth(),
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp, horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = person.name,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Expand to change person",
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ExpandedPersonSelector(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    selectedPerson: Person?,
    persons: List<Person>,
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onPersonSelected: (Person) -> Unit,
    isExpanded: Boolean,
    onCollapseClick: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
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
                        color = AppColors.ZodiacText
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = AppColors.ZodiacText.copy(alpha = 0.7f)
                    )
                }
            }

            // Collapse button (only show if person is selected)
            if (selectedPerson != null) {
                IconButton(onClick = onCollapseClick) {
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowUp,
                        contentDescription = "Collapse",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Person dropdown with adaptive UI
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            FilledTonalButton(
                onClick = { onExpandChange(true) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.filledTonalButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = MaterialTheme.colorScheme.onSurface
                ),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = selectedPerson?.name ?: "Select a person",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }

            val screenHeightDp = LocalConfiguration.current.screenHeightDp.dp
            val maxDropdownHeight = screenHeightDp * 0.6f

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { onExpandChange(false) },
                modifier = Modifier
                    .widthIn(min = 250.dp)
                    .heightIn(max = maxDropdownHeight)
                    .background(
                        color = Color(0xFF1C1B1F), // Deep, rich dark background
                        shape = RoundedCornerShape(20.dp)
                    ),
                shape = RoundedCornerShape(20.dp)
            ) {
                persons.forEach { person ->
                    val isSelected = selectedPerson?.id == person.id
                    DropdownMenuItem(
                        text = {
                            Column(
                                modifier = Modifier.padding(vertical = 4.dp)
                            ) {
                                Text(
                                    text = person.name,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (isSelected) Color(0xFFFFFFFF) else Color(0xFFE6E1E5)
                                )
                                Text(
                                    text = person.birthPlace,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (isSelected)
                                        Color(0xFFFFFFFF).copy(alpha = 0.75f)
                                    else Color(0xFFCAC4D0)
                                )
                            }
                        },
                        onClick = {
                            onPersonSelected(person)
                            onExpandChange(false)
                            onCollapseClick()
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = if (isSelected)
                                    Color(0xFFD0BCFF) // Soft purple for selected
                                else Color(0xFF938F99),
                                modifier = Modifier.size(22.dp)
                            )
                        },
                        colors = MenuDefaults.itemColors(
                            textColor = if (isSelected)
                                Color(0xFFFFFFFF)
                            else Color(0xFFE6E1E5)
                        ),
                        modifier = Modifier
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                if (isSelected)
                                    Color(0xFF6750A4).copy(alpha = 0.85f) // Rich purple for selected
                                else Color.Transparent
                            ),
                        contentPadding = PaddingValues(
                            horizontal = 16.dp,
                            vertical = 14.dp
                        )
                    )
                }
            }
        }

        // Show selected person details as animated bubbles
        if (selectedPerson != null) {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Birth Date Bubble
                AnimatedBubble(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFF1976D2), // Vibrant blue
                    delay = 0,
                    straightEdgeOnLeft = false
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Birth Date",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.85f),
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = selectedPerson.birthDateTime.toLocalDate().toString(),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                // Birth Time Bubble
                AnimatedBubble(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFF7B1FA2), // Vibrant purple
                    delay = 50,
                    straightEdgeOnLeft = true
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Birth Time",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.85f),
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = selectedPerson.birthDateTime.toLocalTime().toString(),
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                // Location Bubble
                AnimatedBubble(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color(0xFFD32F2F), // Vibrant red
                    delay = 100,
                    straightEdgeOnLeft = false
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = "Location",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White.copy(alpha = 0.85f),
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = selectedPerson.birthPlace,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HeaderCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Who Are You Compatible With?",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = "Fun fact: Your sun signs don't really matter! Select two people to analyze their astrological compatibility based on Venus, Moon, Juno, Descendant, and 5th House.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
            )
        }
    }
}
