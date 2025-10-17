package com.julesmeister.orbitandchill.service.dignity

import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation

/**
 * Neptune dignity interpretations
 */
object NeptuneDignities {
    val interpretations = mapOf(
        DignityType.DOMICILE to DignityInterpretation(
            planet = "Neptune",
            sign = "Pisces",
            dignityType = DignityType.DOMICILE,
            overview = "Neptune in Pisces expresses spirituality and imagination in its natural element. Your connection to the divine and creative inspiration flows without bounds. You dissolve barriers between seen and unseen, material and spiritual, self and universe.",
            strengths = listOf(
                "Natural spiritual connection and mystical awareness",
                "Boundless imagination and creative inspiration",
                "Compassion that extends to all beings",
                "Ability to transcend ego and merge with the divine",
                "Psychic sensitivity and intuitive knowing",
                "Artistic inspiration from transcendent sources",
                "Healing presence that works through love and faith"
            ),
            howToUse = """
Your gift is access to the transcendent, the mystical, the divine. You're naturally connected to dimensions beyond material reality. Use this in spiritual practice, creative arts, healing work, or any field requiring access to the invisible.

Trust your spiritual intuition. You know things you can't explain, sense realities others don't perceive. This isn't imagination - it's genuine connection to subtle dimensions. Develop and honor your mystical gifts. They're your greatest resource.

Create from inspired states. Your best work comes when you're channeling something beyond yourself. Art, music, poetry, healing - whatever your medium, let yourself be a vessel for transcendent beauty and truth. Your inspired creations can touch souls and open hearts.

Serve through compassionate presence. You have natural healing ability that works through empathy, faith, and love. Your presence itself can be healing. Use this consciously in service to others. Your capacity for unconditional compassion is rare and precious.
            """.trimIndent(),
            examples = listOf(
                "Develop spiritual practices that connect you to the divine",
                "Create art that channels transcendent beauty and truth",
                "Offer healing through compassionate, empathic presence",
                "Trust and develop your psychic and intuitive gifts",
                "Serve others through selfless love and spiritual wisdom"
            )
        ),

        DignityType.EXALTATION to DignityInterpretation(
            planet = "Neptune",
            sign = "Cancer",
            dignityType = DignityType.EXALTATION,
            overview = "Neptune is exalted in Cancer, expressing emotional intuition and psychic sensitivity at peak levels. Your ability to nurture through spiritual connection is enhanced. You feel others' feelings, sense emotional undercurrents, and provide comfort through transcendent love.",
            strengths = listOf(
                "Exceptional psychic and emotional sensitivity",
                "Nurturing through spiritual and unconditional love",
                "Deep emotional and spiritual intuition",
                "Ability to heal through empathic presence",
                "Connection to ancestral and collective memory",
                "Compassionate caring that transcends personal attachment",
                "Creating sanctuary and spiritual home"
            ),
            howToUse = """
Your gift is spiritual nurturing - caring that includes transcendent love and psychic sensitivity. You don't just provide material comfort; you offer soul-level healing through your empathic presence. Use this in healing professions, spiritual counseling, or any caregiving that includes the soul.

Trust your emotional and psychic intuition about what others need. You sense feelings beneath words, needs beneath requests. This makes you exceptionally capable of providing what truly helps, not just what's asked for. Your empathy is a profound healing gift.

Create spaces of spiritual sanctuary. Whether physical home or emotional presence, you can provide refuge that nurtures body and soul. People feel safe with you at deep levels. Use this to help others heal, find peace, and reconnect with their own spiritual nature.

Honor your need for solitude and spiritual renewal. Your empathic sensitivity means you absorb emotional and psychic energy. You need time alone, near water, in nature, or in spiritual practice to cleanse and renew. This isn't selfishness - it's necessary for you to maintain your healing capacity.
            """.trimIndent(),
            examples = listOf(
                "Provide healing that addresses soul and spirit, not just symptoms",
                "Create sacred spaces of emotional and spiritual sanctuary",
                "Use your psychic sensitivity to sense others' true needs",
                "Nurture others with unconditional, transcendent love",
                "Connect to ancestral wisdom and collective healing"
            )
        ),

        DignityType.DETRIMENT to DignityInterpretation(
            planet = "Neptune",
            sign = "Virgo",
            dignityType = DignityType.DETRIMENT,
            overview = "Neptune in Virgo may struggle with surrendering to the mystical, as analysis blocks intuition. The transcendent meets the practical, faith meets skepticism. This challenges you to bridge service and spirituality, finding the divine in the details.",
            challenges = listOf(
                "Difficulty trusting intuition due to analytical mind",
                "Spiritual ideals undermined by practical concerns",
                "Confusion between what's real and what's imagined",
                "Either lost in details or lost in dreams - struggle integrating",
                "Difficulty with formless spirituality - need practical application",
                "Skepticism preventing genuine faith or surrender"
            ),
            howToWorkAround = """
The key is spiritualizing service - bringing the transcendent into practical work. You may not access Neptune through meditation or mysticism, but through devoted service, healing work, or finding the sacred in daily life.

Develop practical spirituality. Your path to the divine may be through service, work, healing, or caring for body and earth. Tending gardens, preparing food, healing bodies, serving others - these are valid spiritual practices. The sacred is in the details when approached with reverence.

Trust intuition through the body. Your intuitive knowing may come through physical sensations, gut feelings, or noticing details others miss. This is valid spiritual sensitivity. You sense energy and truth through practical awareness, not through transcendent vision.

Use discernment to serve genuine spirituality. Your analytical nature prevents delusion and false spirituality. This is valuable. You can distinguish real healing from empty promises, genuine service from spiritual bypassing. Use this to create grounded, effective spiritual practice.
            """.trimIndent(),
            strengths = listOf(
                "Spirituality grounded in practical service",
                "Healing work that combines intuition with skill",
                "Discernment that prevents delusion",
                "Finding the sacred in ordinary life and service",
                "Developing faith through devotional work"
            ),
            examples = listOf(
                "Practice spirituality through service and healing work",
                "Find the divine in nature, body, and daily life",
                "Trust bodily intuition and subtle physical awareness",
                "Use discernment to support genuine spiritual practice",
                "Bring devotion and reverence to practical tasks"
            )
        ),

        DignityType.FALL to DignityInterpretation(
            planet = "Neptune",
            sign = "Capricorn",
            dignityType = DignityType.FALL,
            overview = "Neptune in Capricorn must manifest dreams within material constraints. The transcendent meets harsh reality, spirituality meets worldly ambition. You may struggle to maintain faith when facing material limitations. This challenges you to spiritualize ambition and manifest the ideal in the real.",
            challenges = listOf(
                "Spiritual ideals seeming naive or impractical",
                "Difficulty maintaining faith amid material constraints",
                "Dreams crushed by reality or responsibility",
                "Cynicism replacing spiritual sensitivity",
                "Either abandoning dreams for practicality or dreams without grounding",
                "Confusion about integrating spiritual and worldly goals"
            ),
            howToWorkAround = """
The work is manifesting the ideal in material form - bringing heaven to earth rather than escaping earth for heaven. Real spirituality transforms the world, doesn't just transcend it.

Practice spiritual ambition. Use Neptunian vision to imagine better structures, more compassionate systems, more beautiful achievements. Then use Capricorn discipline to actually build them. Dreams that manifest in material form are more powerful than dreams alone.

Find the divine in achievement. Your path to spirituality may be through mastery, professional excellence, or building something meaningful. The sacred work of creating lasting value, serving through competence, building structures that help others - this is valid spiritual practice.

Develop realistic faith. You may struggle with naive optimism, but you can have mature faith - belief in what can be built through sustained effort. Faith that works with reality rather than denying it. Grounded spirituality that acknowledges limits while still reaching for transcendence.
            """.trimIndent(),
            strengths = listOf(
                "Manifesting spiritual ideals in material form",
                "Faith grounded in reality and built through work",
                "Spirituality expressed through professional excellence",
                "Building systems that serve both material and spiritual needs",
                "Learning to bring heaven to earth"
            ),
            examples = listOf(
                "Build institutions or structures that embody spiritual ideals",
                "Pursue professional mastery as spiritual practice",
                "Manifest dreams through disciplined, sustained work",
                "Create beauty and meaning within material constraints",
                "Develop faith that works with reality to transform it"
            )
        )
    )
}
