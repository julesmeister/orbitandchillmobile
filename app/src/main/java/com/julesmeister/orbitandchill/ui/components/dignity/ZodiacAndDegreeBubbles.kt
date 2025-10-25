package com.julesmeister.orbitandchill.ui.components.dignity

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.DegreeInterpretationService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble

/**
 * Bubble showing degree position interpretation
 */
@Composable
fun DegreePositionBubble(
    degreeInSign: Int,
    sign: String,
    delay: Int = 0,
    straightEdgeOnLeft: Boolean = false,
    visible: Boolean
) {
    val degreeInfo = DegreeInterpretationService.getDegreeInterpretation(degreeInSign)
    val isCritical = DegreeInterpretationService.isCriticalDegree(degreeInSign, sign)
    val decanInfo = DegreeInterpretationService.getDecanRuler(degreeInSign, sign)

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFFEF3C7), // Light yellow background for degree info
        delay = delay.toLong(),
        straightEdgeOnLeft = straightEdgeOnLeft,
        dialogVisible = visible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Title with critical degree indicator
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Degree Position: ${degreeInSign}°",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF78350F)
                )

                if (isCritical) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFFFD700).copy(alpha = 0.2f),
                        border = BorderStroke(1.dp, Color(0xFFFFD700))
                    ) {
                        Text(
                            text = "⭐ Critical",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFD4AF37),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            // Degree theme
            Text(
                text = degreeInfo.theme,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF92400E)
            )

            // Interpretation
            Text(
                text = degreeInfo.interpretation,
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF1a1a1a),
                lineHeight = 24.sp
            )

            // Decan information
            Text(
                text = decanInfo,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF78350F),
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )
        }
    }
}