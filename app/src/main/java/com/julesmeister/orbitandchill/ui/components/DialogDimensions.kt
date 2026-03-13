package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Standard dimension constants for dialog layouts.
 * Ensures consistent sizing across all dialog components.
 */
object DialogDimensions {
    /** Dialog width as fraction of screen width */
    const val widthFraction: Float = 0.95f
    /** Dialog height as fraction of screen height */
    const val heightFraction: Float = 0.9f

    /** Corner radius for the header bubble */
    val headerCornerRadius: Dp = 32.dp
    /** Outer padding around header bubble */
    val headerOuterPadding: Dp = 16.dp
    /** Inner padding inside header bubble */
    val headerInnerPadding: Dp = 24.dp

    /** Horizontal padding for scrollable content */
    val contentHorizontalPadding: Dp = 16.dp
    /** Vertical padding for scrollable content */
    val contentVerticalPadding: Dp = 8.dp
    /** Vertical spacing between bubbles */
    val bubbleSpacing: Dp = 12.dp

    /** Padding inside close button icon */
    val closeButtonPadding: Dp = 10.dp

    /** Bottom spacer height */
    val bottomSpacing: Dp = 16.dp

    /** Duration for dismiss animation in ms */
    const val dismissAnimationDuration: Long = 300L
}
