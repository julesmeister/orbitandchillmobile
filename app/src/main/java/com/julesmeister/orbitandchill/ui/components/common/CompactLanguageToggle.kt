package com.julesmeister.orbitandchill.ui.components.common

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun CompactLanguageToggle(
    showChinese: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onToggle(!showChinese) }
            .background(
                if (showChinese) Color(0xFF10B981) else MaterialTheme.colorScheme.surfaceVariant
            )
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = "中文",
            style = MaterialTheme.typography.labelSmall,
            color = if (showChinese) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (showChinese) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = "|",
            style = MaterialTheme.typography.labelSmall,
            color = if (showChinese) Color(0xFFA7F3D0) else MaterialTheme.colorScheme.outline
        )
        Text(
            text = "EN",
            style = MaterialTheme.typography.labelSmall,
            color = if (!showChinese) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (!showChinese) FontWeight.Bold else FontWeight.Normal
        )
    }
}
