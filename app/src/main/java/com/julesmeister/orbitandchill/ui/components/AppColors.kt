package com.julesmeister.orbitandchill.ui.components

import androidx.compose.ui.graphics.Color

/**
 * App Color Schemes - Shared color constants
 * Provides consistent color palettes for gradients and bubbles across the app
 */
object AppColors {
    // Person selector gradients
    val Person1Gradient = listOf(
        Color(0xFFE3F2FD), // Light blue
        Color(0xFFF3E5F5)  // Light purple
    )

    val Person2Gradient = listOf(
        Color(0xFFFCE4EC), // Light pink
        Color(0xFFFFF3E0)  // Light orange
    )

    // Info bubble colors
    val BlueBubble = Color(0xFF1976D2)
    val PurpleBubble = Color(0xFF7B1FA2)
    val RedBubble = Color(0xFFD32F2F)
    val GreenBubble = Color(0xFF388E3C)
    val OrangeBubble = Color(0xFFFF9800)
    val TealBubble = Color(0xFF00897B)

    // Zodiac text color (used on colored zodiac backgrounds)
    val ZodiacText = Color(0xFF1a1a1a)

    // Sun gold accent
    val SunGold = Color(0xFFFFD700)

    // Score colors (positive/negative indicators)
    val PositiveScore = Color(0xFF15803D)
    val NegativeScore = Color(0xFF991B1B)

    // Force light mode constant
    const val FORCE_LIGHT_MODE = false

    // ── Element Colors ──────────────────────────────────────────────
    object Elements {
        val Fire = Color(0xFFE74C3C)
        val Earth = Color(0xFF27AE60)
        val Air = Color(0xFF3498DB)
        val Water = Color(0xFF9B59B6)

        fun fromName(name: String): Color? = when (name) {
            "Fire" -> Fire; "Earth" -> Earth; "Air" -> Air; "Water" -> Water
            else -> null
        }
    }

    // ── Quality/Modality Colors ─────────────────────────────────────
    object Qualities {
        val Cardinal = Color(0xFFE67E22)
        val Fixed = Color(0xFF16A085)
        val Mutable = Color(0xFFF39C12)

        fun fromName(name: String): Color? = when (name) {
            "Cardinal" -> Cardinal; "Fixed" -> Fixed; "Mutable" -> Mutable
            else -> null
        }
    }

    /**
     * Get element or quality color by name.
     * Useful for badge colors in aspect pattern rows.
     */
    fun getElementOrQualityColor(name: String?): Color? {
        if (name == null) return null
        return Elements.fromName(name) ?: Qualities.fromName(name)
    }

    // ── Planet Colors ───────────────────────────────────────────────
    object Planets {
        val Sun = Color(0xFFFF8C00)
        val Moon = Color(0xFFC0C0C0)
        val Mercury = Color(0xFFFFA500)
        val Venus = Color(0xFFFF69B4)
        val Mars = Color(0xFFFF4500)
        val Jupiter = Color(0xFF9932CC)
        val Saturn = Color(0xFF8B4513)
        val Uranus = Color(0xFF4169E1)
        val Neptune = Color(0xFF4682B4)
        val Pluto = Color(0xFF8B0000)
        val Lilith = Color(0xFF800080)
        val Chiron = Color(0xFF228B22)
        val NorthNode = Color(0xFF4682B4)
        val SouthNode = Color(0xFF708090)
        val PartOfFortune = Color(0xFFDAA520)
        val Vertex = Color(0xFFDC143C)

        fun fromName(planetName: String): Color = when (planetName.lowercase()) {
            "sun" -> Sun; "moon" -> Moon; "mercury" -> Mercury
            "venus" -> Venus; "mars" -> Mars; "jupiter" -> Jupiter
            "saturn" -> Saturn; "uranus" -> Uranus; "neptune" -> Neptune
            "pluto" -> Pluto; "lilith" -> Lilith; "chiron" -> Chiron
            "northnode" -> NorthNode; "southnode" -> SouthNode
            "partoffortune" -> PartOfFortune; "vertex" -> Vertex
            else -> Color(0xFF333333)
        }
    }

    // ── House Colors ────────────────────────────────────────────────
    object Houses {
        val Angular = Color(0xFF991B1B)    // Houses 1, 5, 9 - Red
        val Succedent = Color(0xFF15803D)  // Houses 2, 6, 10 - Green
        val Cadent = Color(0xFF1E40AF)     // Houses 3, 7, 11 - Blue
        val Closing = Color(0xFFB45309)    // Houses 4, 8, 12 - Orange

        fun fromHouseNumber(houseNumber: Int): Color = when ((houseNumber - 1) % 4) {
            0 -> Angular; 1 -> Succedent; 2 -> Cadent; 3 -> Closing
            else -> Color(0xFF6B21A8)
        }
    }

    // ── Bubble Background Colors ──────────────────────────────────────
    object Bubbles {
        val LightGray = Color(0xFFF8F9FA)
        val LightBlue = Color(0xFFDBEAFE)
        val LightGreen = Color(0xFFD4F4DD)
        val LightTeal = Color(0xFFD1FAE5)
        val MintGreen = Color(0xFFDCFCE7)
        val PaleGreen = Color(0xFFE8F5E9)
        val LightPink = Color(0xFFFCE7F3)
        val LightPurple = Color(0xFFF3E8FF)
        val PalePurple = Color(0xFFF5F3FF)
        val LightLavender = Color(0xFFE9D5FF)
        val LightOrange = Color(0xFFFFE4D6)
        val LightYellow = Color(0xFFFFF9E6)
        val WarmWhite = Color(0xFFFFFBF5)
        val OffWhite = Color(0xFFF5F5F5)
    }

    // ── Dignity Colors (background, text pairs) ─────────────────────
    object Dignities {
        val Domicile = Color(0xFF15803D)
        val DomicileBg = Color(0xFF86EFAC)
        val DomicileText = Color(0xFF14532D)
        val Exaltation = Color(0xFF1E40AF)
        val ExaltationBg = Color(0xFF93C5FD)
        val ExaltationText = Color(0xFF1E3A8A)
        val Detriment = Color(0xFFB45309)
        val DetrimentBg = Color(0xFFFFC966)
        val DetrimentText = Color(0xFF78350F)
        val Fall = Color(0xFF991B1B)
        val FallBg = Color(0xFFFF9999)
        val FallText = Color(0xFF7F1D1D)
        val NoDignity = Color(0xFF6B21A8)
        val RetrogradeBg = Color(0xFFD8B4FE)
        val RetrogradeText = Color(0xFF581C87)
        val NeutralBg = Color(0xFFE5E7EB)
        val NeutralText = Color(0xFF6B7280)

        // Dark mode variants
        val DomicileDark = Color(0xFF15803D)
        val DomicileDarkText = Color(0xFFBBF7D0)
        val ExaltationDark = Color(0xFF1E40AF)
        val ExaltationDarkText = Color(0xFFBFDBFE)
        val DetrimentDark = Color(0xFFB45309)
        val DetrimentDarkText = Color(0xFFFFE4B5)
        val FallDark = Color(0xFF991B1B)
        val FallDarkText = Color(0xFFFFB3BA)
        val RetrogradeDark = Color(0xFF6B21A8)
        val RetrogradeDarkText = Color(0xFFE9D5FF)
        val NeutralDark = Color(0xFF374151)
        val NeutralDarkText = Color(0xFF9CA3AF)
    }
}
