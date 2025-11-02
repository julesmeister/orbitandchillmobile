package com.julesmeister.orbitandchill.ui.components.matrix

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.MatrixCalculation
import com.julesmeister.orbitandchill.service.ArcanaInfoService

/**
 * Matrix of Destiny UI Components
 * Reusable composable components for the Matrix canvas
 */

/**
 * Position Info Panel - Shows details about a selected position
 * Displays the arcana number, name, and description
 */
@Composable
fun PositionInfoPanel(matrix: MatrixCalculation, position: String) {
    val (value, label, description) = when (position) {
        "A" -> Triple(matrix.basePoints.aPoint, "Day Energy (A)", "Natural character and talents")
        "B" -> Triple(matrix.basePoints.bPoint, "Month Energy (B)", "Emotional nature and inner world")
        "C" -> Triple(matrix.basePoints.cPoint, "Year Energy (C)", "Life purpose and destiny path")
        "D" -> Triple(matrix.basePoints.dPoint, "Karmic Number (D)", "Lessons to learn in this lifetime")
        "F" -> Triple(matrix.straightSquare.fPoint, "Past Heritage (F)", "Ancestral influences from family")
        "G" -> Triple(matrix.straightSquare.gPoint, "Talents (G)", "Natural gifts and abilities")
        "H" -> Triple(matrix.straightSquare.hPoint, "Material Karma (H)", "Lessons around material world")
        "I" -> Triple(matrix.straightSquare.iPoint, "Spiritual Task (I)", "Soul purpose and spiritual growth")
        "E" -> Triple(matrix.centerPoints.ePoint, "Personal Center (E)", "Core essence and life direction")
        else -> return
    }

    val arcanaInfo = ArcanaInfoService.getArcanaInfo(value)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(arcanaInfo.color.copy(alpha = 0.3f))
                .padding(12.dp)
        ) {
            Text(
                text = "${arcanaInfo.number}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(end = 12.dp)
            )
            Column {
                Text(
                    text = arcanaInfo.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = arcanaInfo.description,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
