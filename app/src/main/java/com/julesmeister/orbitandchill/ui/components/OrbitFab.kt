package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/** Small white squircle FAB with a translucent surface container, soft shadow,
 *  and OrbitPrimary icon tint — matching the BackToTopButton visual style exactly. */
@Composable
fun OrbitFab(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = OrbitPrimary,
    content: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(OrbitRadius12)
    SmallFloatingActionButton(
        onClick = onClick,
        modifier = modifier
            .shadow(
                elevation = 2.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.08f),
                spotColor = Color.Black.copy(alpha = 0.08f),
            ),
        shape = shape,
        elevation = FloatingActionButtonDefaults.elevation(0.dp, 0.dp, 0.dp, 0.dp),
        containerColor = containerColor.copy(alpha = 0.85f),
        contentColor = contentColor,
        content = { Box(Modifier.padding(OrbitSpace4)) { content() } }
    )
}
