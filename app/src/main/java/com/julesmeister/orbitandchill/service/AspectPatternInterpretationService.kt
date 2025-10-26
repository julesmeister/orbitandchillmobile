package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.AspectPattern

/**
 * Service for providing aspect pattern interpretations
 * Covers Grand Trines and T-Squares
 */
object AspectPatternInterpretationService {

    /**
     * Get interpretation for a given aspect pattern
     */
    fun getPatternInterpretation(pattern: AspectPattern): String {
        return when (pattern.patternType.lowercase()) {
            "grand_trine" -> getGrandTrineInterpretation(pattern)
            "t_square" -> getTSquareInterpretation(pattern)
            else -> "This is a significant aspect pattern in your chart."
        }
    }

    /**
     * Grand Trine interpretations by element
     */
    private fun getGrandTrineInterpretation(pattern: AspectPattern): String {
        val baseInterpretation = when (pattern.element) {
            "Fire" -> mapOf(
                "interpretation" to "A Fire Grand Trine creates natural enthusiasm, inspiration, and creative drive flowing effortlessly through ${pattern.planets.joinToString(", ")}. This configuration brings exceptional confidence, leadership abilities, and the power to inspire others. However, the ease of this energy can lead to complacency or taking these gifts for granted without developing discipline.",
                "scenario" to "Example: You may find that creative projects, leadership opportunities, and inspired action come naturally to you. When pursuing your passions, everything seems to fall into place - ideas flow, people are drawn to your enthusiasm, and obstacles seem to dissolve. The challenge is that this natural fire can burn brightly but inconsistently, as you haven't needed to develop the discipline that comes from facing resistance. You might start many projects with great enthusiasm but struggle to complete them, or take your natural charisma for granted without developing deeper skills."
            )
            "Earth" -> mapOf(
                "interpretation" to "An Earth Grand Trine creates exceptional practical abilities, material manifestation, and grounded stability flowing through ${pattern.planets.joinToString(", ")}. This configuration brings natural talent for building lasting structures, financial success, and turning abstract ideas into concrete reality. However, this ease can lead to excessive materialism or resistance to necessary change and growth.",
                "scenario" to "Example: Building wealth, creating tangible results, and managing resources comes naturally to you. You have an instinct for what's practical and what will last. Career success and material stability may come more easily than to others, and you're likely skilled at making money or building valuable things. The shadow is that you might become too focused on material security, resist taking necessary risks, or become complacent in comfortable but unfulfilling situations. Your natural stability can turn into stagnation if you don't consciously push yourself to grow beyond what's comfortable and proven."
            )
            "Air" -> mapOf(
                "interpretation" to "An Air Grand Trine creates exceptional intellectual abilities, communication skills, and social intelligence flowing through ${pattern.planets.joinToString(", ")}. This configuration brings natural brilliance in connecting ideas, networking with diverse people, and seeing patterns others miss. However, this mental ease can lead to living purely in abstract thought without grounding in practical action or emotional depth.",
                "scenario" to "Example: You excel at understanding complex concepts, communicating ideas clearly, and connecting with people intellectually. Learning new subjects, seeing connections between disparate fields, and engaging in stimulating conversation feels effortless. Your mind is your greatest gift - ideas flow naturally, and you can usually think your way through any problem. The challenge is that you might live too much in your head, analyzing life rather than experiencing it emotionally or taking concrete action. You may understand things brilliantly but struggle to apply your insights practically, or connect intellectually but miss the emotional depth of relationships."
            )
            "Water" -> mapOf(
                "interpretation" to "A Water Grand Trine creates exceptional emotional intelligence, psychic sensitivity, and intuitive abilities flowing through ${pattern.planets.joinToString(", ")}. This configuration brings natural empathy, artistic gifts, and deep understanding of emotional and spiritual realms. However, this emotional ease can lead to overwhelm from others' feelings or difficulty setting healthy boundaries.",
                "scenario" to "Example: You naturally understand emotions - yours and others' - with remarkable depth. Empathy, intuition, and creative imagination are your gifts. You may be naturally psychic, picking up on subtle emotional currents that others miss. Artistic expression flows easily, and people often feel deeply understood in your presence. The shadow is that you might absorb others' emotions without realizing it, lose yourself in relationships or creative fantasies, or avoid the practical/mental discipline needed to manifest your visions. Your natural empathy can become overwhelming if you don't develop strong boundaries, and you may need to consciously cultivate rationality and practical skills to balance your emotional depth."
            )
            else -> mapOf(
                "interpretation" to "A Grand Trine creates a harmonious flow of energy between ${pattern.planets.joinToString(", ")}, bringing natural talents and ease in this area of life. This aspect pattern indicates gifts that come so naturally you may not recognize them as special. The challenge is to actively develop and use these talents rather than taking them for granted.",
                "scenario" to "Example: In the areas of life represented by these planets, success comes easily - perhaps too easily. You have natural abilities that others struggle to develop, but you may not push yourself to master them fully. The key is recognizing that your ease is actually a gift to develop and share, not just a comfortable default setting."
            )
        }

        return "${baseInterpretation["interpretation"]}\n\n${baseInterpretation["scenario"]}"
    }

    /**
     * T-Square interpretations by quality (Cardinal, Fixed, Mutable)
     */
    private fun getTSquareInterpretation(pattern: AspectPattern): String {
        val apexDescription = if (pattern.apexPlanet != null) {
            "with ${pattern.apexPlanet} at the apex"
        } else {
            ""
        }

        val baseInterpretation = when (pattern.quality) {
            "Cardinal" -> mapOf(
                "interpretation" to "A Cardinal T-Square $apexDescription creates intense pressure to take action and initiate change through ${pattern.planets.joinToString(", ")}. This configuration generates internal tension between competing desires for different types of action and leadership. The opposition creates awareness of polarized needs, while the apex planet demands immediate action to resolve the tension. This challenging pattern builds exceptional drive and leadership abilities.",
                "scenario" to "Example: You feel constant pressure to DO something - to initiate, lead, and make things happen. The tension between these planets creates an internal motor that won't let you rest. You might feel torn between different ambitions or leadership roles, constantly starting new projects to resolve the inner tension. This can manifest as workaholism, impatience, or difficulty relaxing. However, this same pressure makes you extraordinarily productive and capable of achieving what others only dream about. The key is channeling this cardinal drive constructively through the apex planet, using the tension as fuel rather than letting it scatter your energy across too many initiatives."
            )
            "Fixed" -> mapOf(
                "interpretation" to "A Fixed T-Square $apexDescription creates stubborn determination and intense resistance to change through ${pattern.planets.joinToString(", ")}. This configuration generates tension between deeply held values, fixed positions, or areas where you refuse to compromise. The opposition represents two unmovable forces, while the apex planet becomes the pressure point where change must eventually occur. This builds extraordinary resilience and the power to persist through any obstacle.",
                "scenario" to "Example: You experience life as a constant test of endurance and will. The tension in this T-Square creates internal rigidity - you dig in your heels, refuse to budge, and endure crushing pressure rather than yielding. This can manifest as stubbornness, power struggles, or being stuck in patterns you know aren't working but can't seem to change. The apex planet is where this pressure reaches crisis point, forcing transformation through sheer accumulation of tension. However, this same fixed quality gives you superhuman persistence. Where others quit, you endure. The key is learning that true strength includes flexibility, and that the apex planet shows where you must consciously choose to adapt rather than waiting for external pressure to force change."
            )
            "Mutable" -> mapOf(
                "interpretation" to "A Mutable T-Square $apexDescription creates scattered energy and difficulty committing to one direction through ${pattern.planets.joinToString(", ")}. This configuration generates tension between different perspectives, information sources, or adaptive strategies. The opposition represents contradictory information or beliefs, while the apex planet becomes the focal point where you must integrate multiple perspectives. This builds exceptional adaptability and mental flexibility.",
                "scenario" to "Example: Your mind is constantly pulled in different directions, seeing multiple valid perspectives simultaneously. This T-Square creates mental tension and difficulty making decisions because you can always see another angle, another option, another way of understanding the situation. You might struggle with scattered energy, changing your mind frequently, or feeling overwhelmed by information. The apex planet is where this mental tension concentrates, often creating anxiety or overthinking. However, this same mutable quality makes you remarkably adaptable and able to understand complex, nuanced situations that others oversimplify. The key is learning to synthesize multiple perspectives through the apex planet rather than being paralyzed by them, and developing the ability to commit to one direction even while holding awareness of alternatives."
            )
            else -> mapOf(
                "interpretation" to "A T-Square $apexDescription creates dynamic tension and drive for growth through ${pattern.planets.joinToString(", ")}. This challenging aspect pattern generates internal pressure through an opposition (two planets pulling in opposite directions) while a third planet receives squares from both, becoming the apex or focal point. This creates a sense of crisis or urgency in these life areas that drives tremendous personal growth and achievement.",
                "scenario" to "Example: You feel constant pressure in the areas represented by these planets. The opposition creates internal or external conflict, while the apex planet is where you feel the most stress and where you must take action. This T-Square won't let you rest - it creates an internal motor of tension that drives you to achieve, change, and grow. While this can feel exhausting, it's also the source of your greatest accomplishments. People with T-Squares often achieve more than those with easier charts because they're driven by this productive tension."
            )
        }

        return "${baseInterpretation["interpretation"]}\n\n${baseInterpretation["scenario"]}"
    }
}
