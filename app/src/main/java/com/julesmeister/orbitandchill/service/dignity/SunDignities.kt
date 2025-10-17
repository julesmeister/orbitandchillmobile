package com.julesmeister.orbitandchill.service.dignity

import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation

/**
 * Sun dignity interpretations
 */
object SunDignities {
    val interpretations = mapOf(
        DignityType.DOMICILE to DignityInterpretation(
            planet = "Sun",
            sign = "Leo",
            dignityType = DignityType.DOMICILE,
            overview = "The Sun in Leo is in its domicile, radiating natural confidence and creative power. You express your authentic self effortlessly and shine without trying. Leadership comes naturally, and you embody solar qualities in their purest form - warmth, generosity, creativity, and natural authority.",
            strengths = listOf(
                "Natural confidence and self-assurance without arrogance",
                "Effortless leadership - people naturally follow your example",
                "Authentic self-expression feels easy and joyful",
                "Generous heart that gives without depleting itself",
                "Creative energy flows abundantly",
                "Strong vitality and life force",
                "Magnetic presence that draws positive attention"
            ),
            howToUse = """
Trust your natural radiance. Don't dim your light to make others comfortable - your authentic shine gives others permission to shine too. Use your leadership naturally by being yourself, not by forcing authority. Your confidence is contagious, so step into roles where you can inspire others.

Express yourself creatively without self-consciousness. Whether through art, performance, or simply how you live your life, let your unique essence shine through. Be generous with your warmth and attention - you have plenty to give. Take center stage when appropriate, but remember true Leo leadership is about making others feel special, not about ego.

Your greatest gift is making life feel celebratory. Bring joy, playfulness, and warmth to whatever you do. Lead by example, showing others how to live authentically and boldly.
            """.trimIndent(),
            examples = listOf(
                "Naturally take leadership in group projects without needing to assert dominance",
                "Express yourself through creative pursuits that feel like play rather than work",
                "Make others feel special and seen through your generous attention",
                "Pursue what brings you joy without guilt or apology",
                "Inspire others simply by being authentically, confidently yourself"
            )
        ),

        DignityType.EXALTATION to DignityInterpretation(
            planet = "Sun",
            sign = "Aries",
            dignityType = DignityType.EXALTATION,
            overview = "The Sun exalted in Aries shines with pioneering courage and dynamic initiative. Your self-expression is bold, direct, and fearless. You naturally take leadership roles and aren't afraid to stand out or go first. This placement elevates the Sun's confidence and willpower to exceptional levels.",
            strengths = listOf(
                "Fearless self-expression and bold initiative",
                "Pioneer spirit - willing to go first and try new things",
                "Quick decision-making and decisive action",
                "Courageous leadership that inspires others",
                "Strong willpower and determination",
                "Authentic individuality without needing approval",
                "Ability to start things others won't attempt"
            ),
            howToUse = """
Embrace your role as a trailblazer. When others hesitate, you can move forward boldly. Use this placement to initiate projects, start movements, or be the first to try new approaches. Your courage gives others permission to be brave too.

Don't wait for perfect conditions or consensus - trust your instincts and act. Your quick decisiveness is a strength, not impulsiveness. Be the one who breaks new ground, whether in your career, creative pursuits, or personal life. Lead from the front, showing by example rather than just directing.

Channel your warrior energy into causes you believe in. Your fighting spirit is meant to protect and champion, not just to compete. Use your boldness to stand up for yourself and others. Take healthy risks that stretch your capabilities.
            """.trimIndent(),
            examples = listOf(
                "Start the business or project others only talk about",
                "Be first to raise your hand for challenging opportunities",
                "Advocate boldly for yourself and your ideas",
                "Take decisive action when situations require courage",
                "Pioneer new approaches in your field or personal life"
            )
        ),

        DignityType.DETRIMENT to DignityInterpretation(
            planet = "Sun",
            sign = "Aquarius",
            dignityType = DignityType.DETRIMENT,
            overview = "The Sun in Aquarius (detriment) experiences tension between individual expression and group consciousness. You may struggle between being yourself and fitting into collective ideals. Personal ego meets resistance from need for social progress and objectivity. This challenges you to develop authentic individuality that serves the collective rather than opposing it.",
            challenges = listOf(
                "Feeling torn between being special and being part of the group",
                "Difficulty expressing personal ego without feeling selfish",
                "Identity may become too focused on causes or groups",
                "Suppressing individual needs for collective ideals",
                "Feeling like an outsider even when trying to belong",
                "Difficulty with personal warmth or emotional expression",
                "Over-intellectualizing your identity"
            ),
            howToWorkAround = """
The key is integrating individual uniqueness with collective consciousness. You don't have to choose between being yourself and serving the greater good - authentic individuality actually serves the collective best.

Develop your identity through contribution to causes larger than yourself. Let your uniqueness be in service to humanity rather than in opposition to it. Find groups and communities that celebrate authentic individuality rather than demanding conformity.

Practice expressing your personal needs and desires without guilt. Being yourself isn't selfish - it's necessary for you to contribute your unique gifts. Work on developing emotional warmth and personal connection alongside your intellectual brilliance and social consciousness.

Recognize that true progress comes from individuals willing to be authentically themselves, not from everyone conforming to collective ideals. Your struggle to integrate the personal and the collective can become your strength - teaching others how to be both individual and connected.
            """.trimIndent(),
            strengths = listOf(
                "Developing authentic individuality through conscious effort",
                "Ability to see beyond ego to collective needs",
                "Unique perspective that benefits groups and causes",
                "Objective self-awareness others lack",
                "Capacity to integrate personal and collective identity",
                "Leadership that serves the group rather than ego"
            ),
            examples = listOf(
                "Express your uniqueness through contributing to meaningful causes",
                "Find communities that value authentic individuals",
                "Develop personal identity alongside group involvement",
                "Use your objectivity to make fair, unbiased decisions",
                "Lead social progress while maintaining your unique perspective"
            )
        ),

        DignityType.FALL to DignityInterpretation(
            planet = "Sun",
            sign = "Libra",
            dignityType = DignityType.FALL,
            overview = "The Sun in Libra (fall) experiences diminished sense of individual will in favor of relationship harmony. Your identity may depend too much on others' approval or partnership. Self-assertion feels selfish or disruptive to the balance you seek. This challenges you to develop authentic identity within relationship - learning that true partnership requires two whole individuals.",
            challenges = listOf(
                "Identity dependent on relationship or others' approval",
                "Difficulty asserting yourself or saying no",
                "Self-erasure in pursuit of harmony",
                "Indecisiveness about personal wants and needs",
                "Feeling you don't exist outside of relationships",
                "Putting others' needs consistently before your own",
                "Struggling to know who you are independently"
            ),
            howToWorkAround = """
The work is developing a solid sense of self that can exist within relationship. True harmony doesn't require self-erasure - it requires two whole people choosing to relate. Your identity doesn't have to threaten relationship; authentic relationship actually requires it.

Practice making decisions based on what YOU want, not just what keeps peace or pleases others. Start small - choose what YOU want for dinner, what movie YOU want to see. Build your capacity to know and express your preferences without guilt.

Develop solo activities and interests that are yours alone. Spend time getting to know yourself outside the context of relationships. Your identity needs to exist independently of others' validation or partnership.

Learn that real harmony comes from two authentic individuals relating honestly, not from one person (you) constantly accommodating. Healthy relationships require both people to show up fully. Your willingness to compromise is a strength only when balanced with equally strong self-assertion.
            """.trimIndent(),
            strengths = listOf(
                "Learning authentic relationship skills through conscious work",
                "Developing strong sense of self that can truly connect",
                "Ability to see all sides without losing your center",
                "Capacity for genuine cooperation once self is established",
                "Understanding that real harmony requires honest individuals",
                "Diplomatic skills grounded in self-knowledge"
            ),
            examples = listOf(
                "Practice stating your preferences clearly in relationships",
                "Make important decisions based on what YOU truly want",
                "Develop hobbies and interests independent of partners",
                "Say no to maintain your boundaries and integrity",
                "Build friendships where you can be authentically yourself"
            )
        )
    )
}
