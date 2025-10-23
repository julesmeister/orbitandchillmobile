package com.julesmeister.orbitandchill.util

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable

/**
 * Stability markers to help Compose compiler optimize recomposition
 *
 * These annotations tell Compose that classes are stable/immutable,
 * reducing unnecessary recompositions
 */

@Stable
annotation class StableComposable

@Immutable
annotation class ImmutableData
