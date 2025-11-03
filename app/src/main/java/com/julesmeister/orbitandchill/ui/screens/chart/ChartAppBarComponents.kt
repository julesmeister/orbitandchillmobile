package com.julesmeister.orbitandchill.ui.screens.chart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.PersonSelector
import com.julesmeister.orbitandchill.viewmodel.ChartUiState

/**
 * Chart app bar actions for tablet - shows all buttons inline
 */
@Composable
fun ChartAppBarActionsTablet(
    chartUiState: ChartUiState,
    persons: List<com.julesmeister.orbitandchill.data.Person>,
    selectedPerson: com.julesmeister.orbitandchill.data.Person?,
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onPersonSelected: (com.julesmeister.orbitandchill.data.Person) -> Unit,
    onRefreshChart: () -> Unit,
    onExportPdf: () -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // PDF export button - only show when chart is loaded
        if (chartUiState is ChartUiState.Success) {
            IconButton(onClick = onExportPdf) {
                Icon(
                    imageVector = Icons.Default.PictureAsPdf,
                    contentDescription = "Export to PDF",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Refresh button - only show when chart is loaded
        if (chartUiState is ChartUiState.Success) {
            IconButton(onClick = onRefreshChart) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Refresh chart",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        // Person selector dropdown
        PersonSelector(
            persons = persons,
            selectedPerson = selectedPerson,
            expanded = expanded,
            onExpandChange = onExpandChange,
            onPersonSelected = onPersonSelected
        )
    }
}

/**
 * Chart app bar actions for mobile - shows person selector + custom overflow menu as split button
 */
@Composable
fun ChartAppBarActionsMobile(
    chartUiState: ChartUiState,
    persons: List<com.julesmeister.orbitandchill.data.Person>,
    selectedPerson: com.julesmeister.orbitandchill.data.Person?,
    personSelectorExpanded: Boolean,
    onPersonSelectorExpandChange: (Boolean) -> Unit,
    onPersonSelected: (com.julesmeister.orbitandchill.data.Person) -> Unit,
    moreMenuExpanded: Boolean,
    onMoreMenuExpandChange: (Boolean) -> Unit,
    onRefreshChart: () -> Unit,
    onExportPdf: () -> Unit
) {
    // Split button design - merges PersonSelector and overflow menu with subtle gap
    Row(
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(end = 16.dp)
    ) {
        // Person selector dropdown (left side)
        PersonSelector(
            persons = persons,
            selectedPerson = selectedPerson,
            expanded = personSelectorExpanded,
            onExpandChange = onPersonSelectorExpandChange,
            onPersonSelected = onPersonSelected,
            modifier = Modifier.padding(end = 0.dp) // Remove default padding for tight spacing
        )

        // Custom overflow menu (right side) - only show when chart is loaded
        if (chartUiState is ChartUiState.Success) {
            CustomOverflowMenu(
                expanded = moreMenuExpanded,
                onExpandChange = onMoreMenuExpandChange,
                onExportPdf = onExportPdf,
                onRefreshChart = onRefreshChart
            )
        }
    }
}

/**
 * Custom overflow menu styled to match PersonSelector (right side of split button)
 */
@Composable
private fun CustomOverflowMenu(
    expanded: Boolean,
    onExpandChange: (Boolean) -> Unit,
    onExportPdf: () -> Unit,
    onRefreshChart: () -> Unit
) {
    Box {
        // Trigger button - styled to match PersonSelector for cohesive split button look
        FilledTonalButton(
            onClick = { onExpandChange(true) },
            modifier = Modifier.height(40.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
            shape = RoundedCornerShape(20.dp)
        ) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "More options",
                modifier = Modifier.size(20.dp)
            )
        }

        // Custom styled dropdown menu
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandChange(false) },
            offset = DpOffset(x = 0.dp, y = 4.dp),
            modifier = Modifier
                .widthIn(min = 200.dp)
                .background(
                    color = androidx.compose.ui.graphics.Color(0xFF1C1B1F),
                    shape = RoundedCornerShape(20.dp)
                ),
            shape = RoundedCornerShape(20.dp)
        ) {
            // Export to PDF option
            DropdownMenuItem(
                text = {
                    Text(
                        text = "Export to PDF",
                        fontWeight = FontWeight.Medium,
                        color = androidx.compose.ui.graphics.Color(0xFFE6E1E5)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.PictureAsPdf,
                        contentDescription = null,
                        tint = androidx.compose.ui.graphics.Color(0xFF938F99),
                        modifier = Modifier.size(22.dp)
                    )
                },
                onClick = {
                    onExpandChange(false)
                    onExportPdf()
                },
                colors = MenuDefaults.itemColors(
                    textColor = androidx.compose.ui.graphics.Color(0xFFE6E1E5)
                ),
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 4.dp)
                    .clip(RoundedCornerShape(14.dp)),
                contentPadding = PaddingValues(
                    horizontal = 16.dp,
                    vertical = 14.dp
                )
            )

            // Refresh Chart option
            DropdownMenuItem(
                text = {
                    Text(
                        text = "Refresh Chart",
                        fontWeight = FontWeight.Medium,
                        color = androidx.compose.ui.graphics.Color(0xFFE6E1E5)
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        tint = androidx.compose.ui.graphics.Color(0xFF938F99),
                        modifier = Modifier.size(22.dp)
                    )
                },
                onClick = {
                    onExpandChange(false)
                    onRefreshChart()
                },
                colors = MenuDefaults.itemColors(
                    textColor = androidx.compose.ui.graphics.Color(0xFFE6E1E5)
                ),
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 4.dp)
                    .clip(RoundedCornerShape(14.dp)),
                contentPadding = PaddingValues(
                    horizontal = 16.dp,
                    vertical = 14.dp
                )
            )
        }
    }
}
