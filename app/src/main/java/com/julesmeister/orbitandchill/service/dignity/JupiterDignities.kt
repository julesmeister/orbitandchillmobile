package com.julesmeister.orbitandchill.service.dignity

import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation

/**
 * Jupiter dignity interpretations
 */
object JupiterDignities {
    val interpretations = mapOf(
        DignityType.DOMICILE to DignityInterpretation(
            planet = "Jupiter",
            sign = "Sagittarius/Pisces",
            dignityType = DignityType.DOMICILE,
            overview = "Jupiter in Sagittarius or Pisces is in its domicile, expressing expansion and wisdom naturally. In Sagittarius, Jupiter manifests as philosophical seeking and adventurous growth. In Pisces, as spiritual compassion and transcendent faith. Either placement enhances your optimism, generosity, and ability to find meaning.",
            strengths = listOf(
                "Natural optimism and faith in life",
                "Generous spirit and desire to give",
                "Ability to see meaning and possibility",
                "Enthusiasm for growth and expansion",
                "Wisdom through experience (Sagittarius) or intuition (Pisces)",
                "Natural teaching and inspiring abilities",
                "Capacity to uplift others and situations"
            ),
            howToUse = """
In Sagittarius: Your gift is seeking truth, meaning, and possibility. You're a natural philosopher, teacher, and adventurer. Use this in work involving teaching, travel, philosophy, or expanding consciousness. Your optimism isn't naivety - it's wisdom that sees potential. Share your vision generously. Explore widely - physically, intellectually, spiritually. Your enthusiasm inspires others to grow. Take risks on growth and learning. Your faith in possibility tends to create it.

In Pisces: Your gift is spiritual faith and universal compassion. You believe in the transcendent, the mystical, the possibility of grace. Use this in healing work, spiritual practice, creative inspiration, or service to others. Your faith isn't blind - it's connection to something larger. Trust your spiritual intuition. Give generously from genuine compassion. Your capacity to see the divine in everything can inspire profound opening in others.

Either way: Trust your natural optimism and generosity. Your faith in life's goodness is wisdom, not foolishness. Expand consciousness and possibility wherever you go. Give freely. Teach willingly. Inspire generously. Your enthusiasm is contagious - use it to uplift.
            """.trimIndent(),
            examples = listOf(
                "Share wisdom through teaching or inspiring others",
                "Explore growth through travel, education, or new experiences",
                "Give generously without keeping score",
                "See possibility and meaning even in challenging situations",
                "Connect to something larger than yourself through faith or philosophy"
            )
        ),

        DignityType.EXALTATION to DignityInterpretation(
            planet = "Jupiter",
            sign = "Cancer",
            dignityType = DignityType.EXALTATION,
            overview = "Jupiter exalted in Cancer brings nurturing wisdom and emotional generosity to peak expression. Your optimism is emotionally grounded and your faith includes compassionate care for others. You expand consciousness through emotional and familial connections.",
            strengths = listOf(
                "Generosity that includes genuine emotional care",
                "Wisdom expressed through nurturing and protection",
                "Optimism rooted in emotional security",
                "Ability to provide both material and emotional abundance",
                "Faith that includes caring for the vulnerable",
                "Teaching through example and emotional connection",
                "Creating emotional and material prosperity"
            ),
            howToUse = """
Your gift is abundant caring. You don't just believe in possibility - you nurture it into being. Use this in work involving caregiving, family, emotional support, or creating abundance for others. Your generosity isn't just philosophical - it's practical and caring.

Create emotional and material prosperity. You have exceptional ability to provide abundance that meets real needs. Whether through family, business, or community, you can create environments where people feel secure and possibility thrives. Your optimism is grounded in genuine care.

Teach through caring. Your wisdom is most powerful when expressed through emotional connection and practical support. You inspire others not just with ideas but with actual care and resources. Be generous with both your emotional presence and your material support.

Protect and nurture growth. You see potential in people and situations, and you have the ability to create the conditions for that potential to develop. Your faith combined with practical caring makes you exceptional at helping others flourish. Use this consciously to uplift families, communities, or causes you care about.
            """.trimIndent(),
            examples = listOf(
                "Provide both emotional support and practical resources",
                "Create abundance that serves families or communities",
                "Teach wisdom through caring example",
                "Nurture others' potential with genuine generosity",
                "Build emotional and material security for those you care about"
            )
        ),

        DignityType.DETRIMENT to DignityInterpretation(
            planet = "Jupiter",
            sign = "Gemini/Virgo",
            dignityType = DignityType.DETRIMENT,
            overview = "Jupiter in Gemini or Virgo (detriment) experiences tension between expansion and analysis. In Gemini, unified vision fragments into multiple perspectives. In Virgo, faith meets critical analysis. This challenges you to develop grounded wisdom that includes detailed understanding.",
            challenges = listOf(
                "Difficulty maintaining unified vision amid multiple perspectives (Gemini)",
                "Faith undermined by critical analysis or practical concerns (Virgo)",
                "Spreading energy too thin across many interests (Gemini)",
                "Optimism dampened by awareness of flaws and limitations (Virgo)",
                "Difficulty with both/and thinking - seeing details OR vision",
                "Cynicism replacing genuine faith",
                "Analysis paralysis preventing growth"
            ),
            howToWorkAround = """
For Gemini Jupiter: Your ability to see multiple perspectives is valuable - it prevents dogmatism. But develop capacity to synthesize diverse views into working wisdom. You don't need one absolute truth; you need functional understanding that integrates various truths. Your versatility is strength when it leads to broad wisdom, not when it fragments into scattered knowledge.

Practice depth alongside breadth. Your natural tendency is wide exploration. Balance this with going deep into selected areas. You can have both comprehensive knowledge and genuine expertise. Use your versatility to connect different fields, not just to dabble.

For Virgo Jupiter: Your critical thinking prevents blind faith - that's valuable. But learn that real wisdom can withstand analysis. Faith that survives honest questioning is stronger, not weaker. Your discernment can serve wisdom rather than undermining it. Practical understanding is a valid form of wisdom.

Develop faith in improvement. You may struggle with simple optimism, but you can believe in growth through conscious work. Your faith might look like "we can improve this" rather than "everything's fine." That's valid wisdom. Use analysis to serve growth, not to prevent it.

For both: Integration is key. Details serve vision, analysis deepens faith, criticism refines wisdom. You're developing grounded rather than blind optimism, detailed rather than vague understanding. This is valuable when complete.
            """.trimIndent(),
            strengths = listOf(
                "Wisdom that includes multiple perspectives (Gemini)",
                "Faith grounded in practical understanding (Virgo)",
                "Teaching through detailed knowledge",
                "Growth through learning and analysis",
                "Preventing dogmatism through questioning",
                "Developing comprehensive and practical wisdom"
            ),
            examples = listOf(
                "Synthesize diverse knowledge into useful wisdom",
                "Question beliefs to strengthen rather than destroy them",
                "Teach through detailed understanding and practical application",
                "Have faith in improvement through conscious work",
                "Balance breadth of knowledge with depth of expertise"
            )
        ),

        DignityType.FALL to DignityInterpretation(
            planet = "Jupiter",
            sign = "Capricorn",
            dignityType = DignityType.FALL,
            overview = "Jupiter in Capricorn (fall) experiences faith restricted by practical limitations and conservative caution. Optimism meets harsh reality. You may struggle to believe in possibilities when facing real constraints. This challenges you to develop realistic faith - learning that genuine optimism acknowledges limits.",
            challenges = listOf(
                "Faith dampened by awareness of limits and obstacles",
                "Optimism feeling naive or irresponsible",
                "Growth restricted by fear of failure or loss",
                "Generosity limited by need for security",
                "Difficulty believing in possibility amid real constraints",
                "Taking on responsibility without joy",
                "Cynicism or pessimism replacing natural optimism"
            ),
            howToWorkAround = """
The key is developing mature faith that includes reality. Real optimism doesn't deny limits - it works within them. You can believe in growth AND acknowledge obstacles. You can have faith AND be responsible. These aren't opposites; they're partners.

Reframe faith as patient building. You may not believe in sudden expansion or magical solutions, but you can have faith in what you build systematically. Your version of optimism might be "I can achieve this through sustained effort." That's wisdom, not pessimism. Trust the long game.

Practice responsible generosity. You fear giving too much or overextending, but you can be generous within sustainable limits. Giving what you can afford financially and energetically is genuine generosity. You don't have to give beyond your means to be generous.

Find meaning in mastery. Your path to wisdom may not be through philosophy or faith but through competence and achievement. The meaning you create through building real things in the real world is as valid as any spiritual truth. Your optimism can be "I can accomplish this" rather than "everything will work out."

Allow yourself cautious hope. You don't have to choose between naive optimism and cynical realism. Realistic hope that accounts for obstacles while believing in possibility is mature wisdom. Your careful faith, once established, is more solid than blind belief.
            """.trimIndent(),
            strengths = listOf(
                "Wisdom grounded in reality and experience",
                "Faith that survives real-world testing",
                "Growth through patient, sustained effort",
                "Responsible rather than reckless expansion",
                "Teaching practical wisdom and realistic hope",
                "Building real achievement through disciplined optimism"
            ),
            examples = listOf(
                "Have faith in what you can build through sustained effort",
                "Practice generous giving within sustainable limits",
                "Find meaning through mastery and real achievement",
                "Develop realistic hope that acknowledges obstacles",
                "Teach wisdom that includes practical constraints and real possibility"
            )
        )
    )
}
