package com.julesmeister.orbitandchill.ui.components.common

import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.Role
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
    CompactToggle(
        option1 = "中文",
        option2 = "EN",
        isOption1Selected = showChinese,
        onToggle = { onToggle(it) }
    )
}

@Composable
fun CompactToggle(
    option1: String,
    option2: String,
    isOption1Selected: Boolean,
    onToggle: (Boolean) -> Unit,
    activeColor: Color = Color(0xFF10B981), // Default emerald green from Bazi
    inactiveColor: Color = MaterialTheme.colorScheme.primary
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(role = Role.Switch) { onToggle(!isOption1Selected) }
            .semantics { stateDescription = if (isOption1Selected) option1 else option2 }
            .background(
                if (isOption1Selected) activeColor else inactiveColor
            )
            .padding(horizontal = 10.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = option1,
            style = MaterialTheme.typography.labelSmall,
            color = if (isOption1Selected) Color.White else Color.White.copy(alpha = 0.7f),
            fontWeight = if (isOption1Selected) FontWeight.Bold else FontWeight.Normal
        )
        Text(
            text = "|",
            style = MaterialTheme.typography.labelSmall,
            color = Color.White.copy(alpha = 0.5f)
        )
        Text(
            text = option2,
            style = MaterialTheme.typography.labelSmall,
            color = if (!isOption1Selected) Color.White else Color.White.copy(alpha = 0.7f),
            fontWeight = if (!isOption1Selected) FontWeight.Bold else FontWeight.Normal
        )
    }
}
