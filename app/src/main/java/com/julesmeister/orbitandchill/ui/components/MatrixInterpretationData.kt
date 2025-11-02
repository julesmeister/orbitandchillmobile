package com.julesmeister.orbitandchill.ui.components

import com.julesmeister.orbitandchill.data.MatrixCalculation
import java.time.LocalDate
import java.time.Period

/**
 * Data class for interpretations - now supports multiple arcana numbers for merged sections
 */
data class InterpretationSection(
    val positions: List<String>,
    val title: String,
    val arcanaNumbers: List<Pair<Int, String>>, // List of (arcana number, emoji)
    val subtitle: String? = null
)

/**
 * Generate all interpretation sections from matrix calculation
 * If birthDate is provided, includes current age energy section at the top
 * Returns immutable list for Compose stability
 */
fun getMatrixInterpretations(matrix: MatrixCalculation, birthDate: LocalDate? = null): List<InterpretationSection> {
    return buildList {

        // Add current age energy section if birth date is provided
        if (birthDate != null) {
            val currentAge = Period.between(birthDate, LocalDate.now()).years
            val ageBracket = getAgeBracket(currentAge)
            val ageArcana = matrix.ageDestinyMap[ageBracket]

            if (ageArcana != null) {
                add(
                    InterpretationSection(
                        listOf("CurrentAge"),
                        "Your Current Energy",
                        listOf(ageArcana to "🎂"),
                        "Age $currentAge - What's Happening Now"
                    )
                )
            }
        }

        // Add all core interpretation sections
        addAll(listOf(
        // Core Identity - Base Points
        InterpretationSection(
            listOf("A"), "Natural Character",
            listOf(matrix.basePoints.aPoint to "🌅"),
            "Day of Birth Energy"
        ),
        InterpretationSection(
            listOf("B"), "Emotional Nature",
            listOf(matrix.basePoints.bPoint to "🌙"),
            "Month of Birth Energy"
        ),
        InterpretationSection(
            listOf("C"), "Life Purpose",
            listOf(matrix.basePoints.cPoint to "⭐"),
            "Year of Birth Energy"
        ),
        InterpretationSection(
            listOf("D"), "Life Lessons",
            listOf(matrix.basePoints.dPoint to "♻️"),
            "Karmic Challenges"
        ),

        // Center & Core
        InterpretationSection(
            listOf("E"), "Comfort Zone",
            listOf(matrix.centerPoints.ePoint to "💎"),
            "Personal Center"
        ),
        InterpretationSection(
            listOf("J"), "Past Life Mistakes",
            listOf(matrix.centerPoints.jPoint to "🔮"),
            "Karmic Patterns to Release"
        ),

        // Ancestral & Karmic Lines - MERGED SECTIONS
        InterpretationSection(
            listOf("F", "F1", "F2"), "Father's Lineage",
            listOf(
                matrix.straightSquare.fPoint to "👨",
                matrix.additionalPositions.f1Point to "👨‍👦",
                matrix.additionalPositions.f2Point to "👨‍👧"
            ),
            "Paternal Gifts & Talents"
        ),
        InterpretationSection(
            listOf("G", "G1", "G2"), "Mother's Lineage",
            listOf(
                matrix.straightSquare.gPoint to "👩",
                matrix.additionalPositions.g1Point to "👩‍👦",
                matrix.additionalPositions.g2Point to "👩‍👧"
            ),
            "Maternal Gifts & Talents"
        ),
        InterpretationSection(
            listOf("H", "H1", "H2"), "Material Karma",
            listOf(
                matrix.straightSquare.hPoint to "💰",
                matrix.additionalPositions.h1Point to "💎",
                matrix.additionalPositions.h2Point to "💸"
            ),
            "Wealth & Abundance Lessons"
        ),
        InterpretationSection(
            listOf("I", "I1", "I2"), "Spiritual Mission",
            listOf(
                matrix.straightSquare.iPoint to "🙏",
                matrix.additionalPositions.i1Point to "🕉️",
                matrix.additionalPositions.i2Point to "☮️"
            ),
            "Soul's Purpose & Divine Task"
        ),

        // Inner Circle - Key Life Areas
        InterpretationSection(
            listOf("Heart"), "Heart's Desire",
            listOf(matrix.innerCircle.heart to "❤️"),
            "Power of Ancestors"
        ),
        InterpretationSection(
            listOf("Talent"), "Natural Talents",
            listOf(matrix.innerCircle.talent to "✨"),
            "Innate Abilities"
        ),
        InterpretationSection(
            listOf("Guard"), "Future Children",
            listOf(matrix.innerCircle.guard to "🛡️"),
            "Guardian Energy"
        ),
        InterpretationSection(
            listOf("Earth Purpose"), "Material Goals",
            listOf(matrix.innerCircle.earthPurpose to "🌍"),
            "Earthly Purpose"
        ),

        // Money & Career
        InterpretationSection(
            listOf("N"), "Past Life Wealth",
            listOf(matrix.additionalPositions.nPoint to "💵"),
            "Previous Incarnation Income"
        ),
        InterpretationSection(
            listOf("L"), "Work-Life Harmony",
            listOf(matrix.additionalPositions.lPoint to "⚖️"),
            "Career Balance"
        ),
        InterpretationSection(
            listOf("K"), "Money Flow",
            listOf(matrix.additionalPositions.kPoint to "💸"),
            "Income Streams & Abundance"
        ),
        InterpretationSection(
            listOf("Q"), "Money Mindset",
            listOf(matrix.additionalPositions.qPoint to "🧠"),
            "Past Life Financial Beliefs"
        ),

        // Love & Relationships
        InterpretationSection(
            listOf("M"), "Love Formula",
            listOf(matrix.additionalPositions.mPoint to "💕"),
            "Ingredients for Relationship Success"
        ),
        InterpretationSection(
            listOf("V"), "Sexual Energy",
            listOf(matrix.additionalPositions.vPoint to "🔥"),
            "Intimacy & Passion"
        ),

        // Self Expression & Growth
        InterpretationSection(
            listOf("T"), "Creative Expression",
            listOf(matrix.additionalPositions.tPoint to "🎭"),
            "How You Show Up in the World"
        ),
        InterpretationSection(
            listOf("O"), "Parenting Style",
            listOf(matrix.additionalPositions.oPoint to "👶"),
            "Your Role as a Parent"
        ),
        InterpretationSection(
            listOf("P"), "Higher Self",
            listOf(matrix.additionalPositions.pPoint to "🌟"),
            "Spiritual Potential"
        ),
        InterpretationSection(
            listOf("R"), "Life Foundation",
            listOf(matrix.additionalPositions.rPoint to "🏗️"),
            "Present Life Task"
        )
        ))
    }
}

/**
 * Lookup table for age to bracket code mapping (O(1) access)
 * Covers ages 0-100, with repeating pattern after 79
 */
private val AGE_BRACKET_LOOKUP = intArrayOf(
    // Ages 0-9
    1,  // 0
    1, 1,  // 1-2
    2,  // 3
    3,  // 4
    4,  // 5
    5, 5,  // 6-7
    6,  // 8
    7,  // 9
    7,  // 10 (transition)
    // Ages 11-19
    8, 8,  // 11-12
    9,  // 13
    10,  // 14
    11,  // 15
    12, 12,  // 16-17
    13,  // 18
    14,  // 19
    14,  // 20 (transition)
    // Ages 21-29
    15, 15,  // 21-22
    16,  // 23
    17,  // 24
    18,  // 25
    19, 19,  // 26-27
    20,  // 28
    21,  // 29
    21,  // 30 (transition)
    // Ages 31-39
    22, 22,  // 31-32
    23,  // 33
    24,  // 34
    25,  // 35
    26, 26,  // 36-37
    27,  // 38
    28,  // 39
    28,  // 40 (transition)
    // Ages 41-49
    29, 29,  // 41-42
    30,  // 43
    31,  // 44
    32,  // 45
    33, 33,  // 46-47
    34,  // 48
    35,  // 49
    35,  // 50 (transition)
    // Ages 51-59
    36, 36,  // 51-52
    37,  // 53
    38,  // 54
    39,  // 55
    40, 40,  // 56-57
    41,  // 58
    42,  // 59
    42,  // 60 (transition)
    // Ages 61-69
    43, 43,  // 61-62
    44,  // 63
    45,  // 64
    46,  // 65
    47, 47,  // 66-67
    48,  // 68
    49,  // 69
    49,  // 70 (transition)
    // Ages 71-79
    50, 50,  // 71-72
    51,  // 73
    52,  // 74
    53,  // 75
    54, 54,  // 76-77
    55,  // 78
    56,  // 79
    // Ages 80+ use bracket 56
    56, 56, 56, 56, 56, 56, 56, 56, 56, 56,  // 80-89
    56, 56, 56, 56, 56, 56, 56, 56, 56, 56   // 90-99
)

/**
 * Map current age to age bracket code (1-56) using O(1) lookup table
 * Based on Matrix of Destiny age progression system
 */
private fun getAgeBracket(age: Int): Int {
    return when {
        age < 0 -> 1  // Negative ages default to first bracket
        age < AGE_BRACKET_LOOKUP.size -> AGE_BRACKET_LOOKUP[age]
        else -> 56  // Ages 100+ use last bracket
    }
}
