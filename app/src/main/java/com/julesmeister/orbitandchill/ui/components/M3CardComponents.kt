package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ── M3 List Card ───────────────────────────────────────────────────────────────

@Composable
fun OrbitListCard(
    modifier: Modifier = Modifier,
    animationDelay: Int = 0,
    shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(20.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val alpha = remember { Animatable(0f) }
    val translationY = remember { Animatable(24f) }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        alpha.animateTo(1f, tween(300))
    }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        translationY.animateTo(0f, spring(stiffness = Spring.StiffnessMediumLow))
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.alpha = alpha.value
                this.translationY = translationY.value
            },
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = OrbitWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Column(modifier = Modifier.padding(vertical = 2.dp)) {
            content()
        }
    }
}

// ── Dashboard Card (with hanging label badge) ────────────────────────────────

@Composable
fun OrbitDashboardCard(
    modifier: Modifier = Modifier,
    label: String? = null,
    labelColor: Color = OrbitPrimaryLabel,
    containerColor: Color = OrbitWhite,
    animationDelay: Int = 0,
    actions: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val alpha = remember { Animatable(0f) }
    val translationY = remember { Animatable(40f) }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        alpha.animateTo(1f, tween(400))
    }
    LaunchedEffect(Unit) {
        kotlinx.coroutines.delay(animationDelay.toLong())
        translationY.animateTo(0f, spring(stiffness = Spring.StiffnessMediumLow))
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.alpha = alpha.value
                this.translationY = translationY.value
            },
    ) {
        val topInset = when {
            actions != null -> 56.dp   // 12dp + 36dp button + 8dp clearance
            label != null -> 36.dp     // label badge height + breathing room
            else -> 0.dp
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        ) {
            Column(
                modifier = Modifier.padding(top = topInset),
            ) {
                content()
            }
        }

        // Top row: hanging label badge at left, action buttons at right
        if (label != null || actions != null) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                if (label != null) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(bottomStart = 10.dp, bottomEnd = 10.dp))
                            .background(labelColor.copy(alpha = OrbitAlphaSubtle))
                            .padding(horizontal = 14.dp, vertical = 6.dp),
                    ) {
                        Text(
                            text = label.uppercase(),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = labelColor,
                            letterSpacing = 0.8.sp,
                        )
                    }
                } else {
                    Spacer(Modifier)
                }

                if (actions != null) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 12.dp, bottom = 12.dp),
                    ) {
                        actions()
                    }
                }
            }
        }
    }
}

// ── Hanging Label Card (themed, no animation) ───────────────────────────────

@Composable
fun HangingLabelCard(
    label: String,
    containerColor: Color,
    modifier: Modifier = Modifier,
    labelColor: Color = MaterialTheme.colorScheme.primary,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val clickModifier = if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier
    Box(modifier = modifier.fillMaxWidth()) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = containerColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        ) {
            Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 44.dp, bottom = 14.dp)) {
                content()
            }
        }
        Box(
            modifier = Modifier
                .then(clickModifier)
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(bottomStart = 10.dp, bottomEnd = 10.dp))
                .background(labelColor.copy(alpha = OrbitAlphaSubtle))
                .padding(horizontal = 14.dp, vertical = 6.dp),
        ) {
            Text(
                text = label.uppercase(),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = labelColor,
                letterSpacing = 0.8.sp,
            )
        }
    }
}
