package com.julesmeister.orbitandchill.ui.components.chart

/**
 * Transit chart rendering functions for bi-wheel charts
 *
 * This file re-exports all transit rendering components from modular files:
 * - TransitRingDrawing.kt - Ring circles and labels
 * - TransitHouseDrawing.kt - House cusp lines and numbers
 * - TransitPlanetDrawing.kt - Planet markers, ticks, and labels
 * - TransitAspectDrawing.kt - Transit-to-natal and transit-to-transit aspect lines
 * - SynastryDrawing.kt - Synastry-specific rendering
 *
 * All functions are extension functions on DrawScope and are available via same package.
 * Import from this file or from specific component files as needed.
 */

// All transit rendering functions are now in modular files:
// - drawTransitRingCircles() → TransitRingDrawing.kt
// - drawRingLabels() → TransitRingDrawing.kt
// - drawTransitHouseCuspLines() → TransitHouseDrawing.kt
// - drawSynastryHouseCuspLines() → TransitHouseDrawing.kt
// - drawTransitPlanets() → TransitPlanetDrawing.kt
// - drawTransitPlanetTicks() → TransitPlanetDrawing.kt
// - drawTransitPlanetLabels() → TransitPlanetDrawing.kt
// - drawTransitAspectLines() → TransitAspectDrawing.kt
// - drawTransitToTransitAspectLines() → TransitAspectDrawing.kt
// - drawSynastryPlanets() → SynastryDrawing.kt
// - drawSynastryPlanetTicks() → SynastryDrawing.kt
// - drawSynastryPlanetLabels() → SynastryDrawing.kt
//
// Since all files are in the same package (com.julesmeister.orbitandchill.ui.components.chart),
// no re-exports are needed - functions are automatically available when importing the package.
