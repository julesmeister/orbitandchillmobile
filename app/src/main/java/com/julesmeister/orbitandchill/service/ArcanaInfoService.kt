package com.julesmeister.orbitandchill.service

import androidx.compose.ui.graphics.Color
import com.julesmeister.orbitandchill.data.ArcanaInfo

/**
 * Service providing information about the 22 Major Arcana
 * Based on Russian Matrix of Destiny system
 */
object ArcanaInfoService {

    private val arcanaData = listOf(
        ArcanaInfo(
            number = 1,
            name = "Magician",
            description = "Leadership, willpower, confidence, initiative, self-expression",
            color = Color(0xFFF2E356) // Soft yellow/gold
        ),
        ArcanaInfo(
            number = 2,
            name = "High Priestess",
            description = "Intuition, wisdom, patience, inner knowledge, receptivity",
            color = Color(0xFF6BDBFF) // Light blue
        ),
        ArcanaInfo(
            number = 3,
            name = "Empress",
            description = "Creativity, abundance, nurturing, beauty, growth",
            color = Color(0xFF4ADE80) // Soft green
        ),
        ArcanaInfo(
            number = 4,
            name = "Emperor",
            description = "Authority, structure, stability, discipline, control",
            color = Color(0xFFF0E3FF) // Light purple
        ),
        ArcanaInfo(
            number = 5,
            name = "Hierophant",
            description = "Tradition, wisdom, teaching, spiritual guidance, conformity",
            color = Color(0xFFFFFBED) // Cream
        ),
        ArcanaInfo(
            number = 6,
            name = "Lovers",
            description = "Love, relationships, choices, harmony, values",
            color = Color(0xFFFF91E9) // Soft pink
        ),
        ArcanaInfo(
            number = 7,
            name = "Chariot",
            description = "Determination, willpower, victory, direction, control",
            color = Color(0xFFE3D5FF) // Light lavender
        ),
        ArcanaInfo(
            number = 8,
            name = "Strength",
            description = "Courage, inner power, compassion, patience, influence",
            color = Color(0xFFFFC9A3) // Soft peach
        ),
        ArcanaInfo(
            number = 9,
            name = "Hermit",
            description = "Introspection, solitude, wisdom, inner guidance, reflection",
            color = Color(0xFFD4D4D4) // Light gray
        ),
        ArcanaInfo(
            number = 10,
            name = "Wheel of Fortune",
            description = "Cycles, destiny, change, opportunity, turning points",
            color = Color(0xFFB8D8F7) // Sky blue
        ),
        ArcanaInfo(
            number = 11,
            name = "Justice",
            description = "Balance, fairness, truth, law, accountability",
            color = Color(0xFFFFE4B5) // Moccasin
        ),
        ArcanaInfo(
            number = 12,
            name = "Hanged Man",
            description = "Surrender, new perspective, sacrifice, letting go, patience",
            color = Color(0xFFB0E0E6) // Powder blue
        ),
        ArcanaInfo(
            number = 13,
            name = "Death",
            description = "Transformation, endings, new beginnings, release, rebirth",
            color = Color(0xFF333333) // Dark gray
        ),
        ArcanaInfo(
            number = 14,
            name = "Temperance",
            description = "Balance, moderation, harmony, patience, purpose",
            color = Color(0xFFE6F0FF) // Alice blue
        ),
        ArcanaInfo(
            number = 15,
            name = "Devil",
            description = "Materialism, bondage, temptation, restriction, addiction",
            color = Color(0xFF8B4513) // Saddle brown
        ),
        ArcanaInfo(
            number = 16,
            name = "Tower",
            description = "Sudden change, upheaval, revelation, awakening, disruption",
            color = Color(0xFFFF6B6B) // Coral red
        ),
        ArcanaInfo(
            number = 17,
            name = "Star",
            description = "Hope, inspiration, spirituality, serenity, renewal",
            color = Color(0xFF87CEEB) // Sky blue
        ),
        ArcanaInfo(
            number = 18,
            name = "Moon",
            description = "Illusion, intuition, subconscious, fear, dreams",
            color = Color(0xFFC0C0FF) // Periwinkle
        ),
        ArcanaInfo(
            number = 19,
            name = "Sun",
            description = "Success, vitality, joy, confidence, positivity",
            color = Color(0xFFFFD700) // Gold
        ),
        ArcanaInfo(
            number = 20,
            name = "Judgment",
            description = "Rebirth, awakening, renewal, decision, absolution",
            color = Color(0xFFFFF8DC) // Cornsilk
        ),
        ArcanaInfo(
            number = 21,
            name = "World",
            description = "Completion, accomplishment, fulfillment, unity, wholeness",
            color = Color(0xFF98D8C8) // Pearl aqua
        ),
        ArcanaInfo(
            number = 22,
            name = "Fool",
            description = "New beginnings, spontaneity, innocence, free spirit, adventure",
            color = Color(0xFFFFDAB9) // Peach puff
        )
    )

    /**
     * Get arcana information by number
     */
    fun getArcanaInfo(number: Int): ArcanaInfo {
        return arcanaData.find { it.number == number }
            ?: arcanaData.last() // Default to Fool if out of range
    }

    /**
     * Get all arcana
     */
    fun getAllArcana(): List<ArcanaInfo> = arcanaData

    /**
     * Get arcana by name
     */
    fun getArcanaByName(name: String): ArcanaInfo? {
        return arcanaData.find { it.name.equals(name, ignoreCase = true) }
    }
}
