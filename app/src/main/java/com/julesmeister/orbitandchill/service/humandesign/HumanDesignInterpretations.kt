package com.julesmeister.orbitandchill.service.humandesign

import com.julesmeister.orbitandchill.service.humandesign.Authority
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignType

/**
 * Human Design Interpretations
 *
 * Narrative interpretations for Types, Authorities, Profiles, and Centers.
 */
object HumanDesignInterpretations {

    // ── Type interpretations ─────────────────────────────────────────────

    data class TypeInterpretation(
        val description: String,
        val strengths: String,
        val challenges: String,
        val lifeAdvice: String
    )

    fun getTypeInterpretation(type: HumanDesignType): TypeInterpretation = when (type) {
        HumanDesignType.MANIFESTOR -> TypeInterpretation(
            description = "You are an initiator — one of the rare people designed to set things in motion. You have a closed and repelling aura that gives you independence but can intimidate others. About 9% of the population shares your type.",
            strengths = "You have a natural ability to make things happen without waiting for external permission. Your energy field is powerful and impactful — when you walk into a room, people feel it. You're here to initiate new cycles, projects, and movements.",
            challenges = "Your biggest challenge is anger that builds when you feel controlled or restricted. Others may try to slow you down or question your actions. Learning to inform — not ask permission, but inform — before acting is key to reducing resistance.",
            lifeAdvice = "Your strategy is to inform others before you act. This isn't asking permission — it's keeping people in the loop so they don't feel blindsided. When you live correctly, you experience peace instead of anger."
        )
        HumanDesignType.GENERATOR -> TypeInterpretation(
            description = "You are a life force — a powerful builder with sustainable energy when doing work that lights you up. Your open and enveloping aura draws life to you. About 37% of the population are pure Generators.",
            strengths = "You have a defined Sacral center that gives you consistent, sustainable life force energy. When you're doing work you love, you have more energy at the end of the day than when you started. Your gut response is your most reliable compass.",
            challenges = "Frustration is your signal that you're not following your response. You may have been conditioned to initiate rather than respond, leading to dead-end commitments. The hardest lesson: you can't figure out your life with your mind — your body knows.",
            lifeAdvice = "Wait to respond. Your Sacral speaks through sounds (uh-huh for yes, uh-uh for no) and gut feelings. When something shows up in your reality and your gut says YES, that's your green light. Satisfaction is your signature of correct living."
        )
        HumanDesignType.MANIFESTING_GENERATOR -> TypeInterpretation(
            description = "You are a multi-passionate powerhouse — a Generator with a direct connection to manifestation. You're designed to move fast, pivot often, and do many things at once. About 33% of the population shares your type.",
            strengths = "You combine the sustainable Sacral energy of a Generator with the initiating power of a Manifestor. You're naturally efficient, often finding shortcuts others miss. Your ability to juggle multiple passions isn't scattered — it's your design.",
            challenges = "You may feel frustrated when forced to follow linear paths or do one thing at a time. Your speed can mean skipping steps, which sometimes requires going back. Others may judge your changing interests as flaky — it's not, it's your multi-passionate nature.",
            lifeAdvice = "Like Generators, wait to respond — but once you respond, move fast and inform others. It's correct for you to have many interests. If something stops lighting you up, you're designed to pivot. Satisfaction is your sign you're on track."
        )
        HumanDesignType.PROJECTOR -> TypeInterpretation(
            description = "You are a guide — designed to see deeply into others and direct their energy wisely. Your focused and absorbing aura penetrates into the other. About 20% of the population are Projectors.",
            strengths = "You have a gift for seeing how others can best use their energy. You're a natural advisor, manager, and guide. When recognized and invited, your insights land with profound impact. You see systems and people with unusual clarity.",
            challenges = "Bitterness comes when you give guidance that wasn't asked for, or when your gifts aren't recognized. You may push to keep up with Generators' pace, leading to exhaustion. Your energy isn't designed for sustained doing — it's designed for directing.",
            lifeAdvice = "Wait for the invitation — especially for big life decisions (career, relationships, home). Study and master a system that interests you, so you're ready when recognition comes. Rest is not laziness for you — it's essential. Success is your signature."
        )
        HumanDesignType.REFLECTOR -> TypeInterpretation(
            description = "You are a mirror — designed to reflect the health of your community back to it. With no defined centers, you are completely open to the world. You are extraordinarily rare — about 1% of the population.",
            strengths = "You can experience life through every possible perspective. You're the ultimate empath, able to sense the health of any environment immediately. When you're in the right place with the right people, you become a wise barometer for the community.",
            challenges = "With no fixed energy, you may struggle with identity — 'Who am I?' is a lifelong question. Disappointment comes when you rush decisions or settle in unhealthy environments. You absorb and amplify everything around you, making environment crucial.",
            lifeAdvice = "Wait a full lunar cycle (28 days) before making major decisions. Talk through your options with trusted friends. Your clarity comes through the Moon's transit of your chart. Your environment IS your health — choose where and with whom you spend time carefully. Surprise is your signature."
        )
    }

    // ── Authority interpretations ────────────────────────────────────────

    fun getAuthorityInterpretation(authority: Authority): String = when (authority) {
        Authority.EMOTIONAL -> "Your truth comes in waves. Never make decisions in the heat of emotion — neither the highs nor the lows. Wait for emotional clarity, which feels like a calm inner knowing after the wave passes. Sleep on big decisions. There is no truth in the now for you."
        Authority.SACRAL -> "Your body knows before your mind does. Listen for the Sacral response — that gut-level uh-huh (yes) or uh-uh (no). Ask yourself yes/no questions and feel the pull toward or away. Don't override your gut with logic — your Sacral is always right."
        Authority.SPLENIC -> "You have an instant, in-the-moment knowing. Your Spleen speaks once, softly, and in the present moment — it won't repeat itself. Trust that first instinctive hit about people, places, and decisions. It's about survival intelligence and intuitive timing."
        Authority.EGO_MANIFESTED -> "Listen to what you say spontaneously — your willpower speaks through your voice. When you hear yourself commit to something ('I will...'), trust it. Your Heart center knows what's worth investing your energy in. Don't make promises you don't feel pulled to keep."
        Authority.EGO_PROJECTED -> "Your willpower guides you, but through recognition rather than action. Notice what your heart consistently returns to. What are you willing to fight for? Your commitments reveal your truth. Let others recognize your value before investing your precious energy."
        Authority.SELF_PROJECTED -> "Your truth speaks through your voice when you're heard by the right people. Talk through your decisions with trusted friends — not for their advice, but to hear your own truth emerge as you speak. Your identity and direction become clear through dialogue."
        Authority.MENTAL -> "You have no inner authority — your clarity comes from your environment and the people around you. Talk through decisions with others, not for their opinion, but to hear yourself process aloud. Notice how different environments affect your clarity. You need time and space."
        Authority.LUNAR -> "The Moon is your clock. Wait 28.5 days — one full lunar cycle — before making major decisions. During this time, discuss with trusted friends and notice how your perspective shifts each day. You'll experience every possible way of seeing the decision. Clarity comes at the end of the cycle."
    }

    // ── Profile interpretations ──────────────────────────────────────────

    fun getProfileInterpretation(profile: String): String = when (profile) {
        "1/3" -> "The Investigator/Martyr. You need to deeply research before acting, then learn through trial and error. Your life is an experiment — embrace breakdowns as breakthroughs. You build unshakeable foundations through lived experience."
        "1/4" -> "The Investigator/Opportunist. You research deeply and share what you know through your network. Relationships are your vehicle — opportunities come through who you know. Security-minded with a gift for teaching."
        "2/4" -> "The Hermit/Opportunist. You have natural talents that others see before you do. You need alone time to develop your gifts, then share them through your network. Wait to be called out — your talent speaks for itself."
        "2/5" -> "The Hermit/Heretic. Naturally gifted but projected upon heavily by others. You need solitude to recharge, but people expect you to solve their problems. Learn to manage expectations and only engage when it's correct for you."
        "3/5" -> "The Martyr/Heretic. A natural experimenter who others project solutions onto. Your life is a series of trials that build practical wisdom. You're here to share what works and debunk what doesn't. Embrace your resilient, adaptive nature."
        "3/6" -> "The Martyr/Role Model. You experiment intensely in the first 30 years, then observe and process until ~50, then step into a role model phase. Your earned wisdom through lived experience makes you a trusted guide."
        "4/6" -> "The Opportunist/Role Model. Your network is everything, and you're moving toward becoming a trusted example. After a bumpy trial-and-error early life and a reflective middle phase, you become an authentic guide through your community."
        "4/1" -> "The Opportunist/Investigator. You share your knowledge through close relationships and need a solid foundation beneath every move. You influence through your network, backed by thorough research. Your foundation must be strong before you share."
        "5/1" -> "The Heretic/Investigator. People project savior qualities onto you — and you have the depth of research to deliver, sometimes. Manage expectations carefully. When you do show up, your preparation meets the moment powerfully."
        "5/2" -> "The Heretic/Hermit. Others see you as having answers, but you need solitude to access your natural gifts. You're projected upon heavily — learn to set boundaries. When called out at the right time, your natural talent meets the need perfectly."
        "6/2" -> "The Role Model/Hermit. Three life phases: experimental chaos (to ~30), withdrawal and observation (30-50), then emergence as an authentic guide. Your natural talents mature with time. You become a living example of wisdom gained through experience."
        "6/3" -> "The Role Model/Martyr. An intense life of experimentation across all three phases. You learn through doing, break things to understand them, and eventually become a wise guide who speaks from deep personal experience. Resilience is your superpower."
        else -> "Your profile combines two life themes that create a unique approach to growth and contribution. The first number is your conscious personality theme; the second is your unconscious design theme."
    }

    // ── Center interpretations (when defined vs. undefined) ──────────────

    data class CenterInterpretation(val defined: String, val undefined: String)

    fun getCenterInterpretation(center: HumanDesignConstants.Center): CenterInterpretation = when (center) {
        HumanDesignConstants.Center.HEAD -> CenterInterpretation(
            defined = "You have consistent access to inspiration and mental pressure. Ideas and questions flow to you reliably — your challenge is choosing which to pursue rather than drowning in mental activity.",
            undefined = "You're open to all kinds of inspiration and mental stimulation. You may feel pressure to answer questions that aren't yours to solve. Not every thought that enters your head is yours — let the ones that aren't pass through."
        )
        HumanDesignConstants.Center.AJNA -> CenterInterpretation(
            defined = "You have a fixed way of processing and conceptualizing information. Your mental framework is reliable and consistent — you think the same way regardless of who's around you.",
            undefined = "You can see things from multiple perspectives and process information in many ways. This is a gift, not a flaw. Don't try to be certain about everything — your open mind is your strength."
        )
        HumanDesignConstants.Center.THROAT -> CenterInterpretation(
            defined = "You have a consistent way of communicating and manifesting. Words and actions flow from you reliably. You're designed to speak and be heard — timing and invitation still matter, but your voice is dependable.",
            undefined = "You may struggle with knowing when to speak and when to stay silent. You can amplify others' communication gifts. Don't try to attract attention through talking — let recognition come naturally."
        )
        HumanDesignConstants.Center.G -> CenterInterpretation(
            defined = "You have a fixed sense of identity, direction, and love. You know who you are regardless of your environment. You're a reliable compass for yourself and can guide others toward their direction.",
            undefined = "Your identity and direction shift based on your environment. This isn't a crisis — it's designed flexibility. Go where you feel good and be with people who see you clearly. Your place will find you."
        )
        HumanDesignConstants.Center.HEART -> CenterInterpretation(
            defined = "You have consistent willpower and can make and keep promises. Your sense of self-worth is internally generated. You have natural access to courage and the drive to prove yourself through material achievement.",
            undefined = "You may struggle with self-worth and over-promising. Stop trying to prove yourself — you have nothing to prove. Don't make promises under pressure. Your value isn't measured by willpower or material success."
        )
        HumanDesignConstants.Center.SACRAL -> CenterInterpretation(
            defined = "You have a powerful, sustainable life force energy for work and creation. Your gut response (uh-huh/uh-uh) is your most reliable decision-making tool. You're designed for satisfying work that lights you up.",
            undefined = "You don't have consistent access to Sacral energy — you're not designed for 9-to-5 work. You amplify others' Sacral energy and may not know when enough is enough. Rest before you're exhausted."
        )
        HumanDesignConstants.Center.SPLEEN -> CenterInterpretation(
            defined = "You have consistent access to intuition, instinct, and immune health. You have a reliable inner alarm system for survival. Trust your spontaneous knowing — it speaks once, in the moment.",
            undefined = "You amplify fears and may hold onto things (people, jobs, habits) for a false sense of security. Your immune system needs extra care. Not every fear is yours — learn to distinguish amplified fears from real warnings."
        )
        HumanDesignConstants.Center.SOLAR_PLEXUS -> CenterInterpretation(
            defined = "You ride emotional waves that are natural and necessary. Your emotions aren't caused by others — they have their own chemistry. Never make decisions in the highs or lows. Wait for the calm between waves for clarity.",
            undefined = "You absorb and amplify others' emotions. You may avoid confrontation to keep the emotional peace. Not every emotion you feel is yours. Learn to tell the difference between your feelings and what you're picking up from others."
        )
        HumanDesignConstants.Center.ROOT -> CenterInterpretation(
            defined = "You have a consistent internal pressure to get things done and evolve. This drive is your fuel, not your boss — don't let it stress you. Channel adrenaline pressure into focused action on correct commitments.",
            undefined = "You amplify the pressure to rush and get things done. You may feel constant urgency that isn't yours. Stop hurrying — not everything is an emergency. You're designed to handle pressure in bursts, not constantly."
        )
    }
}
