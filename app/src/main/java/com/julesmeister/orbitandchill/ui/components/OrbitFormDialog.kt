package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

// Shared dialog colors matching Lotel style
val OrbitFormDialogBg = OrbitDialogSurface
val OrbitFormFieldBg = OrbitDialogFieldBg
val OrbitFormButtonBarBg = OrbitDialogSurfaceElevated

/**
 * Reusable form dialog matching Lotel's clean, rounded design.
 * Header with accent background, scrollable form body, pill-shaped button bar.
 */
@Composable
fun OrbitFormDialog(
    title: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    confirmLabel: String = "Save",
    dismissLabel: String = "Cancel",
    onDelete: (() -> Unit)? = null,
    deleteLabel: String = "Delete",
    icon: ImageVector? = null,
    isLoading: Boolean = false,
    confirmEnabled: Boolean = true,
    headerExtra: @Composable (() -> Unit)? = null,
    snackbarHostState: SnackbarHostState? = null,
    content: @Composable () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .wrapContentHeight()
                .heightIn(max = 640.dp),
            shape = RoundedCornerShape(OrbitRadius24),
            color = OrbitFormDialogBg,
            tonalElevation = OrbitSpace6,
        ) {
            Box {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Header
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(OrbitDialogHeaderTint)
                            .padding(horizontal = OrbitSpace24)
                            .padding(top = OrbitSpace24, bottom = OrbitSpace20),
                        horizontalAlignment = if (icon != null) Alignment.CenterHorizontally
                        else Alignment.Start,
                    ) {
                        if (icon != null) {
                            Box(
                                modifier = Modifier
                                    .size(OrbitIcon48)
                                    .clip(RoundedCornerShape(OrbitRadius14))
                                    .background(OrbitWhite80),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    icon, null,
                                    tint = OrbitPrimary,
                                    modifier = Modifier.size(OrbitIcon24),
                                )
                            }
                            Spacer(modifier = Modifier.height(OrbitSpace12))
                        }
                        Text(
                            text = title,
                            fontSize = OrbitText20,
                            fontWeight = FontWeight.Bold,
                            color = OrbitOnSurface,
                        )
                        if (headerExtra != null) {
                            Spacer(modifier = Modifier.height(OrbitSpace8))
                            headerExtra()
                        }
                    }

                    // Form fields
                    Column(
                        modifier = Modifier
                            .weight(1f, fill = false)
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = OrbitSpace24)
                            .padding(top = OrbitSpace20, bottom = OrbitSpace20),
                        verticalArrangement = Arrangement.spacedBy(OrbitSpace16),
                    ) {
                        if (snackbarHostState != null) {
                            SnackbarHost(
                                hostState = snackbarHostState,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        content()
                    }

                    // Button bar
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(OrbitFormButtonBarBg)
                            .padding(horizontal = OrbitSpace16, vertical = OrbitSpace14),
                        horizontalArrangement = Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (onDelete != null) {
                            TextButton(onClick = onDelete) {
                                Text(
                                    deleteLabel,
                                    color = OrbitError,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                            Spacer(modifier = Modifier.weight(1f))
                        }

                        Button(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(OrbitRadiusPill),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = OrbitFormFieldBg,
                                contentColor = OrbitOnSurfaceVariant,
                            ),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                        ) {
                            Text(dismissLabel, fontWeight = FontWeight.Medium)
                        }
                        Spacer(modifier = Modifier.width(OrbitSpace10))
                        Button(
                            onClick = onConfirm,
                            enabled = confirmEnabled && !isLoading,
                            shape = RoundedCornerShape(OrbitRadiusPill),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = OrbitPrimary,
                                contentColor = OrbitWhite,
                                disabledContainerColor = OrbitPrimaryDisabled,
                                disabledContentColor = OrbitWhite70,
                            ),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp),
                        ) {
                            if (isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(OrbitIcon16),
                                    strokeWidth = 2.dp,
                                    color = OrbitWhite,
                                )
                            } else {
                                Text(
                                    confirmLabel,
                                    fontWeight = FontWeight.SemiBold,
                                    color = OrbitWhite,
                                )
                            }
                        }
                    }
                }

                if (isLoading) {
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(OrbitDialogScrim),
                    )
                }
            }
        }
    }
}
