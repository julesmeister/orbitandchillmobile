package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.OrbitAccent

/**
 * Career Export Button - Self-contained button with export options
 * Includes dropdown menu for PDF and Image export
 */
@Composable
fun CareerExportButton(
    enabled: Boolean,
    onExportPdf: () -> Unit,
    onExportImage: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        IconButton(
            onClick = { if (enabled) expanded = true },
            modifier = Modifier
                .height(40.dp)
                .width(44.dp),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = if (enabled)
                    OrbitAccent.Indigo.copy(alpha = 0.12f)
                else
                    OrbitAccent.Indigo.copy(alpha = 0.06f),
                contentColor = OrbitAccent.Indigo
            ),
            enabled = enabled
        ) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "Export career",
                modifier = Modifier.size(20.dp)
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            offset = DpOffset(x = 0.dp, y = 4.dp),
            modifier = Modifier
                .widthIn(min = 220.dp)
                .clip(RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp)
        ) {
            // Export to PDF
            DropdownMenuItem(
                text = {
                    Text(
                        text = "Export Career to PDF",
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                onClick = {
                    expanded = false
                    onExportPdf()
                },
                colors = MenuDefaults.itemColors(
                    textColor = MaterialTheme.colorScheme.onSurface
                ),
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 4.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
            )

            // Export as Image
            DropdownMenuItem(
                text = {
                    Text(
                        text = "Export Career as Image",
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                onClick = {
                    expanded = false
                    onExportImage()
                },
                colors = MenuDefaults.itemColors(
                    textColor = MaterialTheme.colorScheme.onSurface
                ),
                modifier = Modifier
                    .padding(horizontal = 8.dp, vertical = 4.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
            )
        }
    }
}
