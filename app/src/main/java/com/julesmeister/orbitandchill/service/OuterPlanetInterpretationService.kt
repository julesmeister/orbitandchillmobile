package com.julesmeister.orbitandchill.service

/**
 * Outer Planet Interpretation Service
 *
 * Provides rich, beginner-friendly interpretations for outer planets (Uranus, Neptune, Pluto)
 * These planets are generational, moving slowly through signs and affecting entire generations
 *
 * CREATED: Oct 23, 2025 - Beginner-friendly structured interpretations for outer planets
 */

data class OuterPlanetInterpretation(
    val overview: String,
    val generationalTheme: String,
    val personalExpression: String,
    val gifts: List<String>,
    val challenges: List<String>,
    val howToWorkWithIt: String,
    val examples: List<String>
)

object OuterPlanetInterpretationService {

    /**
     * Get rich interpretation for an outer planet in a specific sign
     * @param planet Planet name (lowercase: uranus, neptune, pluto)
     * @param sign Sign name (lowercase: aries, taurus, etc.)
     * @return Rich interpretation with multiple sections, or null if not available
     */
    fun getInterpretation(planet: String, sign: String): OuterPlanetInterpretation? {
        val interpretations = when (planet.lowercase()) {
            "uranus" -> uranusInterpretations
            "neptune" -> neptuneInterpretations
            "pluto" -> plutoInterpretations
            else -> return null
        }

        return interpretations[sign.lowercase()]
    }

    // ===== URANUS INTERPRETATIONS (Revolution, Innovation, Freedom) =====
    // Uranus takes ~84 years to orbit, spending ~7 years per sign
    // Current position: Uranus in Taurus (2018-2026)

    private val uranusInterpretations = mapOf(
        "aries" to OuterPlanetInterpretation(
            overview = "Your WHOLE GENERATION is here to revolutionize IDENTITY and SELF. You're the pioneers. The trailblazers. The ones who say 'I'm doing it MY way' and actually mean it.",

            generationalTheme = "Born during a time when being DIFFERENT became cool. Your generation challenges conformity, celebrates individuality, and isn't afraid to stand out. You came here to redefine what it means to be YOU.",

            personalExpression = "For YOU personally? This shows up as sudden bursts of independence. You can't be boxed in. Traditional paths feel suffocating. You need FREEDOM to be yourself - no masks, no BS. You're drawn to innovation, rebellion, and doing things nobody's done before.",

            gifts = listOf(
                "Fearless authenticity - you're not afraid to be different",
                "Pioneer energy - you go first so others know it's possible",
                "Quick to act on inspiration - no overthinking",
                "Natural innovator - you see NEW ways to do everything"
            ),

            challenges = listOf(
                "Impatience - you want change NOW",
                "Rebellious for rebellion's sake - fighting even when it's not necessary",
                "Struggle with commitment - new always seems better",
                "Can be too abrupt or shocking in how you express yourself"
            ),

            howToWorkWithIt = "Channel that revolutionary energy into CREATING, not just destroying. Be the change instead of just complaining about the old. Use your courage to try things others are scared to. But remember - not every tradition needs burning down. Pick your battles.",

            examples = listOf(
                "Starting a business that completely disrupts an industry",
                "Being the first in your family to choose an unconventional path",
                "Inventing something or pioneering a new approach",
                "Leading social movements or being an activist for change"
            )
        ),

        "taurus" to OuterPlanetInterpretation(
            overview = "Your generation is here to revolutionize MONEY, VALUES, and SECURITY. What your parents thought was 'stable' might not work anymore. You're rebuilding the foundation.",

            generationalTheme = "Born when traditional financial systems started getting shaken up. Your generation questions: What IS valuable? Do we even need banks? What about crypto, sustainability, new economic models? You're redefining security itself.",

            personalExpression = "For you? Expect SUDDEN changes in your finances or values. What you thought you valued at 20 might completely shift by 30. You're attracted to innovative ways of making money. Traditional 9-5? Probably not your vibe. You want freedom AND security - the new kind.",

            gifts = listOf(
                "Innovative approach to money and resources",
                "Can see value in unconventional things",
                "Natural understanding of new economic systems (crypto, sharing economy)",
                "Ability to find security through CHANGE, not despite it"
            ),

            challenges = listOf(
                "Financial instability during transition periods",
                "Stubbornly holding onto OLD security while craving NEW freedom",
                "Sudden changes in income or possessions",
                "Struggle between wanting stability and needing revolution"
            ),

            howToWorkWithIt = "Embrace NEW forms of security. Maybe it's not a house and pension - maybe it's skills, connections, adaptability. Build wealth through innovation. Value experiences AND things. Create stability that's FLEXIBLE. Invest in the future, not just the past.",

            examples = listOf(
                "Making money through cryptocurrency or new tech",
                "Building wealth through unconventional means (influencer, creator economy)",
                "Investing in sustainable/revolutionary companies",
                "Sudden windfalls or losses that teach new relationship with money"
            )
        ),

        "gemini" to OuterPlanetInterpretation(
            overview = "Your generation revolutionizes COMMUNICATION and INFORMATION. The internet? Social media? That's your energy. You're changing how humans connect and share ideas.",

            generationalTheme = "Born during massive shifts in technology and communication. Your generation doesn't remember life without the internet. You're rewriting the rules of how we talk, learn, and think. Information wants to be FREE, and you're making it happen.",

            personalExpression = "Personally? Your MIND is electric. You think fast, connect ideas in weird ways, and probably have 47 browser tabs open. Traditional education bores you - you learn from YouTube, Reddit, weird rabbit holes. Communication is your revolution.",

            gifts = listOf(
                "Tech-savvy genius - you just GET new platforms",
                "Connect ideas nobody else would combine",
                "Learn fast from unconventional sources",
                "Can explain complex stuff simply"
            ),

            challenges = listOf(
                "Information overload - too many inputs",
                "Scattered focus - jumping between ideas",
                "Challenging authority through words, sometimes unnecessarily",
                "Nervous energy from constant mental stimulation"
            ),

            howToWorkWithIt = "Use that mental electricity for CREATION. Write. Teach. Innovate. Build apps. Start podcasts. Your brain is wired for the information age - lean into it. But also: take breaks. Unplug. Your nervous system needs rest from all that BUZZ.",

            examples = listOf(
                "Creating viral content or building a platform",
                "Innovating in education or communication tech",
                "Being an early adopter of new communication methods",
                "Connecting disparate communities through technology"
            )
        ),

        "cancer" to OuterPlanetInterpretation(
            overview = "Your generation is revolutionizing FAMILY, HOME, and EMOTIONS. What 'family' even MEANS is getting redefined. You're changing how we nurture.",

            generationalTheme = "Born when traditional family structures started shifting dramatically. Single parents, chosen family, non-traditional homes - your generation says family is who LOVES you, not who you're related to. Emotional authenticity over outdated norms.",

            personalExpression = "For you? Expect sudden changes in your home life or family dynamics. You can't do the 'nuclear family' thing just because that's what's expected. Your emotions are intense and come in waves. You nurture in unconventional ways.",

            gifts = listOf(
                "Create NEW definitions of family and home",
                "Emotionally authentic - no fake feelings",
                "Nurture through unconventional means",
                "Intuitive about what people ACTUALLY need (not what tradition says)"
            ),

            challenges = listOf(
                "Emotional instability or sudden mood shifts",
                "Disrupted home life or family drama",
                "Rebellion against nurturing or being nurtured",
                "Difficulty with traditional domestic roles"
            ),

            howToWorkWithIt = "Honor your need for emotional freedom. Your home doesn't have to look like your parents' home. Family can be chosen. Nurture yourself in ways that feel RIGHT, not 'normal.' Create a safe space that's uniquely YOURS. Revolutionary self-care.",

            examples = listOf(
                "Living in communal or unconventional housing",
                "Building chosen family instead of relying on bio family",
                "Healing family trauma through radical honesty",
                "Creating safe spaces for marginalized communities"
            )
        ),

        "leo" to OuterPlanetInterpretation(
            overview = "Your generation is revolutionizing CREATIVITY, SELF-EXPRESSION, and LEADERSHIP. Being authentic isn't just allowed - it's celebrated. You're changing what it means to SHINE.",

            generationalTheme = "Born when individual expression exploded. Your generation invented influencers, personal brands, 'be yourself' as a movement. You're redefining fame, creativity, and what makes someone special. Everyone gets to be a star.",

            personalExpression = "You? You're ELECTRIC when you create. Traditional art forms feel limiting. You express yourself in ways that shock, surprise, or inspire. Your leadership style is unconventional. You don't perform - you TRANSMIT who you are, raw and real.",

            gifts = listOf(
                "Authentic self-expression without apology",
                "Innovative approach to creativity and performance",
                "Natural ability to inspire others to be themselves",
                "Can make 'being different' look cool and accessible"
            ),

            challenges = listOf(
                "Attention-seeking in disruptive ways",
                "Rebellion against authority figures in creative spaces",
                "Sudden shifts in creative identity or style",
                "Drama as a way of expressing uniqueness"
            ),

            howToWorkWithIt = "Use your platform (however big or small) to inspire AUTHENTICITY. Create art that challenges norms. Lead by being unapologetically yourself. But remember - you don't have to perform your uniqueness 24/7. You're special even when you're resting.",

            examples = listOf(
                "Creating content that challenges traditional creative norms",
                "Leading movements through personal charisma and authenticity",
                "Inventing new art forms or performance styles",
                "Becoming known for being radically yourself"
            )
        ),

        "virgo" to OuterPlanetInterpretation(
            overview = "Your generation revolutionizes HEALTH, WORK, and DAILY SYSTEMS. The 9-5 grind? The healthcare system? You're here to rebuild it ALL.",

            generationalTheme = "Born during major shifts in work culture and health consciousness. Your generation questions: Why are we working ourselves to death? Can't we work smarter? What about holistic health, alternative medicine, work-life balance? You're redefining 'productive.'",

            personalExpression = "You approach health and work DIFFERENTLY. Traditional careers feel soul-crushing. You want work that MATTERS. Your health practices are probably unconventional - alternative medicine, biohacking, or just doing the opposite of what doctors say. You fix systems by breaking them first.",

            gifts = listOf(
                "See inefficiencies others miss",
                "Innovate work processes and health practices",
                "Natural biohacker or systems optimizer",
                "Can make wellness accessible and modern"
            ),

            challenges = listOf(
                "Health issues that traditional medicine can't solve",
                "Job instability or sudden career changes",
                "Perfectionism meets rebellion - impossible standards",
                "Nervous system issues from constant optimization"
            ),

            howToWorkWithIt = "Use your analytical mind to INNOVATE, not just criticize. Build better systems. Create healthier work environments. Share your wellness discoveries. But also: perfect is the enemy of revolutionary. Ship the imperfect thing. Fix it later.",

            examples = listOf(
                "Creating wellness startups or health tech",
                "Working remotely before it was cool",
                "Pioneering new productivity systems or work methods",
                "Advocating for healthcare or workplace revolution"
            )
        ),

        "libra" to OuterPlanetInterpretation(
            overview = "Your generation is revolutionizing RELATIONSHIPS, PARTNERSHIPS, and JUSTICE. What 'fair' means is changing. You're redefining how two become one (or don't).",

            generationalTheme = "Born when relationship norms exploded. Your generation questions: Do we even need marriage? What about polyamory, open relationships, or staying happily single? What IS fairness in 2025? You're rebuilding partnership from scratch.",

            personalExpression = "Your relationships are ANYTHING but traditional. You attract unusual partners or have sudden relationship changes. You might rebel against commitment or create totally new relationship structures. Fairness matters deeply, but YOUR definition is evolving.",

            gifts = listOf(
                "Open to new relationship models",
                "Champion for social justice and equality",
                "Can balance freedom WITH partnership",
                "See fairness from unconventional angles"
            ),

            challenges = listOf(
                "Sudden breakups or shocking relationship changes",
                "Difficulty committing vs. craving connection",
                "Rebelling against partnership when scared",
                "Fighting for justice in ways that create more division"
            ),

            howToWorkWithIt = "Build relationships that honor BOTH people's freedom. Fight for justice, but remember - revolution works better WITH allies. Create beauty that challenges norms. Be diplomatic, but stay authentic. You can be both peaceful AND disruptive.",

            examples = listOf(
                "Creating or living in non-traditional relationship structures",
                "Fighting for marriage equality or relationship rights",
                "Building partnerships based on freedom, not control",
                "Advocating for social justice through diplomatic revolution"
            )
        ),

        "scorpio" to OuterPlanetInterpretation(
            overview = "Your generation revolutionizes POWER, INTIMACY, and TRANSFORMATION. Secrets? Taboos? You're dragging everything into the LIGHT. Death, sex, money - nothing's off limits.",

            generationalTheme = "Born when society started confronting its SHADOW. Your generation talks about mental health, trauma, sexuality, death - stuff previous generations whispered about. You're making the taboo... normal. Revolution through radical honesty about the dark stuff.",

            personalExpression = "You're INTENSE. All or nothing. You transform suddenly - death and rebirth cycles come FAST. You're drawn to what others fear: psychology, occult, crisis work, deep intimacy. Control vs. chaos is your lifelong dance. You heal by going through hell, not around it.",

            gifts = listOf(
                "Transform trauma into power",
                "Fearless about taboo topics",
                "Natural psychologist or healer",
                "Can handle crisis and intensity"
            ),

            challenges = listOf(
                "Sudden crises or transformations",
                "Power struggles or control issues",
                "Extremes - no middle ground",
                "Destructive rebellion when threatened"
            ),

            howToWorkWithIt = "Use your intensity for HEALING, not destruction. Talk about the stuff nobody wants to admit. Transform yourself, then help others transform. But remember - not everything needs to be a crisis. Sometimes change can be gentle. Revolutionary honesty doesn't require burning everything down.",

            examples = listOf(
                "Becoming a therapist or crisis counselor",
                "Speaking publicly about taboo topics (abuse, addiction, death)",
                "Transforming personal trauma into activism",
                "Working in fields that confront death, sex, or power directly"
            )
        ),

        "sagittarius" to OuterPlanetInterpretation(
            overview = "Your generation revolutionizes BELIEFS, EDUCATION, and FREEDOM. Traditional religion? Old philosophies? You're creating NEW meaning for a NEW world.",

            generationalTheme = "Born when access to information EXPLODED. Your generation questions EVERYTHING - religion, culture, truth itself. You believe in freedom of thought, not blind faith. You're rewriting what it means to BELIEVE in something.",

            personalExpression = "You're a freedom FANATIC. Can't be caged by old beliefs or traditional education. You learn through experience, travel, and unconventional teachers. Your philosophy is constantly evolving. You might shock people with your beliefs - that's kind of the point.",

            gifts = listOf(
                "Open-minded philosopher",
                "Natural teacher of new ideas",
                "Fearless explorer of beliefs",
                "Can make freedom accessible to others"
            ),

            challenges = listOf(
                "Rebel against ALL beliefs, even helpful ones",
                "Restless - always seeking but never settling",
                "Preachy about your revolutionary ideas",
                "Chaos in name of freedom"
            ),

            howToWorkWithIt = "Use your open mind to BUILD new frameworks, not just tear down old ones. Teach what you've learned. Travel (physically or mentally). Share your philosophy, but stay humble - your truth might evolve tomorrow. Freedom includes letting others believe differently.",

            examples = listOf(
                "Creating alternative education platforms",
                "Building communities around new philosophies",
                "Traveling to challenge your own beliefs",
                "Teaching in ways that liberate rather than indoctrinate"
            )
        ),

        "capricorn" to OuterPlanetInterpretation(
            overview = "Your generation revolutionizes AUTHORITY, STRUCTURES, and SUCCESS. The corporate ladder? Government? Traditional power? You're BREAKING and REBUILDING all of it.",

            generationalTheme = "Born when old power structures started crumbling. Your generation questions: Do we even need hierarchies? What IS success in 2025? Who decides what's 'professional'? You're dismantling outdated systems and building new ones.",

            personalExpression = "You have a WEIRD relationship with authority. You either rebel against it completely or build your OWN empire with new rules. Traditional career paths feel dead. You want REAL impact, not just a title. Success means freedom, not climbing ladders.",

            gifts = listOf(
                "Build new systems that actually work",
                "Lead through authenticity, not authority",
                "See which traditions are dead weight",
                "Can make success look different (and better)"
            ),

            challenges = listOf(
                "Sudden career changes or authority clashes",
                "Ambition meets rebellion - conflicting drives",
                "Destroy old structures without building new ones",
                "Cynicism about ALL institutions"
            ),

            howToWorkWithIt = "Be the leader you wish existed. Build new structures, don't just complain about old ones. Use your ambition for revolution, not just personal gain. Create success on YOUR terms, then show others it's possible. Revolutionary responsibility.",

            examples = listOf(
                "Starting businesses that challenge corporate norms",
                "Leading organizations with new management styles",
                "Becoming an authority on dismantling old systems",
                "Achieving unconventional success that inspires others"
            )
        ),

        "aquarius" to OuterPlanetInterpretation(
            overview = "Your generation revolutionizes COMMUNITY, TECHNOLOGY, and THE FUTURE. You're the MOST Uranian placement - double revolution. You're here to change EVERYTHING about how humans connect.",

            generationalTheme = "Born when humanity's relationship with technology fundamentally shifted. Your generation IS the future - AI, space exploration, global connection, radical equality. You don't just imagine better - you BUILD it. Revolutionary innovation is your birthright.",

            personalExpression = "You're the ULTIMATE rebel-visionary. You don't fit in anywhere, and you've stopped trying. Your friend groups are weird, your ideas are ahead of their time, your life looks nothing like the template. You're building the future while everyone else argues about the past.",

            gifts = listOf(
                "Visionary thinking - you see what's NEXT",
                "Natural innovator in tech and social structures",
                "Build communities based on shared vision, not tradition",
                "Completely comfortable being 'different'"
            ),

            challenges = listOf(
                "SO ahead of your time people think you're crazy",
                "Detached from emotions in pursuit of logic",
                "Rebel against even good ideas just to prove independence",
                "Lonely genius syndrome"
            ),

            howToWorkWithIt = "You're here to BUILD THE FUTURE. Seriously. Your weird ideas? Pursue them. Your vision of how things could be better? Make it real. But stay connected to your HEART while changing the world with your MIND. Revolutionary compassion, not just cold innovation.",

            examples = listOf(
                "Inventing tech that changes how humans connect",
                "Building utopian communities or social experiments",
                "Pioneering movements for radical equality",
                "Being the person everyone calls 'ahead of their time'"
            )
        ),

        "pisces" to OuterPlanetInterpretation(
            overview = "Your generation revolutionizes SPIRITUALITY, COMPASSION, and CONSCIOUSNESS. Boundaries dissolve. Oneness becomes REAL, not just a concept. You're changing how humans FEEL and connect to something bigger.",

            generationalTheme = "Born when spiritual seeking went mainstream. Your generation questions materialism, embraces mysticism, and seeks connection to something beyond the physical. You're dissolving old religious structures and finding God (or whatever) in new ways.",

            personalExpression = "You experience reality DIFFERENTLY. Intuitive downloads, psychic moments, spiritual awakenings - for you, that's just Tuesday. You can't separate spiritual from practical. Your compassion is revolutionary. Your imagination is boundless. You're here to remind everyone we're all connected.",

            gifts = listOf(
                "Natural mystic or spiritual teacher",
                "Boundless compassion for all beings",
                "Can channel creativity from 'somewhere else'",
                "See connections and unity others miss"
            ),

            challenges = listOf(
                "Escapism through spirituality, substances, or fantasy",
                "No boundaries - absorb everyone's energy",
                "Confused about what's real vs. imagined",
                "Sacrifice self in name of 'universal love'"
            ),

            howToWorkWithIt = "Use your spiritual gifts to SERVE, not escape. Your compassion can heal, but set boundaries. Your intuition is real - trust it. Channel your visions into art, music, healing. But stay grounded. Revolutionary spirituality requires being IN the world while accessing beyond it.",

            examples = listOf(
                "Creating new spiritual practices or communities",
                "Healing through unconventional mystical methods",
                "Making art that channels collective consciousness",
                "Building movements based on radical compassion and unity"
            )
        )
    )

    // ===== NEPTUNE INTERPRETATIONS (Dreams, Spirituality, Illusion) =====
    // Neptune takes ~165 years to orbit, spending ~14 years per sign
    // Current position: Neptune in Pisces (2011-2026)

    private val neptuneInterpretations = mapOf<String, OuterPlanetInterpretation>(
        // TODO: Add Neptune interpretations for all 12 signs
    )

    // ===== PLUTO INTERPRETATIONS (Power, Transformation, Death/Rebirth) =====
    // Pluto takes ~248 years to orbit, spending 12-32 years per sign (elliptical orbit)
    // Current position: Pluto in Aquarius (2023-2044)

    private val plutoInterpretations = mapOf<String, OuterPlanetInterpretation>(
        // TODO: Add Pluto interpretations for all 12 signs
    )
}