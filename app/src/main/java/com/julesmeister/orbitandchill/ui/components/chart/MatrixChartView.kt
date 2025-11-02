package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.MatrixInterpretationList
import com.julesmeister.orbitandchill.ui.components.MatrixOfDestinyCanvas
import kotlinx.coroutines.CoroutineScope
import java.time.LocalDate

/**
 * Matrix of Destiny chart view with interactive canvas and interpretations
 * Handles scroll-to-position functionality when circles are clicked
 */
@Composable
fun MatrixChartView(
    birthDate: LocalDate,
    scrollState: ScrollState,
    coroutineScope: CoroutineScope,
    modifier: Modifier = Modifier
) {
    // Matrix calculation
    val matrix = remember(birthDate) {
        com.julesmeister.orbitandchill.service.MatrixCalculationService.calculateMatrix(birthDate)
    }

    var scrollToPosition by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Matrix Chart Canvas
        MatrixOfDestinyCanvas(
            birthDate = birthDate,
            modifier = Modifier.fillMaxWidth(),
            onPositionClick = { position ->
                scrollToPosition = position
            }
        )

        // Matrix Interpretations List with scroll control
        MatrixInterpretationList(
            matrix = matrix,
            birthDate = birthDate,
            modifier = Modifier.fillMaxWidth(),
            scrollState = scrollState,
            coroutineScope = coroutineScope,
            scrollToPosition = scrollToPosition,
            onScrollComplete = { scrollToPosition = null }
        )
    }
}
