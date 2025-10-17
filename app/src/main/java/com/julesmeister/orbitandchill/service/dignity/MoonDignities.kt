package com.julesmeister.orbitandchill.service.dignity

import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation

/**
 * Moon dignity interpretations
 */
object MoonDignities {
    val interpretations = mapOf(
        DignityType.DOMICILE to DignityInterpretation(
            planet = "Moon",
            sign = "Cancer",
            dignityType = DignityType.DOMICILE,
            overview = "The Moon in Cancer is in its domicile, expressing emotional depth and nurturing instincts in their most natural form. You feel deeply and instinctively understand emotional needs - yours and others'. This placement gives powerful intuition, strong connection to family and home, and the ability to create emotional safety.",
            strengths = listOf(
                "Natural emotional intelligence and empathy",
                "Instinctive understanding of what others need emotionally",
                "Deep connection to home, family, and roots",
                "Powerful intuition that guides you reliably",
                "Ability to create safe, nurturing environments",
                "Emotional memory that remembers everything",
                "Capacity to mother and care for others naturally"
            ),
            howToUse = """
Trust your feelings and emotional instincts - they're your superpower. Your ability to sense what others need emotionally is a rare gift. Use it in caregiving roles, counseling, or any work involving emotional support.

Create a sanctuary at home. Your need for a safe, comfortable nest isn't weakness - it's your source of strength. When your home feels right, you thrive. Invest in making your space truly nurturing.

Honor your emotional nature. You're not "too sensitive" - you're emotionally attuned. Let yourself feel fully without judgment. Your emotions are wisdom, not weakness. Share your gift for creating emotional safety with others.

Use your intuition actively. Your gut feelings about people and situations are usually right. Pay attention to your emotional responses - they're giving you important information. Trust what you feel about a person or situation.
            """.trimIndent(),
            examples = listOf(
                "Create a warm, welcoming home that feels like a sanctuary",
                "Use your emotional attunement in helping professions or caregiving",
                "Trust your intuition about people and situations",
                "Nurture others through cooking, creating comfort, or emotional support",
                "Stay connected to family and roots while maintaining healthy boundaries"
            )
        ),

        DignityType.EXALTATION to DignityInterpretation(
            planet = "Moon",
            sign = "Taurus",
            dignityType = DignityType.EXALTATION,
            overview = "The Moon exalted in Taurus brings stable, grounded emotional nature. Your feelings are steady and reliable, not prone to excessive fluctuation. You find emotional security through material comfort, sensual pleasure, and connection to nature. This placement elevates the Moon's nurturing quality, giving you exceptional ability to provide emotional stability.",
            strengths = listOf(
                "Emotional stability and reliability",
                "Capacity to stay calm in emotional storms",
                "Finding security through physical comfort and beauty",
                "Grounded intuition rooted in body wisdom",
                "Ability to create lasting emotional foundations",
                "Patience with emotional processes",
                "Natural contentment and peace"
            ),
            howToUse = """
Your emotional steadiness is your gift to others. In times of crisis or instability, you're the rock. People come to you because you don't panic or overreact. Use this in roles that require emotional stability under pressure.

Ground your emotions through physical experiences. Nature, good food, comfortable surroundings, physical touch - these aren't luxuries for you, they're how you process feelings. Create routines that include sensory comfort and beauty.

Trust your body's wisdom. Your intuition speaks through physical sensations - gut feelings, tension, relaxation. Pay attention to how situations make you feel physically. Your body knows before your mind does.

Build emotional security through tangible things. Unlike others who need constant change, you thrive with stability, routine, and material comfort. This isn't shallow - it's how you create the foundation for emotional well-being. Honor your need for security and beauty.
            """.trimIndent(),
            examples = listOf(
                "Be the calm, steady presence in emotional situations",
                "Create beautiful, comfortable spaces that soothe emotions",
                "Use nature, gardening, or physical activities to process feelings",
                "Build financial and material security for emotional peace",
                "Offer practical care and comfort to those in distress"
            )
        ),

        DignityType.DETRIMENT to DignityInterpretation(
            planet = "Moon",
            sign = "Capricorn",
            dignityType = DignityType.DETRIMENT,
            overview = "The Moon in Capricorn (detriment) experiences emotional restriction and difficulty with vulnerability. Feelings meet demands for control and practical achievement. You may struggle to express emotions freely or feel they're weakness rather than wisdom. This challenges you to develop emotional maturity - learning that feelings can be both acknowledged and managed.",
            challenges = listOf(
                "Feeling emotions are weak, childish, or inappropriate",
                "Difficulty expressing vulnerability or asking for emotional support",
                "Tendency to suppress feelings in favor of responsibility",
                "Feeling you must be strong for others, never needing comfort",
                "Cold or distant emotional expression",
                "Melancholy or depression from emotional suppression",
                "Difficulty nurturing yourself or accepting nurturing"
            ),
            howToWorkAround = """
The key is emotional maturity, not emotional suppression. True maturity includes acknowledging feelings while maintaining function. You don't have to choose between being capable and being human.

Learn that strength includes vulnerability. The strongest people can admit when they're hurt, scared, or need support. Your instinct to handle everything alone comes from fear, not strength. Real power includes knowing when to lean on others.

Give yourself permission to have needs. You spend so much energy being responsible and capable for others. Who takes care of you? Schedule self-care like you would any important responsibility. Your needs matter as much as your duties.

Practice emotional expression in safe contexts. Find trusted people or therapeutic settings where you can practice being vulnerable. Start small - naming your feelings, asking for small comforts. You don't have to be "on" all the time.

Recognize that emotions inform good decisions. Your instinct to be practical is valuable, but emotions give you important information. A decision that makes practical sense but feels wrong usually is wrong. Integrate feelings with logic.
            """.trimIndent(),
            strengths = listOf(
                "Developing genuine emotional maturity through conscious work",
                "Ability to function even when emotionally challenged",
                "Emotional self-reliance and resilience",
                "Capacity to provide stable emotional authority",
                "Learning to integrate feelings with practical wisdom",
                "Teaching others that strength includes vulnerability"
            ),
            examples = listOf(
                "Schedule regular self-care as seriously as work responsibilities",
                "Practice naming emotions even if you don't fully express them",
                "Find trusted people with whom you can be vulnerable",
                "Recognize that asking for help is strength, not weakness",
                "Allow yourself to receive nurturing from others"
            )
        ),

        DignityType.FALL to DignityInterpretation(
            planet = "Moon",
            sign = "Scorpio",
            dignityType = DignityType.FALL,
            overview = "The Moon in Scorpio (fall) experiences emotional intensity that can overwhelm natural lunar receptivity. Feelings become compulsive or controlling rather than flowing. You may struggle with emotional manipulation or being manipulated. Security feels impossible without total control. This challenges you to develop emotional power without control.",
            challenges = listOf(
                "Emotions that feel overwhelming, obsessive, or compulsive",
                "Difficulty trusting or feeling emotionally safe",
                "Tendency to manipulate through emotions or be manipulated",
                "All-or-nothing emotional patterns",
                "Holding grudges or struggling to forgive",
                "Fear of vulnerability leading to emotional armor",
                "Emotional intensity that frightens others or yourself"
            ),
            howToWorkAround = """
The work is learning that vulnerability is strength, not weakness. Real emotional power comes from allowing feelings without being controlled by them, trusting without demanding guarantees, connecting deeply without possessing.

Your emotional intensity is a gift, not a curse - but it needs conscious channeling. Your capacity to feel deeply gives you profound psychological insight, transformative power, and genuine intimacy. The challenge is feeling without being overwhelmed.

Practice emotional trust in small doses. You want total security before being vulnerable, but trust is built gradually. Start with small risks, small shares, small openings. Let people prove themselves over time rather than testing them immediately.

Transform rather than control. Your instinct when feeling unsafe is to control the situation or person. But real safety comes from your own emotional strength and resilience, not from controlling others. Work on your capacity to handle feelings rather than preventing them.

Use your emotional power for healing, not manipulation. You have profound ability to see into emotional depths - yours and others'. This can be used to heal or to harm. Commit to using your insight for genuine connection and transformation, not for power games.
            """.trimIndent(),
            strengths = listOf(
                "Profound emotional depth and psychological insight",
                "Capacity for genuine emotional transformation",
                "Ability to handle intense feelings others avoid",
                "Deep loyalty once trust is earned",
                "Power to facilitate emotional healing in others",
                "Understanding of emotional complexity and shadow"
            ),
            examples = listOf(
                "Channel emotional intensity into therapy, psychology, or healing work",
                "Practice gradual trust rather than all-or-nothing patterns",
                "Use your insight to understand, not to manipulate",
                "Allow yourself to feel vulnerable in safe relationships",
                "Transform emotional wounds through conscious healing work"
            )
        )
    )
}
