package com.julesmeister.orbitandchill.ui.components.splitbutton

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val MenuItemTextColor = Color(0xFFE6E1E5)
private val MenuItemIconTint = Color(0xFF938F99)

@Composable
internal fun MenuItemText(text: String) {
    Text(
        text = text,
        fontWeight = FontWeight.Medium,
        color = MenuItemTextColor
    )
}

@Composable
internal fun MenuItemIcon(imageVector: ImageVector) {
    Icon(
        imageVector = imageVector,
        contentDescription = null,
        tint = MenuItemIconTint,
        modifier = Modifier.size(22.dp)
    )
}

internal fun Modifier.menuItemModifier(): Modifier =
    this
        .padding(horizontal = 6.dp, vertical = 2.dp)
        .clip(RoundedCornerShape(12.dp))
