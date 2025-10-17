package com.julesmeister.orbitandchill.service.dignity

import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.DignityInterpretation

/**
 * Uranus dignity interpretations
 */
object UranusDignities {
    val interpretations = mapOf(
        DignityType.DOMICILE to DignityInterpretation(
            planet = "Uranus",
            sign = "Aquarius",
            dignityType = DignityType.DOMICILE,
            overview = "Uranus in Aquarius expresses innovation and humanitarian vision in its natural element. Your ability to revolutionize and awaken consciousness operates freely. You're ahead of your time, seeing possibilities others haven't imagined yet.",
            strengths = listOf(
                "Natural innovation and revolutionary thinking",
                "Humanitarian vision that sees beyond current limitations",
                "Ability to liberate yourself and others from outdated patterns",
                "Unique, original perspective that challenges status quo",
                "Natural understanding of collective consciousness",
                "Genius-level insights in unconventional areas",
                "Freedom-loving spirit that refuses conformity"
            ),
            howToUse = """
Your gift is seeing the future before it arrives. You understand where humanity is heading, what's possible beyond current constraints. Use this in work involving innovation, technology, social progress, or awakening consciousness.

Don't apologize for being ahead of your time. Your unconventional ideas that seem radical today become tomorrow's normal. Trust your vision of what's possible. Share it boldly - some will understand.

Champion freedom and progress. You're here to liberate - yourself and others - from limiting patterns, outdated structures, oppressive systems. Use your revolutionary energy consciously. Break rules that deserve breaking. Create new paradigms.

Connect with like-minded rebels and innovators. You need a tribe that gets your vision. Find or create communities of change-makers, innovators, and free-thinkers. Together you can shift consciousness and create real change.
            """.trimIndent(),
            examples = listOf(
                "Pioneer technological or social innovations",
                "Challenge outdated systems and create new paradigms",
                "Build communities around progressive, humanitarian ideals",
                "Use your unique perspective to solve collective problems",
                "Inspire others to think beyond current limitations"
            )
        ),

        DignityType.EXALTATION to DignityInterpretation(
            planet = "Uranus",
            sign = "Scorpio",
            dignityType = DignityType.EXALTATION,
            overview = "Uranus is exalted in Scorpio, bringing transformative breakthroughs and regenerative innovation. Your ability to revolutionize at deep psychological and spiritual levels is enhanced. You see through surface appearances to fundamental truths that need changing.",
            strengths = listOf(
                "Deep transformative insights and breakthroughs",
                "Ability to revolutionize at psychological and spiritual levels",
                "Penetrating awareness that sees hidden patterns",
                "Power to catalyze profound change in self and others",
                "Combining intuitive depth with innovative vision",
                "Fearless exploration of taboo or hidden subjects",
                "Regenerative innovation that transforms from within"
            ),
            howToUse = """
Your gift is revolutionary transformation at the deepest levels. You don't just change surface structures - you transform fundamental patterns. Use this in depth psychology, transformative healing, occult sciences, or any work requiring profound change.

Trust your penetrating insights. You see what's hidden beneath the surface - the shadow patterns, the taboo truths, the hidden structures that need revolutionizing. Your willingness to look where others won't gives you transformative power.

Use your intensity for liberation. Your combination of Uranian breakthrough with Scorpionic depth is rare and powerful. You can free yourself and others from deep psychological patterns, ancestral traumas, or collective shadows. This is profound healing work.

Embrace the dark side of transformation. Real change often requires destruction before creation. You're not afraid to tear down what needs to go. Use this power consciously and ethically. Transform rather than merely destroy.
            """.trimIndent(),
            examples = listOf(
                "Facilitate deep psychological or spiritual breakthroughs",
                "Revolutionize understanding of taboo or hidden subjects",
                "Transform shadow patterns in self and collective",
                "Use occult or esoteric knowledge for liberation",
                "Catalyze profound regenerative change"
            )
        ),

        DignityType.DETRIMENT to DignityInterpretation(
            planet = "Uranus",
            sign = "Leo",
            dignityType = DignityType.DETRIMENT,
            overview = "Uranus in Leo may struggle between individual expression and collective innovation. You want to be uniquely yourself AND serve progressive ideals. Personal creativity meets revolutionary consciousness. This challenges you to find innovative self-expression that serves something larger.",
            challenges = listOf(
                "Tension between personal ego and collective consciousness",
                "Wanting to be special while rejecting ego and hierarchy",
                "Revolutionary ideals conflicting with personal creative needs",
                "Difficulty balancing self-expression with group harmony",
                "Either too individualistic or too collective - struggle finding balance",
                "Creative expression that feels selfish vs. service that feels self-negating"
            ),
            howToWorkAround = """
The key is integration: your unique creative genius can serve collective progress. You don't have to choose between being special and serving the whole. In fact, the collective needs your individual brilliance.

Develop revolutionary self-expression. Let your creativity serve innovation and progress. Your personal artistic or creative gifts can open new possibilities for others. Be boldly yourself in service to something larger. Authentic individuality actually serves collective evolution.

Practice ego-free confidence. You can shine without needing to be better than others. Your light serves to illuminate possibilities, not to dominate. Creative self-expression that's generous and inclusive rather than competitive.

Lead through innovative inspiration. You can be central, visible, creative AND serve collective progress. Your personal expression becomes revolutionary when it shows others new ways of being. Shine your light to help others see their own possibilities.
            """.trimIndent(),
            strengths = listOf(
                "Unique creative gifts that can inspire collective change",
                "Personal charisma serving progressive ideals",
                "Innovative self-expression that opens new possibilities",
                "Leadership that balances ego with service",
                "Learning to shine while serving something larger"
            ),
            examples = listOf(
                "Express creativity that challenges conventions and inspires change",
                "Lead innovative movements with personal charisma",
                "Use your unique talents to serve collective progress",
                "Create art or expression that revolutionizes consciousness",
                "Shine brightly while remaining connected to collective needs"
            )
        ),

        DignityType.FALL to DignityInterpretation(
            planet = "Uranus",
            sign = "Taurus",
            dignityType = DignityType.FALL,
            overview = "Uranus in Taurus resists change in favor of stability. Innovation meets resistance, revolution meets immovability. You may struggle between needing security and needing freedom. This challenges you to create sustainable innovation - change that lasts.",
            challenges = listOf(
                "Resistance to change despite need for freedom",
                "Instability in material security or values",
                "Sudden disruptions to financial or material stability",
                "Difficulty finding ground while seeking liberation",
                "Either stuck in inertia or destabilizing what needs stability",
                "Revolutionary ideals meeting practical reality"
            ),
            howToWorkAround = """
The work is grounding revolution - learning to innovate within material reality rather than escaping it. Real freedom requires solid foundation. Sustainable change respects what needs stability while transforming what needs changing.

Practice gradual innovation. You have both Uranian need for change and Taurean need for security. Honor both. Create change slowly enough to remain grounded. Revolutionary doesn't always mean sudden. Sometimes the most radical act is sustainable transformation.

Build financial and material freedom. Use Uranian innovation to create new forms of security and abundance. You might find unconventional ways to achieve material stability - freelancing, passive income, alternative lifestyles. Freedom and security aren't opposites when you're creative.

Revolutionize your relationship with the material world. Question inherited values about money, possession, and security. Create new paradigms for material wellbeing that honor both freedom and stability. Your challenge can become unique wisdom about sustainable living.
            """.trimIndent(),
            strengths = listOf(
                "Learning to ground innovation in practical reality",
                "Creating sustainable change rather than disruptive chaos",
                "Developing new paradigms for material security",
                "Innovative approaches to finance and resources",
                "Building freedom on solid foundations"
            ),
            examples = listOf(
                "Create innovative but sustainable approaches to finances",
                "Challenge conventional values while maintaining stability",
                "Build freedom through practical, grounded means",
                "Revolutionize material world gradually and sustainably",
                "Find security in unconventional but stable ways"
            )
        )
    )
}
