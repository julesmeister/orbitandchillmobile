package com.julesmeister.orbitandchill.data

import java.time.LocalDateTime

/**
 * Data models for Moon transits and phases
 */

data class MoonTransit(
    val sign: String,
    val startTime: LocalDateTime,
    val endTime: LocalDateTime,
    val longitude: Double,
    val description: String
)

data class MoonPhase(
    val phaseName: String,
    val illumination: Double,  // 0.0 to 1.0
    val dateTime: LocalDateTime,
    val nextPhaseDate: LocalDateTime?,
    val emoji: String
)

data class MoonDay(
    val date: LocalDateTime,
    val sign: String,
    val phase: String,
    val illumination: Double,
    val isVoidOfCourse: Boolean,
    val voidStart: LocalDateTime?,
    val voidEnd: LocalDateTime?,
    val magicalCorrespondences: List<String>
)

/**
 * Get magical correspondences and spell types for each moon sign
 */
fun getMoonSignCorrespondences(sign: String): List<String> {
    return when (sign.lowercase()) {
        "aries" -> listOf(
            "🔥 New beginnings & initiations",
            "⚔️ Courage & warrior energy",
            "💪 Strength & independence spells",
            "🎯 Competition & sports magic",
            "🚀 Quick action rituals"
        )
        "taurus" -> listOf(
            "💰 Money & prosperity spells",
            "🌱 Growth & abundance rituals",
            "🏡 Home & stability magic",
            "💎 Material manifestation",
            "🍃 Sensuality & pleasure work"
        )
        "gemini" -> listOf(
            "📱 Communication spells",
            "✈️ Travel & movement magic",
            "📚 Learning & study rituals",
            "🗣️ Writing & speaking work",
            "🔄 Adaptability spells"
        )
        "cancer" -> listOf(
            "🏠 Home protection & blessing",
            "👨‍👩‍👧‍👦 Family & motherhood magic",
            "💙 Emotional healing rituals",
            "🌊 Intuition & psychic work",
            "🛡️ Nurturing & care spells"
        )
        "leo" -> listOf(
            "🎨 Creativity & art spells",
            "👑 Confidence & charisma magic",
            "🎭 Performance rituals",
            "💛 Joy & celebration work",
            "⭐ Fame & recognition spells"
        )
        "virgo" -> listOf(
            "🏥 Health & healing magic",
            "📋 Organization & planning spells",
            "🧹 Purification rituals",
            "🌿 Herbal & natural magic",
            "💚 Service & helpfulness work"
        )
        "libra" -> listOf(
            "⚖️ Balance & harmony spells",
            "💕 Love & relationship magic",
            "🤝 Partnership rituals",
            "✨ Beauty & grace work",
            "⚔️ Justice & fairness spells"
        )
        "scorpio" -> listOf(
            "🦂 Transformation & rebirth",
            "🔮 Deep mystery work",
            "💜 Psychic power spells",
            "🌑 Shadow work & healing",
            "🔥 Passionate intensity magic"
        )
        "sagittarius" -> listOf(
            "🎯 Truth & honesty spells",
            "🧭 Adventure & exploration magic",
            "📖 Wisdom & philosophy work",
            "🌍 Long-distance travel rituals",
            "🎓 Higher learning spells"
        )
        "capricorn" -> listOf(
            "💼 Career & ambition spells",
            "🏔️ Goal achievement magic",
            "👔 Authority & respect work",
            "📊 Business & structure rituals",
            "🎖️ Long-term success spells"
        )
        "aquarius" -> listOf(
            "💡 Innovation & invention spells",
            "🆓 Freedom & liberation magic",
            "👥 Community & friendship work",
            "🔮 Future vision rituals",
            "⚡ Revolutionary change spells"
        )
        "pisces" -> listOf(
            "💭 Dream magic & lucid dreaming",
            "🔯 Spiritual connection rituals",
            "💜 Compassion & empathy work",
            "🌊 Psychic ability development",
            "🧘 Meditation & transcendence"
        )
        else -> listOf("General moon magic")
    }
}

/**
 * Get phase description
 */
fun getPhaseDescription(phaseName: String): String {
    return when (phaseName.lowercase()) {
        "new moon" -> "Time for new beginnings, setting intentions, and planting seeds for future growth"
        "waxing crescent" -> "Building energy, taking action on intentions, attracting what you desire"
        "first quarter" -> "Overcoming obstacles, making decisions, taking strong action"
        "waxing gibbous" -> "Refining plans, adjusting course, preparing for manifestation"
        "full moon" -> "Peak power, manifestation, celebration, releasing what no longer serves"
        "waning gibbous" -> "Gratitude, sharing wisdom, teaching others"
        "last quarter" -> "Letting go, breaking bad habits, clearing space"
        "waning crescent" -> "Rest, reflection, meditation, preparing for the new cycle"
        else -> "Transitional lunar energy"
    }
}

/**
 * Get emoji for moon phase
 */
fun getPhaseEmoji(phaseName: String): String {
    return when (phaseName.lowercase()) {
        "new moon" -> "🌑"
        "waxing crescent" -> "🌒"
        "first quarter" -> "🌓"
        "waxing gibbous" -> "🌔"
        "full moon" -> "🌕"
        "waning gibbous" -> "🌖"
        "last quarter" -> "🌗"
        "waning crescent" -> "🌘"
        else -> "🌙"
    }
}
