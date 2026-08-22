package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

/**
 * Base animated dialog with dismiss animation, blurred background,
 * header bubble with close button, and scrollable content area.
 *
 * Eliminates boilerplate shared across 16+ dialog files.
 *
 * @param onDismiss Called when dialog should be dismissed (after animation completes)
 * @param backgroundColor Color for DialogBlurredBackground
 * @param headerColor Color for the header bubble gradient (defaults to backgroundColor)
 * @param headerContent Content inside the header bubble; receives dismiss lambda and close button tint color
 * @param content Scrollable content area; receives the current visible state for AnimatedBubble coordination
 */
@Composable
fun BaseAnimatedDialog(
    onDismiss: () -> Unit,
    backgroundColor: Color,
    headerColor: Color = backgroundColor,
    headerContent: @Composable RowScope.(onClose: () -> Unit, closeButtonTint: Color) -> Unit,
    content: @Composable ColumnScope.(visible: Boolean) -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    fun dismissWithAnimation() { visible = false }
    LaunchedEffect(visible) {
        if (!visible) {
            kotlinx.coroutines.delay(DialogDimensions.dismissAnimationDuration)
            onDismiss()
        }
    }

    Dialog(
        onDismissRequest = { dismissWithAnimation() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(DialogDimensions.widthFraction)
                .fillMaxHeight(DialogDimensions.heightFraction)
        ) {
            DialogBlurredBackground(color = backgroundColor)

            Column(modifier = Modifier.fillMaxSize()) {
                // Header bubble
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(DialogDimensions.headerOuterPadding)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    headerColor.copy(alpha = 0.95f),
                                    headerColor.copy(alpha = 0.85f)
                                )
                            ),
                            shape = RoundedCornerShape(DialogDimensions.headerCornerRadius)
                        )
                        .padding(DialogDimensions.headerInnerPadding)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        headerContent(
                            { dismissWithAnimation() },
                            OrbitWhite
                        )
                    }
                }

                // Scrollable content
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(
                            horizontal = DialogDimensions.contentHorizontalPadding,
                            vertical = DialogDimensions.contentVerticalPadding
                        ),
                    verticalArrangement = Arrangement.spacedBy(DialogDimensions.bubbleSpacing)
                ) {
                    content(visible)
                    Spacer(modifier = Modifier.height(DialogDimensions.bottomSpacing))
                }
            }
        }
    }
}

/**
 * Standard close button for dialog headers.
 * Renders a circular semi-transparent button with an X icon.
 */
@Composable
fun DialogCloseButton(
    onClick: () -> Unit,
    tint: Color = OrbitWhite,
    backgroundColor: Color = OrbitWhite.copy(alpha = OrbitAlphaTint)
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = backgroundColor
    ) {
        Icon(
            imageVector = Icons.Default.Close,
            contentDescription = "Close",
            tint = tint,
            modifier = Modifier.padding(DialogDimensions.closeButtonPadding)
        )
    }
}
