package com.julesmeister.orbitandchill.service.dignity

import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation

/**
 * Venus dignity interpretations
 */
object VenusDignities {
    val interpretations = mapOf(
        DignityType.DOMICILE to DignityInterpretation(
            planet = "Venus",
            sign = "Taurus/Libra",
            dignityType = DignityType.DOMICILE,
            overview = "Venus in Taurus or Libra is in its domicile, expressing love and aesthetic appreciation in pure form. In Taurus, Venus manifests as sensual pleasure and material beauty. In Libra, as social grace and relationship harmony. Either placement enhances your natural charm, artistic abilities, and capacity for love.",
            strengths = listOf(
                "Natural charm and social grace",
                "Strong aesthetic sense and appreciation of beauty",
                "Capacity for genuine love and affection",
                "Ability to create harmony in relationships and environments",
                "Good taste and artistic sensibility",
                "Natural understanding of value and worth",
                "Magnetic, pleasant presence that attracts others"
            ),
            howToUse = """
In Taurus: Your gift is experiencing and creating sensual, tangible beauty. You understand that beauty isn't just visual - it's touch, taste, scent, sound. Use this in creating beautiful objects, spaces, or experiences. Your appreciation for quality and comfort is genuine wisdom. Express love through physical presence, touch, and creating material comfort. Value yourself and your work appropriately - you have excellent sense of worth.

In Libra: Your gift is creating relational and aesthetic harmony. You naturally understand social dynamics, beauty in design, and how to bring balance. Use this in relationship counseling, diplomacy, design, or any work requiring social grace. Express love through partnership, fairness, and creating beautiful interactions. Your ability to see all sides makes you excellent mediator.

Either way: Trust your aesthetic sense. Your eye for beauty is reliable. Create and surround yourself with beauty - it's not superficial, it's essential for your wellbeing. Love openly and generously. Your capacity for affection is a gift. Share beauty and pleasure with others.
            """.trimIndent(),
            examples = listOf(
                "Create beauty through art, design, or aesthetic curation",
                "Use your social grace in diplomacy or relationship work",
                "Express love generously and openly",
                "Cultivate environments of harmony and beauty",
                "Value yourself appropriately and teach others their worth"
            )
        ),

        DignityType.EXALTATION to DignityInterpretation(
            planet = "Venus",
            sign = "Pisces",
            dignityType = DignityType.EXALTATION,
            overview = "Venus exalted in Pisces expresses love in its most transcendent, unconditional form. You love with compassion, empathy, and spiritual depth. Beauty has mystical quality for you, and relationships can feel divinely inspired. This placement elevates Venus's capacity for love beyond personal attachment into universal compassion.",
            strengths = listOf(
                "Capacity for unconditional, selfless love",
                "Deep empathy and compassion for all beings",
                "Spiritual or transcendent understanding of beauty",
                "Ability to see the divine in others",
                "Sacrificial love that gives without needing return",
                "Artistic inspiration from spiritual or mystical sources",
                "Dissolving boundaries between self and beloved"
            ),
            howToUse = """
Your gift is loving without conditions or boundaries. This is rare and precious, but needs conscious direction. Use your compassionate love in healing work, spiritual service, or artistic expression. Your capacity to see the divine in others can heal and transform.

Channel your transcendent aesthetic sense into art. You perceive beauty that exists beyond the physical - in music, poetry, mystical art, or healing practices. Your artistic expression can move people to tears or open spiritual dimensions. Trust your inspiration.

Love that includes yourself. Your capacity for selfless love is beautiful, but it needs boundaries to remain healthy. Unconditional love doesn't mean no boundaries - it means loving while maintaining your integrity. Practice giving to yourself with the same compassion you give others.

Use your gift for seeing the divine in others to inspire and heal. You see people's highest potential and deepest beauty. This vision can help others see themselves truly. But remember: your vision of who they could be doesn't obligate you to stay with who they are.
            """.trimIndent(),
            examples = listOf(
                "Express unconditional love in spiritual service or healing work",
                "Create art that touches the transcendent or mystical",
                "Offer compassionate presence to those in pain",
                "See and reflect the divine potential in others",
                "Maintain boundaries while loving without conditions"
            )
        ),

        DignityType.DETRIMENT to DignityInterpretation(
            planet = "Venus",
            sign = "Scorpio/Aries",
            dignityType = DignityType.DETRIMENT,
            overview = "Venus in Scorpio or Aries (detriment) experiences tension in relationships and values. In Scorpio, harmony meets intensity. In Aries, relationship needs meet independent action. This challenges you to develop authentic relating that includes both depth and independence.",
            challenges = listOf(
                "All-or-nothing approach to love (Scorpio)",
                "Difficulty balancing independence with relationship needs (Aries)",
                "Love that becomes possessive or controlling (Scorpio)",
                "Impatience with relationship process (Aries)",
                "Struggle between peace and passion",
                "Difficulty with casual or light relationships",
                "Either too intense or too independent for healthy connection"
            ),
            howToWorkAround = """
For Scorpio Venus: Your depth in love is your gift, not your curse. You can't do shallow - you need real intimacy, psychological honesty, and transformative connection. Don't apologize for this. But learn that intensity doesn't require control or possession. Real intimacy requires trust and vulnerability, not power and control.

Practice trusting without controlling. Your instinct when you love is to merge completely or protect completely. But real love requires staying open while remaining separate. You can be deeply intimate without possessing or being possessed. Work on tolerating the vulnerability of loving without guarantees.

For Aries Venus: Your need for independence and direct action in love is valid. You can't do the traditional relationship dance - you need authenticity, space, and directness. But learn that love requires some compromise and consideration. Independence within relationship, not instead of it.

Practice balancing autonomy with connection. You don't have to choose between being yourself and being partnered. Real relationship includes two whole, independent people choosing to connect. Your directness in love is refreshing - but temper it with awareness of others' feelings.

For both: You're learning that real love can handle your nature - whether intense (Scorpio) or independent (Aries). You don't need to soften or compromise your essential nature. You need partners who can meet your authentic expression.
            """.trimIndent(),
            strengths = listOf(
                "Depth and authenticity in relationships (Scorpio)",
                "Passionate, transformative love (Scorpio)",
                "Direct, honest expression of desire (Aries)",
                "Independence and self-sufficiency (Aries)",
                "Capacity for intense loyalty and devotion",
                "Courage in love and relationship"
            ),
            examples = listOf(
                "Seek depth and authenticity rather than surface harmony",
                "Practice vulnerability without control (Scorpio)",
                "Balance independence with genuine connection (Aries)",
                "Express desires directly and honestly",
                "Choose partners who can handle your intensity or independence"
            )
        ),

        DignityType.FALL to DignityInterpretation(
            planet = "Venus",
            sign = "Virgo",
            dignityType = DignityType.FALL,
            overview = "Venus in Virgo (fall) experiences critical analysis disrupting natural appreciation and love. You may focus on flaws rather than beauty, on what's wrong rather than what's lovely. This challenges you to develop discriminating love - learning that real appreciation can include honest assessment.",
            challenges = listOf(
                "Focusing on flaws and imperfections in people or situations",
                "Perfectionism preventing enjoyment or love",
                "Critical analysis of relationships that kills romance",
                "Difficulty accepting love or beauty that isn't 'perfect'",
                "Feeling others or yourself aren't good enough",
                "Practical concerns overriding feelings of love",
                "Serving others but struggling to receive love"
            ),
            howToWorkAround = """
The key is integration: your analytical nature doesn't have to kill love or beauty - it can enhance them when used consciously. Love with discernment is wiser than blind love, but discernment must serve love, not replace it.

Practice seeing what's right before analyzing what's wrong. Your eye naturally goes to flaws and areas for improvement. Consciously shift to appreciation first. What's beautiful, valuable, or lovely about this person or situation? Start there. Then your improvements come from love, not criticism.

Recognize that perfection isn't the goal - authentic connection is. Real love isn't about finding someone perfect; it's about seeing someone fully (flaws included) and choosing them anyway. Your awareness of imperfection can coexist with genuine appreciation. Practice both.

Express love through practical service, but also allow yourself to simply receive and enjoy. Your instinct is to show love by fixing, helping, or improving. This is valuable, but also practice being present, receiving affection, enjoying beauty without analyzing it. Love isn't just useful - it's also pleasurable.

Use your discriminating eye to serve real value. Your ability to see flaws is a gift when it improves quality. In work, art, or service, your high standards create excellence. Just don't turn those standards against the people you love or yourself. Save analysis for work; bring acceptance to relationships.
            """.trimIndent(),
            strengths = listOf(
                "Discriminating taste that recognizes real quality",
                "Love expressed through practical service and helpfulness",
                "High standards that elevate relationships and work",
                "Ability to genuinely improve and refine through clear seeing",
                "Devotion shown through attending to details and needs",
                "When integrated: love that sees clearly and accepts fully"
            ),
            examples = listOf(
                "Express love through practical care and helpfulness",
                "Practice appreciation before analysis",
                "Use high standards in work, not in judging people",
                "Accept imperfection in yourself and others with compassion",
                "Allow yourself to receive pleasure and beauty without criticism"
            )
        )
    )
}
