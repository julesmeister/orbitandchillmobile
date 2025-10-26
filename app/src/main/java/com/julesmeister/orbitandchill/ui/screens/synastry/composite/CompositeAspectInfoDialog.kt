package com.julesmeister.orbitandchill.ui.screens.synastry.composite

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.julesmeister.orbitandchill.data.ChartAspect

/**
 * Dialog showing information about a composite aspect
 */
@Composable
fun CompositeAspectInfoDialog(
    person1Name: String,
    person2Name: String,
    aspect: ChartAspect,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Composite Aspect",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Aspect title
                Text(
                    text = "${aspect.planet1} ${aspect.aspect} ${aspect.planet2}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Orb information
                Text(
                    text = "Orb: ${String.format("%.2f", aspect.orb)}°",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(16.dp))

                HorizontalDivider()

                Spacer(modifier = Modifier.height(16.dp))

                // Interpretation
                Text(
                    text = "In the Composite Chart",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "This aspect exists in the midpoint chart of $person1Name and $person2Name. " +
                            "It represents how these energies combine and express themselves within the relationship itself.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = getCompositeAspectInterpretation(aspect.planet1, aspect.planet2, aspect.aspect),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Close button
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Close")
                }
            }
        }
    }
}

/**
 * Get interpretation for composite aspect
 */
private fun getCompositeAspectInterpretation(planet1: String, planet2: String, aspectType: String): String {
    val aspectQuality = when (aspectType.lowercase()) {
        "conjunction" -> "blends and unifies"
        "trine" -> "harmoniously supports"
        "sextile" -> "cooperatively enhances"
        "square" -> "creates dynamic tension between"
        "opposition" -> "polarizes and balances"
        else -> "relates"
    }

    return "In your composite chart, $planet1 $aspectQuality $planet2. This aspect shapes how these energies " +
            "manifest within the relationship itself. ${getAspectToneDescription(aspectType)}"
}

/**
 * Get tone description for aspect
 */
private fun getAspectToneDescription(aspectType: String): String {
    return when (aspectType.lowercase()) {
        "conjunction" -> "The combined energy is powerful and focused, demanding conscious integration."
        "trine" -> "This brings natural ease and flow to how these energies work together in the relationship."
        "sextile" -> "This creates opportunities for growth and positive development through conscious effort."
        "square" -> "This creates challenges that push the relationship to grow and develop through friction."
        "opposition" -> "This requires balancing opposite needs, creating awareness through contrast."
        else -> "This aspect influences the relationship's dynamics in unique ways."
    }
}
