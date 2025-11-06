package com.julesmeister.orbitandchill.service.matrix

/**
 * Love Formula (Position M) - What makes relationships work for you
 * Your secret ingredients for successful love
 */
object LoveFormulaInterpretations {

    fun getInterpretation(arcana: Int): String {
        return when (arcana) {
            1 -> """You need a partner who can keep up with you—confident, independent, with their own ambitions. Clingy kills your vibe.

ACTION STEPS: Don't chase; be the prize. Lead in the relationship but choose someone who challenges you back. Plan dates that involve competition or achievement (rock climbing, business events, competitive sports). Never lose yourself in the relationship—keep your goals front and center.

RED FLAGS: Neediness, lack of ambition, someone who wants to be "saved," partners who dim your light.

WHERE TO MEET: Networking events, leadership conferences, gyms, entrepreneurial meetups, competitive sports leagues."""

            2 -> """You're drawn to EMOTIONAL DEPTH and nurturing energy. Surface-level dating exhausts you—you need someone who can truly SEE you.

ACTION STEPS: Open up early (test their emotional capacity). Create safe spaces for vulnerability. Ask deep questions on dates ("What made you who you are?"). Don't hide your feelings to seem "chill"—your depth is your superpower.

RED FLAGS: Emotional unavailability, people who mock feelings, partners who can't have serious conversations, dismissive of your empathy.

WHERE TO MEET: Therapy/healing workshops, book clubs, volunteer work, spiritual gatherings, intimate friend circles."""

            3 -> """You need FUN, laughter, and someone who appreciates your creativity. Boring relationships? Hard pass. Keep it light and interesting.

ACTION STEPS: Choose playful dates (karaoke, art classes, comedy shows, game nights). Keep texting fun and flirty. Never stop "dating" even in long-term relationships. Share creative projects together. Make them laugh—your humor is your love language.

RED FLAGS: Takes life too seriously, no sense of humor, judgmental of your expression, kills your spontaneity, boring in bed.

WHERE TO MEET: Creative workshops, comedy shows, social events, art galleries, music festivals, improv classes."""

            4 -> """STABILITY and loyalty are non-negotiables. You're drawn to reliable, grounded people building something real. Flaky? Next.

ACTION STEPS: Take it slow—let trust build naturally. Look for consistency in actions, not just words. Value acts of service (cooking, helping with tasks). Build routines together. Plan long-term (talk about future early). Avoid rushing into chaos.

RED FLAGS: Inconsistency, flakiness, impulsive decisions without planning, multiple exes with drama, no long-term goals.

WHERE TO MEET: Professional settings, mutual friends, religious/community groups, hobby clubs, through work, family introductions."""

            5 -> """You need FREEDOM and adventure in love. Possessive partners kill your spark. Independence within togetherness is your formula.

ACTION STEPS: Be upfront about needing space—don't apologize for it. Plan adventure dates (travel, trying new things, spontaneous trips). Maintain separate hobbies and friend groups. Avoid routine—keep things unpredictable. Choose partners secure enough to let you fly.

RED FLAGS: Jealousy, controlling behavior, needs constant attention, guilt-trips about alone time, no passport (lol but seriously).

WHERE TO MEET: Travel groups, adventure sports, language exchanges, festivals, backpacker hostels, expat communities."""

            6 -> """ROMANCE, beauty, and harmony are essential. You're drawn to aesthetically conscious people who value love as you do.

ACTION STEPS: Never stop dating them—effort matters. Create beautiful experiences (nice restaurants, art dates, picnics). Communicate needs gently (harsh fighting repels you). Value aesthetics in partner and environment. Give thoughtful gifts. Keep romance alive with gestures.

RED FLAGS: No effort in appearance/dates, harsh communication, constant conflict, doesn't value romance, practical to a fault.

WHERE TO MEET: Art galleries, wine tastings, upscale venues, aesthetic cafes, cultural events, fashion shows, design conferences."""

            7 -> """You need DEPTH and intellectual connection. Small talk in relationships? Torture. You crave mystery and mental stimulation.

ACTION STEPS: Skip small talk—go deep fast (philosophy, psychology, meaning of life). Share books, documentaries, ideas. Create alone-together time (reading side by side, quiet coffee shops). Value their need for solitude too. Don't over-explain yourself.

RED FLAGS: Superficiality, can't go deep, talks only about surface stuff, needs constant stimulation, lacks introspection.

WHERE TO MEET: Bookstores, lectures, meditation retreats, museums, academic settings, quiet cafes, philosophy groups."""

            8 -> """You're drawn to POWERFUL, ambitious people who respect your strength. You need a power couple dynamic—mutual respect and shared goals.

ACTION STEPS: Don't downplay your success to make them comfortable. Choose someone who celebrates your wins. Build empire together—share business ideas. Respect their ambition. Balance power with vulnerability (your shadow: control issues).

RED FLAGS: Intimidated by your success, lacks ambition, passive-aggressive, needs to feel superior, competes instead of collaborates.

WHERE TO MEET: Executive networking, high-end events, business conferences, leadership programs, ambitious friend circles."""

            9 -> """You need someone who shares your VALUES and vision for making the world better. You're attracted to wise, compassionate, purposeful people.

ACTION STEPS: Lead with your values—filter early. Volunteer together. Discuss big ideas (purpose, meaning, service). Support their spiritual/personal growth. Choose generosity over selfishness always. Grow together in wisdom.

RED FLAGS: Selfish, materialistic without purpose, no values, doesn't care about making impact, closed-minded, superficial.

WHERE TO MEET: Volunteer work, spiritual communities, educational programs, humanitarian events, purposeful conferences, ashrams."""

            10 -> """You're attracted to people who roll with CHANGE—rigid personalities bore you. Relationships evolve, and that's beautiful for you.

ACTION STEPS: Embrace the ups and downs—don't panic when things shift. Stay adaptable. Avoid rigid routines. Talk about how you both change over time. Take risks together. Trust timing (sometimes things get worse before better).

RED FLAGS: Needs everything planned, can't handle change, resists growth, wants everything to stay same, controlling timeline.

WHERE TO MEET: Transitional spaces (travel, new cities, startup scenes), spontaneous events, transformational workshops."""

            11 -> """HONESTY and fairness are requirements. You're drawn to people with integrity. Equal partnership, clear communication, mutual respect—non-negotiable.

ACTION STEPS: Communicate clearly and directly. Call out unfairness immediately. Keep relationship balanced (50/50 effort). Be honest even when hard. Choose partners who keep their word. Value justice in all interactions.

RED FLAGS: Lies (even small), broken promises, imbalanced effort, plays mind games, unfair demands, gaslighting.

WHERE TO MEET: Professional settings, through mutual respect contexts, mediation/law events, ethical business circles."""

            12 -> """You're attracted to people who aren't controlling and can go with the flow. Love means LETTING GO and trusting the process.

ACTION STEPS: Release control—let things unfold naturally. Don't force outcomes or timelines. Create space for trust. Avoid aggressive energy. Practice surrender (hardest lesson). Let them come to you sometimes. Meditate together.

RED FLAGS: Controlling, aggressive, pushy, can't let things be, needs constant action, impatient, forces decisions.

WHERE TO MEET: Spiritual retreats, yoga studios, flow-state activities (surfing, art), meditation groups, healing circles."""

            13 -> """You need INTENSITY and transformation. Casual dating isn't your thing—all in or all out. You're drawn to deep, passionate people unafraid of shadows.

ACTION STEPS: Go deep fast (you can handle it). Share your darkness—test if they can handle yours. Transform through challenges together. Do shadow work as couple. Choose intensity over comfort. Have the hard conversations.

RED FLAGS: Afraid of depth, runs from conflict, surface-level, can't handle your intensity, avoids transformation.

WHERE TO MEET: Transformational workshops, therapy/healing spaces, intense experiences, depth psychology groups, tantric communities."""

            14 -> """You're attracted to BALANCED people—no extremes. You need patience, moderation, steady pace. Drama? No thanks.

ACTION STEPS: Take it slow—don't rush or drag. Seek middle ground in conflicts. Value stability without boredom. Create healthy routines together. Communicate needs calmly. Avoid extremes in emotion or action.

RED FLAGS: Extreme mood swings, drama addiction, all-or-nothing thinking, impulsive, can't find middle ground.

WHERE TO MEET: Wellness events, yoga studios, moderate social circles, balanced lifestyle communities, holistic health spaces."""

            15 -> """PASSION and physical chemistry are non-negotiable. You're drawn to magnetic, sensual people. Keep the spark alive—boredom kills love for you.

ACTION STEPS: Prioritize physical connection. Keep dates exciting and sensual. Don't let routine kill passion. Explore desires openly. BUT (important): make sure there's depth beyond attraction—your shadow is mistaking lust for love.

RED FLAGS: No chemistry, boring in bed, doesn't prioritize intimacy, prudish, can't talk about desires, all substance no spark.

WHERE TO MEET: Social scenes, nightlife, dance classes, fitness classes, passionate hobby groups, sensual workshops."""

            16 -> """You're attracted to people who can handle your INTENSITY and change. You need growth through challenges—stagnant relationships die for you.

ACTION STEPS: Be honest about your need for transformation. Embrace challenges as growth. Don't run when things get hard—breakthrough comes after breakdown. Choose partners who evolve with you. Rebuild together after chaos.

RED FLAGS: Wants everything stable, can't handle intensity, runs from conflict, needs comfort over growth, rigid.

WHERE TO MEET: Transformation workshops, crisis situations (where people reveal true selves), intense experiences, revolutionary communities."""

            17 -> """You need HOPE and optimism in love. You're drawn to dreamers who inspire you. Believe in each other and support dreams.

ACTION STEPS: Share your dreams early—see if they support or crush them. Encourage their aspirations. Create vision boards together. Stay positive even in hard times. Avoid cynical energy. Inspire each other daily.

RED FLAGS: Cynical, crushes your dreams, doesn't believe in magic, negative outlook, mocks your optimism.

WHERE TO MEET: Creative communities, vision workshops, inspirational talks, spiritual gatherings, artistic circles."""

            18 -> """You're attracted to MYSTERIOUS, intuitive people who understand the unsaid. You need emotional/spiritual depth beyond words.

ACTION STEPS: Trust your intuition about them (you'll KNOW if it's right). Share dreams and symbolic meanings. Communicate non-verbally. Value emotional and psychic connection. Don't force logic—feel your way through.

RED FLAGS: Overly logical, can't read between lines, no intuition, dismisses your insights, no spiritual depth.

WHERE TO MEET: Spiritual circles, psychic fairs, mystical bookstores, dream workshops, intuitive healing spaces, tarot communities."""

            19 -> """You need POSITIVITY and celebration. You're drawn to confident, successful people who lift you up. Shine together—keep the vibe high.

ACTION STEPS: Celebrate each other's wins loudly. Choose high-vibe dates. Avoid negative people. Share success stories. Post about each other (if that's your thing). Keep relationship visible and joyful. Hype them up.

RED FLAGS: Negative energy, brings you down, jealous of your shine, competitive, dim your light, pessimistic.

WHERE TO MEET: Success-oriented events, celebrations, networking, high-vibe social scenes, achievement circles."""

            20 -> """You're attracted to people who've done their INNER WORK. Two whole people choosing each other—not two halves needing completion.

ACTION STEPS: Do your own inner work first. Don't date projects—choose emotionally mature people. Have self-aware conversations. Take responsibility for your patterns. Choose consciousness in conflict. Therapy is sexy to you.

RED FLAGS: Blames everyone else, no self-awareness, won't do inner work, plays victim, emotionally immature.

WHERE TO MEET: Therapy/personal development spaces, conscious communities, self-awareness workshops, mature social circles."""

            21 -> """You're drawn to SUCCESSFUL, fulfilled people living their dreams. You need a partner who has their life together and celebrates yours too.

ACTION STEPS: Don't settle for potential—choose actualized people. Support each other's goals without competing. Build amazing life together. Share wins. Collaborate, don't compete. Create abundance mindset as couple.

RED FLAGS: Jealous of your success, not living their purpose, brings chaos, no goals, needs you to complete them.

WHERE TO MEET: Success circles, professional networks, fulfilled communities, goal-oriented spaces, abundance-minded groups."""

            22 -> """You're attracted to FREE SPIRITS—spontaneous and adventurous. Planned relationships feel forced. Trust the journey; let love surprise you.

ACTION STEPS: Don't overthink—follow what feels right in moment. Take leaps of faith together. Avoid rigid relationship rules. Stay spontaneous. Meet people in unexpected ways. Say yes to random invitations.

RED FLAGS: Needs everything planned, can't be spontaneous, rigid expectations, overthinks everything, kills spontaneity.

WHERE TO MEET: Unexpected places (say yes to random invites), spontaneous events, travel adventures, serendipitous meetings."""

            else -> "Your love formula is unique to you. Trust what your heart says it needs—it knows best."
        }
    }

    fun getKeywords(arcana: Int): List<String> {
        return when (arcana) {
            1 -> listOf("Confident Partners", "Independent Love", "Mutual Ambition", "Respect Required")
            2 -> listOf("Emotional Depth", "Nurturing Love", "Being Seen", "Safe Space")
            3 -> listOf("Fun Required", "Playful Love", "Never Boring", "Creative Connection")
            4 -> listOf("Stability First", "Loyal Love", "Building Together", "Reliable Partners")
            5 -> listOf("Freedom in Love", "Adventurous Hearts", "Space Needed", "Growth Together")
            6 -> listOf("Romance Forever", "Beauty Matters", "Harmonious Love", "Effort Appreciated")
            7 -> listOf("Deep Connection", "Intellectual Love", "Mystery Attracts", "Emotional Intimacy")
            8 -> listOf("Power Couple", "Ambitious Love", "Mutual Respect", "Strong Together")
            9 -> listOf("Shared Values", "Purpose Partners", "Spiritual Growth", "Generous Hearts")
            10 -> listOf("Evolving Love", "Change Accepted", "Growth Mindset", "Flexible Hearts")
            11 -> listOf("Honest Love", "Fair Partnership", "Equal Energy", "Integrity Required")
            12 -> listOf("Trust Fall", "Letting Go", "Flow Love", "Gentle Connection")
            13 -> listOf("All or Nothing", "Intense Love", "Transform Together", "Deep Passion")
            14 -> listOf("Balanced Love", "No Drama", "Patient Hearts", "Middle Ground")
            15 -> listOf("Chemistry Required", "Passionate Love", "Keep Spark Alive", "Magnetic Attraction")
            16 -> listOf("Intensity Welcomed", "Growth Love", "Handle Change", "Break Rebuild")
            17 -> listOf("Hopeful Hearts", "Dream Together", "Inspiring Love", "Believe in Magic")
            18 -> listOf("Mystery Love", "Intuitive Connection", "Unspoken Understanding", "Soul Deep")
            19 -> listOf("Positive Vibes", "Shine Together", "Celebrate Love", "Success Partners")
            20 -> listOf("Whole People", "Self-Aware Love", "Mature Connection", "Conscious Partnership")
            21 -> listOf("Success Love", "Fulfilled Together", "Support Dreams", "Power Pair")
            22 -> listOf("Free Love", "Spontaneous Hearts", "Trust Journey", "Adventure Together")
            else -> listOf("Unique Love", "Your Formula", "Personal Needs", "Heart Knows")
        }
    }
}
