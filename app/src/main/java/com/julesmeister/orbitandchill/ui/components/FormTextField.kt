package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.theme.OutfitFamily

@Composable
fun FormTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    helperText: String? = null,
    icon: ImageVector? = null,
    onIconClick: (() -> Unit)? = null,
    iconContentDescription: String? = null,
    trailingIcon: ImageVector? = null,
    onTrailingIconClick: (() -> Unit)? = null,
    trailingIconContentDescription: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    isError: Boolean = false,
    errorText: String? = null,
    singleLine: Boolean = true,
    maxLines: Int = if (singleLine) 1 else Int.MAX_VALUE
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val borderColor by animateColorAsState(
        targetValue = when {
            isError -> OrbitError
            isFocused -> OrbitPrimary
            else -> OrbitTransparent
        },
        animationSpec = tween(200),
        label = "border",
    )

    Column(modifier = modifier.fillMaxWidth()) {
        // Label
        Text(
            text = label,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = OrbitOnSurfaceVariant,
        )
        Spacer(modifier = Modifier.height(6.dp))

        // Input field with Lotel-style background and animated border
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(OrbitFormFieldBg)
                .border(1.5.dp, borderColor, RoundedCornerShape(14.dp)),
            textStyle = TextStyle(
                fontSize = 16.sp,
                color = OrbitOnSurface,
            ),
            singleLine = singleLine,
            maxLines = maxLines,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            visualTransformation = visualTransformation,
            interactionSource = interactionSource,
            cursorBrush = SolidColor(OrbitPrimary),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            start = if (icon != null && trailingIcon != null) 12.dp else 16.dp,
                            end = 14.dp,
                            top = 14.dp,
                            bottom = 14.dp,
                        ),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(modifier = Modifier.weight(1f)) {
                            if (value.isEmpty() && placeholder.isNotEmpty()) {
                                Text(
                                    text = placeholder,
                                    fontFamily = OutfitFamily,
                                    fontSize = 16.sp,
                                    color = OrbitOnSurfaceVariantMuted,
                                )
                            }
                            innerTextField()
                        }

                        // Icon inside decorationBox for perfect centering
                        if (icon != null) {
                            IconButton(
                                onClick = { onIconClick?.invoke() },
                                enabled = onIconClick != null,
                                modifier = Modifier.size(24.dp),
                                colors = IconButtonDefaults.iconButtonColors(
                                    contentColor = OrbitOnSurfaceVariantMuted,
                                    disabledContentColor = OrbitOnSurfaceVariantMuted
                                )
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = iconContentDescription,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        if (icon != null && trailingIcon != null) {
                            Spacer(modifier = Modifier.width(6.dp))
                        }
                        if (trailingIcon != null) {
                            IconButton(
                                onClick = { onTrailingIconClick?.invoke() },
                                enabled = onTrailingIconClick != null,
                                modifier = Modifier.size(24.dp),
                                colors = IconButtonDefaults.iconButtonColors(
                                    contentColor = OrbitOnSurfaceVariantMuted,
                                    disabledContentColor = OrbitOnSurfaceVariantMuted
                                )
                            ) {
                                Icon(
                                    imageVector = trailingIcon,
                                    contentDescription = trailingIconContentDescription,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            },
        )

        // Helper or error text
        if (isError && errorText != null) {
            Text(
                text = errorText,
                fontSize = 12.sp,
                color = OrbitError,
                modifier = Modifier.padding(top = 6.dp, start = 4.dp),
            )
        } else if (helperText != null) {
            Text(
                text = helperText,
                fontSize = 12.sp,
                color = OrbitOnSurfaceVariantHelper,
                modifier = Modifier.padding(top = 6.dp, start = 4.dp),
            )
        }
    }
}
