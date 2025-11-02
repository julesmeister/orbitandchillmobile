package com.julesmeister.orbitandchill.data

import androidx.compose.ui.graphics.Color

/**
 * Data models for Matrix of Destiny calculations
 * Based on Russian Matrix of Destiny system by Natalia Ladini (2006)
 */

/**
 * Represents a single arcana with its properties
 */
data class ArcanaInfo(
    val number: Int,
    val name: String,
    val description: String,
    val color: Color
)

/**
 * Represents the base points calculated from birth date
 */
data class BaseMatrixPoints(
    val aPoint: Int,  // Day energy (reduced)
    val bPoint: Int,  // Month energy (reduced)
    val cPoint: Int,  // Year energy (reduced)
    val dPoint: Int   // Karmic number
)

/**
 * Represents the straight square (ancestral) points
 */
data class StraightSquare(
    val fPoint: Int,  // Past Heritage (A + B)
    val gPoint: Int,  // Talents (B + C)
    val hPoint: Int,  // Material Karma (C + D)
    val iPoint: Int   // Spiritual Task (D + A)
)

/**
 * Represents the center points
 */
data class CenterPoints(
    val ePoint: Int,  // Personal Center (A + B + C + D)
    val jPoint: Int   // Family Center (F + G + H + I)
)

/**
 * Represents inner circle elements - matches React implementation
 */
data class InnerCircleElements(
    val heart: Int,           // Heart/Wishes (E + G)
    val talent: Int,          // Talent (G)
    val guard: Int,           // Guard/Blockage (A + E)
    val earthPurpose: Int,    // Earth Purpose (A + C)
    val skyPurpose: Int       // Sky Purpose (B + D)
)

/**
 * Additional inner positions - matching React's positions object
 */
data class AdditionalPositions(
    val nPoint: Int,  // Past Life Income (C + E)
    val lPoint: Int,  // Work Life Balance (J + N)
    val mPoint: Int,  // Ingredients for Love (L + N)
    val kPoint: Int,  // Income Streams (J + L)
    val qPoint: Int,  // Past Life Money Mindset (N + C)
    val rPoint: Int,  // Present Life Task (J + D)
    val sPoint: Int,  // (A + E)
    val tPoint: Int,  // Self Expression (B + E)
    val oPoint: Int,  // As a Parent (A + S)
    val pPoint: Int,  // Higher Self (B + T)
    val uPoint: Int,  // (F + G + H + I)
    val vPoint: Int,  // Sexuality (E + U)
    val wPoint: Int,  // (S + E)
    val xPoint: Int,  // (T + E)
    val f1Point: Int, // Dad's Talents (F + U)
    val f2Point: Int, // Dad's Talents inner (F + F1)
    val g1Point: Int, // Mom's Talents (G + U)
    val g2Point: Int, // Mom's Talents inner (G + G1)
    val h1Point: Int, // Mom's Karma (I + U)
    val h2Point: Int, // Mom's Karma inner (I + H1)
    val i1Point: Int, // Dad's Karma (H + U)
    val i2Point: Int  // Dad's Karma inner (H + I1)
)

/**
 * Represents the karmic tail
 */
data class KarmicTail(
    val d1: Int,  // Paternal karma (day + month)
    val d2: Int,  // Combined karma (day + d1)
    val d: Int    // Core day energy
)

/**
 * Represents a single age bracket
 */
data class AgeBracket(
    val code: Int,       // Age code (1-56 for 8 connections × 7 brackets)
    val display: String  // Display format (e.g., "1-2.5", "2.5-3.5")
)

/**
 * Represents age progression on a connection line
 */
data class AgeConnection(
    val from: String,              // Starting position (A, B, C, etc.)
    val to: String,                // Ending position
    val ageBrackets: List<AgeBracket>  // 7 age brackets for this connection
)

/**
 * Complete Matrix of Destiny calculation result
 */
data class MatrixCalculation(
    val day: Int,                     // Original day
    val month: Int,                   // Original month
    val year: Int,                    // Original year summed
    val basePoints: BaseMatrixPoints,
    val straightSquare: StraightSquare,
    val centerPoints: CenterPoints,
    val innerCircle: InnerCircleElements,
    val additionalPositions: AdditionalPositions,  // All additional inner circles
    val karmicTail: KarmicTail,
    val ageConnections: List<AgeConnection>,
    val ageDestinyMap: Map<Int, Int>  // Maps age bracket code to destiny arcana number
)

/**
 * Position in the octagram for rendering
 */
data class MatrixPosition(
    val key: String,      // Position identifier (A, B, C, etc.)
    val x: Float,         // X coordinate
    val y: Float,         // Y coordinate
    val value: Int,       // Arcana number at this position
    val label: String,    // Position label (e.g., "Day Energy")
    val age: Int? = null  // Age label for outer positions
)
