package com.julesmeister.orbitandchill.service

/**
 * Constants and interpretation data for Matrix of Destiny compatibility
 */
object MatrixCompatibilityConstants {

    /**
     * Arcana names for display
     */
    val ARCANA_NAMES = mapOf(
        1 to "The Magician",
        2 to "The High Priestess",
        3 to "The Empress",
        4 to "The Emperor",
        5 to "The Hierophant",
        6 to "The Lovers",
        7 to "The Chariot",
        8 to "Strength",
        9 to "The Hermit",
        10 to "Wheel of Fortune",
        11 to "Justice",
        12 to "The Hanged Man",
        13 to "Death",
        14 to "Temperance",
        15 to "The Devil",
        16 to "The Tower",
        17 to "The Star",
        18 to "The Moon",
        19 to "The Sun",
        20 to "Judgment",
        21 to "The World",
        22 to "The Fool"
    )

    /**
     * Complementary arcana pairs that work well together
     */
    val COMPLEMENTARY_PAIRS = setOf(
        1 to 22, 2 to 14, 3 to 6, 4 to 8,
        5 to 15, 7 to 13, 9 to 18, 10 to 19,
        11 to 21, 12 to 17, 16 to 20
    )

    /**
     * Score thresholds for different compatibility levels
     */
    const val EXCELLENT_THRESHOLD = 90
    const val GOOD_THRESHOLD = 80
    const val MODERATE_THRESHOLD = 70
    const val FAIR_THRESHOLD = 60

    /**
     * Score for each match type
     */
    const val IDENTICAL_SCORE = 95
    const val COMPLEMENTARY_SCORE = 85
    const val NEUTRAL_SCORE = 70
    const val CHALLENGING_SCORE = 50
}
