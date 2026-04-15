package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.service.MatrixCompatibilityService.MatchType
import com.julesmeister.orbitandchill.service.MatrixCompatibilityService.PositionCompatibility

/**
 * Karma-related interpretation generators for Matrix of Destiny compatibility
 */
object MatrixKarmaInterpreter {

    /**
     * Generate higher purpose of meeting
     */
    fun generateHigherPurpose(
        lifePurpose: PositionCompatibility,
        loveStyle: PositionCompatibility,
        destiny: PositionCompatibility,
        person1Name: String,
        person2Name: String
    ): String {
        return when {
            lifePurpose.matchType == MatchType.IDENTICAL && destiny.matchType == MatchType.IDENTICAL ->
                "The Universe brought you together to master a shared life mission. Both of you carry the same spiritual blueprint - you're here to support each other in fulfilling a destiny that's too big for one person alone. This is a meeting of soul twins walking the same path."
            loveStyle.matchType == MatchType.IDENTICAL ->
                "You were brought together to learn the true meaning of unconditional love. Your identical emotional needs create a safe harbor for growth. The lesson is to love without conditions and to receive love without fear."
            lifePurpose.matchType == MatchType.COMPLEMENTARY ->
                "Your meeting serves a higher purpose: you complete each other's missing pieces. Where one is strong, the other needs support. Together you form a complete whole - this is the essence of divine partnership."
            destiny.matchType == MatchType.CHALLENGING ->
                "You've been brought together to heal old karmic patterns. The friction between your destinies is not a mistake - it's the grinding wheel that polishes both souls. Your purpose is to grow through challenge."
            else ->
                "You've been brought together to expand each other's consciousness. Your different paths offer unique perspectives that help both of you see beyond your limitations. The lesson is mutual evolution through understanding."
        }
    }

    /**
     * Generate karmic resolution interpretation
     */
    fun generateKarmicResolution(
        tail1: com.julesmeister.orbitandchill.data.KarmicTail,
        tail2: com.julesmeister.orbitandchill.data.KarmicTail,
        person1Name: String,
        person2Name: String
    ): String {
        return when {
            tail1.d1 == tail2.d1 ->
                "You share identical karmic tails (d1: ${tail1.d1}) - you're working through the same past life lessons together. This creates instant recognition but also the risk of amplifying each other's challenges. The key is to support each other's healing without getting stuck in the same patterns."
            tail1.d1 == 15 || tail2.d1 == 15 ->
                "The Devil arcana (15) in either karmic tail indicates past life issues with temptation, addiction, or material attachments. Together, you're learning to break free from old chains and find true freedom in your connection."
            tail1.d1 == 22 || tail2.d1 == 22 ->
                "The Fool arcana (22) in a karmic tail suggests past life issues with trust, naivety, or beginning journeys that weren't completed. This relationship offers the chance to trust wisely and complete what was left unfinished."
            tail1.d1 == 13 || tail2.d1 == 13 ->
                "Death arcana (13) in the karmic tail indicates major transformations that were resisted in past lives. Together you're learning to embrace change and let go of what no longer serves your highest good."
            else ->
                "Your karmic tails indicate different past life lessons. $person1Name carries the karmic lesson of ${tail1.d1}, while $person2Name carries the lesson of ${tail2.d1}. These different karmic backgrounds create opportunities for mutual learning and healing."
        }
    }

    /**
     * Generate danger zone - triggers that could pull the relationship apart
     */
    fun generateDangerZone(
        money: PositionCompatibility,
        love: PositionCompatibility,
        lifePurpose: PositionCompatibility
    ): List<String> {
        val dangers = mutableListOf<String>()
        
        if (money.matchType == MatchType.CHALLENGING) {
            dangers.add("Financial disagreements over spending habits and money management can create major conflicts")
        }
        if (love.matchType == MatchType.CHALLENGING) {
            dangers.add("Different emotional needs may lead to feeling misunderstood or unappreciated")
            dangers.add("Communication breakdowns when stressed - you speak different emotional languages")
        }
        if (lifePurpose.matchType == MatchType.CHALLENGING) {
            dangers.add("Life direction conflicts when major decisions need to be made")
            dangers.add("Feeling pulled in different directions as you pursue different goals")
        }
        if (money.person1Value == 15 || money.person2Value == 15) {
            dangers.add("Money 'leaking' when together - financial blocks or unexpected expenses")
        }
        if (money.person1Value == 22 || money.person2Value == 22) {
            dangers.add("Impulsive financial decisions that can create instability")
        }
        
        if (dangers.isEmpty()) {
            dangers.add("Over-familiarity leading to taking each other for granted")
            dangers.add("External pressures from family or career pulling focus away from the relationship")
        }
        
        return dangers
    }

    /**
     * Generate shared abundance - how to combine strengths for financial flow
     */
    fun generateSharedAbundance(
        money: PositionCompatibility,
        destiny: PositionCompatibility,
        center: PositionCompatibility
    ): String {
        return when {
            money.matchType == MatchType.IDENTICAL ->
                "You share the exact same money mindset - this makes financial decisions easy and natural. Your combined strength is in your unified approach to resources. Together, you amplify each other's financial wisdom."
            money.matchType == MatchType.COMPLEMENTARY ->
                "Your money energies complement perfectly. One of you is great at generating wealth, while the other excels at managing and investing. This is a powerful financial partnership when you honor each other's strengths."
            center.matchType == MatchType.IDENTICAL ->
                "You share the same core essence, which means you naturally understand each other's value systems. This creates a foundation of trust that allows financial abundance to flow freely between you."
            destiny.matchType == MatchType.COMPLEMENTARY ->
                "Your life trajectories support each other's material success. When you align your goals, you create a powerful engine for shared prosperity. The key is to work together rather than separately."
            money.person1Value == 8 || money.person2Value == 8 ->
                "Strength (Arcana 8) in money energy indicates you have the power to overcome financial challenges together. Your shared resilience is your greatest financial asset."
            else ->
                "Your different approaches to money can either create conflict or create balance. The key is clear communication about finances and respecting each other's relationship with money. When you combine your perspectives, you make wiser financial decisions than either would alone."
        }
    }

    /**
     * Generate karmic tail interpretation
     */
    fun generateKarmicTailInterpretation(
        tail1: Int,
        tail2: Int,
        match: Boolean,
        person1Name: String,
        person2Name: String
    ): String {
        return when {
            match ->
                "You share identical karmic tails (Arcana $tail1). This indicates you're working through the same past life lessons. You feel like you've 'known each other forever' because you have - in previous lifetimes. This creates deep soul recognition but also the risk of amplifying each other's challenges if not consciously addressed."
            tail1 == 15 || tail2 == 15 ->
                "The Devil arcana (15) in a karmic tail suggests past life issues with temptation, addiction, or material attachments. One of you carries this lesson, which may manifest as challenges with boundaries or material desires in this relationship. Healing comes through conscious awareness and mutual support."
            tail1 == 6 || tail2 == 6 ->
                "The Lovers arcana (6) in a karmic tail indicates past life relationship karma - choices in love that created consequences. This relationship offers the chance to make different, wiser choices about love and partnership."
            tail1 == 11 || tail2 == 11 ->
                "Strength arcana (11) in a karmic tail suggests past life issues with power dynamics - either being too controlling or not standing in your power. Together you're learning healthy balance of power in relationship."
            else ->
                "Your karmic tails are different (Arcana $tail1 and Arcana $tail2), indicating you bring different past life lessons to this relationship. This diversity can be a strength - you help each other heal different aspects of your souls. The key is understanding that your challenges are not personal, but karmic patterns seeking resolution."
        }
    }

    /**
     * Generate energetic suppression description
     */
    fun generateEnergeticSuppressionDescription(
        hasSuppression: Boolean,
        person1HasSuppression: Boolean,
        person2HasSuppression: Boolean,
        person1Name: String,
        person2Name: String
    ): String {
        if (!hasSuppression) {
            return "No energetic suppression detected. Your energies flow freely between you without power imbalances."
        }
        
        return when {
            person1HasSuppression && !person2HasSuppression ->
                "Energetic suppression detected: $person1Name carries Emperor (4) or Strength (11) energy in key positions, which can create a Tyrant/Victim dynamic. $person1Name may unconsciously dominate, while $person2Name may feel suppressed. Awareness is key to balancing this dynamic."
            !person1HasSuppression && person2HasSuppression ->
                "Energetic suppression detected: $person2Name carries Emperor (4) or Strength (11) energy in key positions, which can create a Tyrant/Victim dynamic. $person2Name may unconsciously dominate, while $person1Name may feel suppressed. Awareness is key to balancing this dynamic."
            else ->
                "Both carry suppression energies, which can create complex power dynamics. This relationship offers the opportunity to heal power imbalances and learn healthy relationship dynamics based on mutual respect."
        }
    }

    /**
     * Generate ancestral interference description
     */
    fun generateAncestralInterferenceDescription(
        hasInterference: Boolean,
        person1Name: String,
        person2Name: String
    ): String {
        if (!hasInterference) {
            return "No significant ancestral interference detected. Your family systems support rather than hinder your relationship."
        }
        
        return "Ancestral interference detected: Both of you carry similar challenging arcana patterns (15, 22, 13, or 16), suggesting you may be repeating family karma or patterns from your parents' relationships. In-laws or family members may unconsciously interfere. The solution is to consciously choose your own path and not repeat ancestral patterns."
    }

    /**
     * Generate union karma interpretation
     */
    fun generateUnionKarma(
        tail1: Int,
        tail2: Int,
        person1Name: String,
        person2Name: String
    ): String {
        val sum = (tail1 + tail2) % 22
        val arcanaSum = if (sum == 0) 22 else sum
        
        return when (arcanaSum) {
            1 -> "Your union karma (Arcana $arcanaSum): The Magician - Together you have the power to create and manifest. Your combined energy is creative and transformative."
            6 -> "Your union karma (Arcana $arcanaSum): The Lovers - This is a karmic relationship focused on learning about love, choice, and partnership."
            11 -> "Your union karma (Arcana $arcanaSum): Strength - Your relationship requires inner strength and courage. You're here to master power dynamics together."
            15 -> "Your union karma (Arcana $arcanaSum): The Devil - This union challenges you to break free from attachments and patterns that no longer serve you."
            22 -> "Your union karma (Arcana $arcanaSum): The Fool - Your relationship represents a new beginning, a leap of faith into the unknown together."
            else -> "Your union karma (Arcana $arcanaSum): ${MatrixCompatibilityConstants.ARCANA_NAMES[arcanaSum]} - This relationship carries specific karmic lessons related to this arcana's energy."
        }
    }
}
