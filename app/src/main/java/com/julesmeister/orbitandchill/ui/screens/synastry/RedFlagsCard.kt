package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Red Flags Card - displays warning aspects and challenging patterns
 */
@Composable
fun RedFlagsCard(redFlags: List<String>) {
    var isExpanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (redFlags.any { it.contains("⚠️") })
                Color(0xFFFFEBEE) // Light red background for warnings
            else
                Color(0xFFE8F5E9) // Light green background for no warnings
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "⚠️ Red Flags & Challenges",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (redFlags.any { it.contains("⚠️") })
                        Color(0xFFC62828) // Dark red for warning header
                    else
                        Color(0xFF2E7D32) // Dark green for no warnings header
                )
            }

            // Show summary or full list
            if (redFlags.isNotEmpty()) {
                val displayFlags = if (isExpanded) redFlags else redFlags.take(2)

                displayFlags.forEach { flag ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f)
                    ) {
                        Text(
                            text = parseMarkdownBold(flag),
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(12.dp),
                            color = if (flag.contains("⚠️"))
                                Color(0xFFB71C1C) // Deep red for warning text
                            else
                                Color(0xFF1B5E20) // Deep green for no warnings text
                        )
                    }
                }

                // Show expand/collapse button if more than 2 flags
                if (redFlags.size > 2) {
                    TextButton(
                        onClick = { isExpanded = !isExpanded },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (isExpanded) "Show less" else "Show ${redFlags.size - 2} more",
                            color = if (redFlags.any { it.contains("⚠️") })
                                Color(0xFFC62828) // Dark red for expand button
                            else
                                Color(0xFF2E7D32) // Dark green for expand button
                        )
                    }
                }
            }
        }
    }
}
