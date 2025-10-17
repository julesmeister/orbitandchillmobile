package com.julesmeister.orbitandchill.service.dignity

import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation

/**
 * Mercury dignity interpretations
 */
object MercuryDignities {
    val interpretations = mapOf(
        DignityType.DOMICILE to DignityInterpretation(
            planet = "Mercury",
            sign = "Gemini/Virgo",
            dignityType = DignityType.DOMICILE,
            overview = "Mercury in Gemini or Virgo is in its domicile, giving exceptional mental abilities and communication skills. In Gemini, Mercury expresses through versatile thinking and social communication. In Virgo, it manifests as analytical precision and practical intelligence. Either way, your mind works quickly, clearly, and effectively.",
            strengths = listOf(
                "Quick, agile mind that grasps concepts easily",
                "Natural communication and articulation skills",
                "Ability to learn, process, and share information effortlessly",
                "Versatility in thinking (Gemini) or analytical precision (Virgo)",
                "Curiosity and mental engagement with the world",
                "Excellent problem-solving and reasoning abilities",
                "Natural teaching and explaining skills"
            ),
            howToUse = """
Trust your mental abilities - they're exceptional. Your mind is your greatest tool. Use it in work that requires thinking, communicating, analyzing, or teaching. You have natural intelligence that others lack.

In Gemini: Embrace versatility. Your ability to understand multiple perspectives, learn various subjects, and communicate across different contexts is a gift. Don't let others make you feel scattered - you're mentally agile. Use this in roles requiring adaptability, social communication, writing, or connecting diverse ideas.

In Virgo: Embrace precision. Your analytical mind catches details others miss. Your ability to organize information, solve practical problems, and think systematically is invaluable. Use this in work requiring accuracy, analysis, editing, or practical application of intelligence.

Keep your mind engaged. You need mental stimulation like others need air. Read, learn, converse, write, analyze. Boredom is your enemy - intellectual engagement is your joy. Make space for learning and mental play.
            """.trimIndent(),
            examples = listOf(
                "Use your communication skills in writing, teaching, or speaking",
                "Engage in continuous learning across multiple subjects",
                "Apply analytical thinking to solve complex problems",
                "Connect people and ideas through your versatile understanding",
                "Share your knowledge generously - teaching comes naturally"
            )
        ),

        DignityType.EXALTATION to DignityInterpretation(
            planet = "Mercury",
            sign = "Virgo",
            dignityType = DignityType.EXALTATION,
            overview = "Mercury exalted in Virgo brings precision, analytical power, and practical intelligence to peak expression. Your mind excels at detailed analysis, problem-solving, and useful application of knowledge. You think systematically and communicate with clarity and purpose.",
            strengths = listOf(
                "Exceptional analytical and critical thinking",
                "Attention to detail that catches what others miss",
                "Practical intelligence applied to real problems",
                "Systematic, organized thought processes",
                "Ability to refine and perfect ideas or systems",
                "Clear, precise communication",
                "Skill in editing, improving, and optimizing"
            ),
            howToUse = """
Your gift is making things better through intelligent analysis. You see flaws, inefficiencies, and areas for improvement that others miss. This isn't being critical - it's seeing clearly. Use this in work requiring quality control, editing, system design, or process improvement.

Apply your mind practically. Your intelligence isn't just theoretical - you can solve real-world problems. Look for roles where your analysis leads to tangible improvements. Your thinking creates value when applied to practical challenges.

Organize complexity into clarity. You can take chaotic information and systematize it. Your ability to create order from disorder is valuable in any field. Use this skill to help others understand complex topics or to design efficient systems.

Refine and perfect. You have natural editorial skills - whether editing writing, debugging code, or improving processes. Your attention to detail combined with systematic thinking makes you exceptional at refinement. Trust your instinct that "this could be better" and make it so.
            """.trimIndent(),
            examples = listOf(
                "Excel in fields requiring precision: editing, programming, analysis",
                "Improve systems and processes through careful analysis",
                "Teach or explain complex topics with clarity",
                "Organize information into useful, systematic structures",
                "Apply intelligence to solve practical, real-world problems"
            )
        ),

        DignityType.DETRIMENT to DignityInterpretation(
            planet = "Mercury",
            sign = "Sagittarius/Pisces",
            dignityType = DignityType.DETRIMENT,
            overview = "Mercury in Sagittarius or Pisces (detriment) experiences tension between detail and vision, or logic and intuition. In Sagittarius, precise thinking meets expansive philosophy. In Pisces, rational analysis meets intuitive feeling. This challenges you to integrate different ways of knowing.",
            challenges = listOf(
                "Difficulty with details, precision, or focused thinking",
                "Tendency to overgeneralize or miss important specifics (Sagittarius)",
                "Confusion between logic and intuition (Pisces)",
                "Communication that's inspiring but imprecise",
                "Scattered thinking or difficulty organizing thoughts",
                "Either too abstract or too impressionistic",
                "Struggling to explain intuitive insights logically"
            ),
            howToWorkAround = """
The key is integration, not choosing between vision and detail, or logic and intuition. Both are valuable - you're learning to use them together.

For Sagittarius Mercury: Your strength is seeing the big picture and understanding meaning. Don't let others' focus on details make you feel less intelligent - you think in patterns and principles. But do develop skills in precision and follow-through. Partner with detail-oriented people. Use tools and systems to track specifics while you focus on vision and meaning.

For Pisces Mercury: Your strength is intuitive understanding and holistic perception. Your mind works through images, feelings, and connections that transcend logic. This is a valid form of intelligence. But develop ways to translate intuitive knowing into communicable form. Practice grounding insights in examples. Use creative expression (art, music, poetry) when logic fails.

Honor your natural thinking style while consciously developing the opposite skill. You don't need to abandon vision for detail or intuition for logic - you need both, integrated.
            """.trimIndent(),
            strengths = listOf(
                "Philosophical understanding and meaning-making (Sagittarius)",
                "Intuitive, holistic perception (Pisces)",
                "Ability to see connections others miss",
                "Inspiring, visionary communication",
                "Understanding that transcends pure logic",
                "Integrating multiple ways of knowing when developed"
            ),
            examples = listOf(
                "Use your visionary thinking in philosophy, teaching, or inspiring others",
                "Partner with detail-oriented people for implementation",
                "Express intuitive insights through creative mediums",
                "Focus on meaning and patterns rather than trying to master all details",
                "Develop systems and tools to compensate for areas of difficulty"
            )
        ),

        DignityType.FALL to DignityInterpretation(
            planet = "Mercury",
            sign = "Pisces",
            dignityType = DignityType.FALL,
            overview = "Mercury in Pisces (fall) experiences dissolution of clear thinking into intuitive impressions. Logical analysis becomes difficult when everything feels interconnected. You may struggle with practical communication or distinguishing facts from feelings. This challenges you to develop intuitive intelligence.",
            challenges = listOf(
                "Difficulty with linear, logical thinking",
                "Facts and feelings blur together",
                "Trouble communicating clearly or practically",
                "Mental boundaries dissolving - absorbing others' thoughts",
                "Difficulty with details, precision, or analytical thinking",
                "Feeling others don't understand your way of thinking",
                "Getting lost in imagination or fantasy"
            ),
            howToWorkAround = """
Accept that your mind works differently - through intuition, imagery, feeling, and holistic perception rather than linear logic. This is not inferior intelligence; it's a different kind of knowing.

Develop ways to translate intuitive insights into shareable form. Your mind grasps truth through feeling and image. When you need to communicate, use: metaphors and stories rather than logical arguments, creative expression (art, music, poetry), examples and demonstrations rather than abstract explanation. Find people who speak your language.

Protect your mental space. You absorb others' thoughts and the emotional atmosphere. This makes logical thinking impossible in chaotic environments. You need quiet, solitude, and peace to think clearly. Create boundaries around your mental space.

Use your intuitive intelligence where it excels: creative work, healing arts, spiritual practices, artistic expression, counseling or therapy (feeling into others), mystical or transcendent understanding. Your mind is built for different territory than Mercurial precision - honor that.

Ground intuitive insights practically. Partner with logical thinkers. Use tools and systems for practical tasks. Don't expect your mind to excel at detail or analysis - that's not what it's for. Your gift is seeing the unseen, feeling the unfelt, knowing the unknowable.
            """.trimIndent(),
            strengths = listOf(
                "Profound intuitive and psychic sensitivity",
                "Holistic understanding that grasps the whole",
                "Creative and imaginative thinking",
                "Empathic perception of others' thoughts and feelings",
                "Access to transpersonal and spiritual intelligence",
                "Ability to communicate through art, image, and symbol"
            ),
            examples = listOf(
                "Use your intuitive mind in creative, healing, or spiritual work",
                "Communicate through art, poetry, or metaphor rather than logic",
                "Create quiet, peaceful environments for clear thinking",
                "Trust your intuitive hits even when you can't explain them",
                "Partner with analytical thinkers for practical matters"
            )
        )
    )
}
