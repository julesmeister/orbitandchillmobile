package com.julesmeister.orbitandchill.ui.utils

import androidx.compose.ui.graphics.Color

data class PlanetInfoData(
    val symbol: String,
    val displayName: String,
    val description: String,
    val keywords: List<String>
)

fun getPlanetGradientColors(planetName: String): List<Color> {
    return when (planetName.lowercase()) {
        "sun" -> listOf(Color(0xFFFFB347), Color(0xFFFF8C42), Color(0xFFFF6B35))
        "moon" -> listOf(Color(0xFF7B68EE), Color(0xFF6A5ACD), Color(0xFF483D8B))
        "mercury" -> listOf(Color(0xFF4ECDC4), Color(0xFF44A08D), Color(0xFF2C7873))
        "venus" -> listOf(Color(0xFFFF6B9D), Color(0xFFE91E63), Color(0xFFC2185B))
        "mars" -> listOf(Color(0xFFFF4757), Color(0xFFE84118), Color(0xFFC23616))
        "jupiter" -> listOf(Color(0xFF9B59B6), Color(0xFF8E44AD), Color(0xFF6C3483))
        "saturn" -> listOf(Color(0xFF5D4E37), Color(0xFF8B7355), Color(0xFF6B5D4F))
        "uranus" -> listOf(Color(0xFF00B8D4), Color(0xFF0097A7), Color(0xFF006064))
        "neptune" -> listOf(Color(0xFF3F51B5), Color(0xFF303F9F), Color(0xFF1A237E))
        "pluto" -> listOf(Color(0xFF4A148C), Color(0xFF6A1B9A), Color(0xFF38006B))
        "northnode" -> listOf(Color(0xFF26A69A), Color(0xFF00897B), Color(0xFF00695C))
        "southnode" -> listOf(Color(0xFF78909C), Color(0xFF546E7A), Color(0xFF37474F))
        "lilith" -> listOf(Color(0xFF8E24AA), Color(0xFF7B1FA2), Color(0xFF4A148C))
        "chiron" -> listOf(Color(0xFF66BB6A), Color(0xFF4CAF50), Color(0xFF388E3C))
        "partoffortune" -> listOf(Color(0xFFFFD54F), Color(0xFFFFCA28), Color(0xFFFFA000))
        "vertex" -> listOf(Color(0xFFEF5350), Color(0xFFE53935), Color(0xFFC62828))
        else -> listOf(Color(0xFF1a1a2e), Color(0xFF16213e), Color(0xFF0f3460))
    }
}

fun getPlanetInfo(planetName: String): PlanetInfoData {
    return when (planetName.lowercase()) {
        "sun" -> PlanetInfoData(
            symbol = "☉",
            displayName = "Sun",
            description = "The Sun represents your core identity, ego, and life force. It's the essence of who you are and your conscious will. The Sun shows how you shine, your vitality, creativity, and the ways you express your unique individuality.",
            keywords = listOf("Identity", "Ego", "Vitality", "Self-expression", "Creativity", "Life force", "Confidence", "Authority", "Purpose")
        )
        "moon" -> PlanetInfoData(
            symbol = "☽",
            displayName = "Moon",
            description = "The Moon represents your emotional nature, instincts, and subconscious patterns. It governs your inner world, feelings, and how you nurture yourself and others. The Moon reveals your emotional needs and habitual responses.",
            keywords = listOf("Emotions", "Instincts", "Nurturing", "Intuition", "Habits", "Memory", "Security", "Home", "Mother")
        )
        "mercury" -> PlanetInfoData(
            symbol = "☿",
            displayName = "Mercury",
            description = "Mercury governs communication, thinking, and mental processes. It represents how you perceive, process, and share information. Mercury shows your intellectual approach, learning style, and how you connect with others through words and ideas.",
            keywords = listOf("Communication", "Thinking", "Learning", "Logic", "Wit", "Speech", "Writing", "Analysis", "Connections")
        )
        "venus" -> PlanetInfoData(
            symbol = "♀",
            displayName = "Venus",
            description = "Venus represents love, beauty, values, and attraction. It governs what you appreciate, desire, and find pleasure in. Venus shows how you relate to others, what you value in relationships, and your aesthetic sensibilities.",
            keywords = listOf("Love", "Beauty", "Harmony", "Values", "Pleasure", "Art", "Relationships", "Attraction", "Money")
        )
        "mars" -> PlanetInfoData(
            symbol = "♂",
            displayName = "Mars",
            description = "Mars represents drive, action, and assertion. It's your warrior energy, showing how you pursue goals, assert yourself, and respond to challenges. Mars governs passion, courage, and your physical energy.",
            keywords = listOf("Action", "Desire", "Courage", "Aggression", "Energy", "Passion", "Competition", "Drive", "Anger")
        )
        "jupiter" -> PlanetInfoData(
            symbol = "♃",
            displayName = "Jupiter",
            description = "Jupiter represents expansion, growth, and abundance. It governs wisdom, optimism, and higher learning. Jupiter shows where you seek meaning, how you grow, and areas of natural luck and opportunity in your life.",
            keywords = listOf("Expansion", "Growth", "Wisdom", "Optimism", "Luck", "Philosophy", "Travel", "Abundance", "Faith")
        )
        "saturn" -> PlanetInfoData(
            symbol = "♄",
            displayName = "Saturn",
            description = "Saturn represents structure, discipline, and responsibility. It governs limitations, lessons, and long-term achievements. Saturn shows where you face challenges, develop maturity, and build lasting foundations through dedication.",
            keywords = listOf("Discipline", "Structure", "Responsibility", "Limitations", "Lessons", "Time", "Authority", "Karma", "Maturity")
        )
        "uranus" -> PlanetInfoData(
            symbol = "♅",
            displayName = "Uranus",
            description = "Uranus represents innovation, rebellion, and sudden change. It governs originality, independence, and breakthrough insights. Uranus shows where you seek freedom, embrace uniqueness, and challenge conventions.",
            keywords = listOf("Innovation", "Rebellion", "Change", "Freedom", "Uniqueness", "Technology", "Revolution", "Awakening", "Eccentricity")
        )
        "neptune" -> PlanetInfoData(
            symbol = "♆",
            displayName = "Neptune",
            description = "Neptune represents spirituality, imagination, and transcendence. It governs dreams, illusions, and the dissolution of boundaries. Neptune shows your connection to the divine, creative inspiration, and areas of idealism or confusion.",
            keywords = listOf("Spirituality", "Dreams", "Imagination", "Illusion", "Compassion", "Mysticism", "Art", "Dissolution", "Transcendence")
        )
        "pluto" -> PlanetInfoData(
            symbol = "♇",
            displayName = "Pluto",
            description = "Pluto represents transformation, power, and regeneration. It governs deep psychological processes, hidden forces, and profound change. Pluto shows where you experience intensity, transformation, and the cycle of death and rebirth.",
            keywords = listOf("Transformation", "Power", "Rebirth", "Intensity", "Psychology", "Hidden", "Control", "Obsession", "Regeneration")
        )
        "northnode" -> PlanetInfoData(
            symbol = "☊",
            displayName = "North Node",
            description = "The North Node represents your soul's growth direction and life purpose. It points to qualities you're meant to develop and experiences that will help you evolve. Moving toward your North Node brings fulfillment and spiritual growth.",
            keywords = listOf("Destiny", "Growth", "Purpose", "Future", "Evolution", "Potential", "Development", "Life path", "Soul mission")
        )
        "southnode" -> PlanetInfoData(
            symbol = "☋",
            displayName = "South Node",
            description = "The South Node represents past life patterns, innate talents, and comfortable behaviors. While these come naturally, over-relying on South Node qualities can keep you stuck. It shows what you're releasing to grow toward your North Node.",
            keywords = listOf("Past", "Comfort zone", "Karma", "Talents", "Habits", "Release", "Familiar", "Skills", "Letting go")
        )
        "lilith" -> PlanetInfoData(
            symbol = "⚸",
            displayName = "Black Moon Lilith",
            description = "Lilith represents your shadow self, repressed desires, and raw feminine power. It shows where you've experienced rejection or suppression, and where you can reclaim your wild, authentic nature. Lilith reveals your deepest, often hidden, instincts.",
            keywords = listOf("Shadow", "Sexuality", "Power", "Rebellion", "Repression", "Wildness", "Authenticity", "Taboo", "Rage")
        )
        "chiron" -> PlanetInfoData(
            symbol = "⚷",
            displayName = "Chiron",
            description = "Chiron represents your deepest wound and greatest healing gift. Known as the 'wounded healer,' it shows where you've experienced pain that becomes the source of your wisdom and ability to help others heal similar wounds.",
            keywords = listOf("Healing", "Wound", "Teacher", "Pain", "Wisdom", "Mentorship", "Vulnerability", "Medicine", "Integration")
        )
        "partoffortune" -> PlanetInfoData(
            symbol = "⊕",
            displayName = "Part of Fortune",
            description = "The Part of Fortune represents worldly success, joy, and natural talents. It shows where you can find happiness, abundance, and fulfillment by aligning your Sun (conscious will), Moon (emotions), and Ascendant (personality).",
            keywords = listOf("Fortune", "Success", "Joy", "Abundance", "Talent", "Luck", "Happiness", "Prosperity", "Gifts")
        )
        "vertex" -> PlanetInfoData(
            symbol = "Vx",
            displayName = "Vertex",
            description = "The Vertex represents fateful encounters and destined events. Often called the 'electric ascendant,' it shows areas where you're likely to experience significant, seemingly fated connections and transformative encounters with others.",
            keywords = listOf("Fate", "Destiny", "Encounters", "Karma", "Relationships", "Turning points", "Magnetism", "Attraction", "Events")
        )
        else -> PlanetInfoData(
            symbol = "?",
            displayName = planetName.replaceFirstChar { it.uppercase() },
            description = "Information not available for this celestial point.",
            keywords = listOf()
        )
    }
}
