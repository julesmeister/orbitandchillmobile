package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Pisces Placement Attributes
 * Compassionate, intuitive, dreamy identity
 */
object SunInPiscesAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> pisces1stHouse()
            2 -> pisces2ndHouse()
            3 -> pisces3rdHouse()
            4 -> pisces4thHouse()
            5 -> pisces5thHouse()
            6 -> pisces6thHouse()
            7 -> pisces7thHouse()
            8 -> pisces8thHouse()
            9 -> pisces9thHouse()
            10 -> pisces10thHouse()
            11 -> pisces11thHouse()
            12 -> pisces12thHouse()
            else -> null
        }
    }

    private fun pisces1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 1,

        strengths = listOf("Compassion", "Intuition", "Creativity", "Empathy", "Spiritual awareness"),
        challenges = listOf("Boundaries", "Escapism", "Victim mentality", "Over-sensitivity"),
        motivations = listOf("Spiritual connection", "Helping others", "Creative expression", "Transcendence"),
        talents = listOf("Artistic vision", "Healing presence", "Psychic ability", "Musical gifts"),
        coreTraits = listOf("Dreamy", "Compassionate", "Sensitive", "Artistic", "Mystical"),

        energyType = EnergyType.RECEPTIVE,
        expressionStyle = "Gentle, flowing, and compassionately visible to others",

        careerFields = listOf(
            "Arts", "Music", "Film", "Photography", "Healing professions",
            "Spirituality", "Non-profit work", "Psychology", "Ocean-related fields"
        ),
        businessIdeas = listOf(
            "Spiritual counseling practice",
            "Art therapy studio",
            "Music healing center",
            "Meditation retreat space",
            "Intuitive consulting",
            "Creative photography business",
            "Ocean conservation non-profit",
            "Dream interpretation service"
        ),
        workStyle = "Flowing, creative, needs inspiration and meaningful purpose",
        idealWorkEnvironment = "Peaceful, artistic, spiritually-aligned, with creative freedom",
        leadershipStyle = "Compassionate and inspiring, leads through empathy and vision",

        loveStyle = "Romantic, idealistic, seeks soulmate connection",
        romanticNeeds = listOf("Emotional depth", "Spiritual connection", "Romance", "Understanding"),
        idealPartnerTraits = listOf("Sensitive", "Spiritual", "Creative", "Compassionate", "Dreamy"),
        relationshipChallenges = listOf("Boundaries", "Idealization", "Martyrdom", "Escapism together"),
        dealbreakers = listOf("Cruelty", "Materialism", "Lack of empathy", "Emotional coldness"),

        moneyApproach = "Earns through creativity, healing, and spiritual work",
        incomeStreams = listOf(
            "Creative work", "Healing services", "Spiritual guidance",
            "Artistic commissions", "Music income", "Intuitive readings"
        ),
        spendingTendencies = "Generous, may struggle with practical finances, spends on art and experiences",
        wealthBuildingTips = listOf(
            "Monetize creative gifts",
            "Set healthy financial boundaries",
            "Partner with practical person for finances",
            "Create passive income from art"
        ),

        learningStyle = "Intuitive, visual, learns through immersion and feeling",
        educationApproach = "Prefers arts, spirituality, psychology, and experiential learning",
        skillDevelopment = listOf("Artistic skills", "Healing modalities", "Spiritual practices", "Emotional intelligence"),
        mentalStrengths = listOf("Imagination", "Intuition", "Creative thinking", "Empathic understanding"),

        healthFocus = listOf("Feet", "Immune system", "Lymphatic system", "Emotional health"),
        wellnessActivities = listOf(
            "Swimming", "Yoga", "Meditation", "Dance",
            "Water therapy", "Energy healing", "Gentle movement"
        ),
        stressManagement = "Water activities, meditation, creative expression, and solitude",
        bodyAreas = listOf("Feet", "Toes", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Painting", "Music", "Photography", "Swimming",
            "Meditation", "Dream journaling", "Poetry", "Spiritual study"
        ),
        creativeOutlets = listOf("Visual art", "Music composition", "Poetry", "Dance", "Film"),
        leisureActivities = listOf("Beach walks", "Art galleries", "Concerts", "Spiritual retreats"),

        lifeThemes = listOf("Compassion", "Spirituality", "Creativity", "Transcendence"),
        soulPurpose = "To channel divine creativity and heal through compassion",
        karmaLessons = listOf("Boundaries", "Grounding", "Discernment", "Self-care"),
        spiritualGifts = listOf("Psychic sensitivity", "Healing presence", "Creative channeling"),

        homeStyle = "Dreamy, artistic, water features, peaceful sanctuary",
        familyRole = "The empathetic one, creative inspiration, spiritual guide",
        domesticNeeds = listOf("Peace", "Beauty", "Creative space", "Sanctuary feeling"),

        socialStyle = "Gentle, empathetic, absorbs others' energy",
        communicationStrengths = listOf("Empathy", "Artistic expression", "Intuitive understanding"),
        networkingApproach = "Through creative circles, spiritual communities, gentle connections",
        friendshipStyle = "Compassionate, loyal, needs fellow dreamers and artists"
    )

    private fun pisces2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 2,

        strengths = listOf("Generous values", "Intuitive about money", "Artistic earning potential", "Spiritual wealth"),
        challenges = listOf("Financial boundaries", "Money confusion", "Overspending on others", "Impractical finances"),
        motivations = listOf("Financial freedom to create", "Generosity", "Spiritual abundance"),
        talents = listOf("Intuitive investing", "Earning through art", "Manifesting abundance"),
        coreTraits = listOf("Generous", "Artistic values", "Spiritually wealthy", "Financially intuitive"),

        energyType = EnergyType.RECEPTIVE,
        expressionStyle = "Identity through compassionate values and creative resources",

        careerFields = listOf(
            "Creative arts sales", "Healing services", "Spiritual products",
            "Music industry", "Photography sales", "Art therapy", "Intuitive coaching"
        ),
        businessIdeas = listOf(
            "Spiritual product shop",
            "Art sales platform",
            "Healing services practice",
            "Music streaming income",
            "Intuitive financial coaching",
            "Creative workshops",
            "Metaphysical bookstore",
            "Sacred art gallery"
        ),
        workStyle = "Values-driven, needs meaningful income, creative earning",
        idealWorkEnvironment = "Values spiritual worth over material, creative freedom in earning",
        leadershipStyle = "Leads through generosity and spiritual values",

        loveStyle = "Values romance and generosity, may overgive financially",
        romanticNeeds = listOf("Shared values", "Financial generosity", "Spiritual partnership"),
        idealPartnerTraits = listOf("Generous", "Spiritual", "Artistic appreciation", "Kind"),
        relationshipChallenges = listOf("Money martyrdom", "Financial boundaries", "Overspending on love"),
        dealbreakers = listOf("Greed", "Materialism", "Stinginess", "Financial manipulation"),

        moneyApproach = "Intuitive but may struggle with practical finances, generous to fault",
        incomeStreams = listOf(
            "Creative sales", "Healing work", "Spiritual services",
            "Art commissions", "Donations", "Passive creative income"
        ),
        spendingTendencies = "Overly generous, spends on art and spirituality, poor boundaries",
        wealthBuildingTips = listOf(
            "Set financial boundaries",
            "Partner with practical advisor",
            "Create sustainable art income",
            "Trust intuition but verify numbers"
        ),

        learningStyle = "Learns about money through experience, intuitive financial sense",
        educationApproach = "Spiritual approach to abundance, creative wealth mindset",
        skillDevelopment = listOf("Financial intuition", "Generous giving", "Artistic sales", "Value alignment"),
        mentalStrengths = listOf("Intuitive value sense", "Abundance mindset", "Creative resourcefulness"),

        healthFocus = listOf("Throat", "Neck", "Thyroid", "Emotional eating"),
        wellnessActivities = listOf(
            "Gentle yoga", "Water therapy", "Singing", "Throat chakra work",
            "Intuitive eating", "Energy healing"
        ),
        stressManagement = "Spiritual practices, creative expression, water connection",
        bodyAreas = listOf("Throat", "Neck", "Jaw", "Thyroid"),

        hobbySuggestions = listOf(
            "Art collecting", "Spiritual shopping", "Music purchases",
            "Charity work", "Value exploration", "Abundance practices"
        ),
        creativeOutlets = listOf("Money art", "Value expression", "Generous creativity"),
        leisureActivities = listOf("Spiritual shopping", "Art galleries", "Charity events"),

        lifeThemes = listOf("Spiritual wealth", "Generous values", "Creative abundance", "Compassionate resources"),
        soulPurpose = "To embody spiritual abundance and share generously",
        karmaLessons = listOf("Financial boundaries", "Practical wealth management", "Self-worth"),
        spiritualGifts = listOf("Manifestation ability", "Generous spirit", "Intuitive value sense"),

        homeStyle = "Beautiful, artistic, may spend too much on decor",
        familyRole = "The generous provider, artistic inspiration, financial dreamer",
        domesticNeeds = listOf("Beauty", "Comfort", "Artistic environment", "Spiritual objects"),

        socialStyle = "Generous with friends, values spiritual connections",
        communicationStrengths = listOf("Value articulation", "Generous expression", "Artistic communication"),
        networkingApproach = "Through shared values, spiritual communities, artistic circles",
        friendshipStyle = "Generous friend, shares resources, values compassion"
    )

    private fun pisces3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 3,

        strengths = listOf("Poetic communication", "Empathic listening", "Creative writing", "Intuitive learning"),
        challenges = listOf("Vague speech", "Mental fog", "Boundary-less communication", "Escapist thinking"),
        motivations = listOf("Artistic expression", "Spiritual communication", "Empathic connection"),
        talents = listOf("Poetry", "Music", "Storytelling", "Intuitive understanding"),
        coreTraits = listOf("Poetic", "Empathic communicator", "Dreamy thinker", "Artistic learner"),

        energyType = EnergyType.RECEPTIVE,
        expressionStyle = "Identity through compassionate communication and dreamy ideas",

        careerFields = listOf(
            "Poetry", "Music journalism", "Creative writing", "Spiritual teaching",
            "Art education", "Counseling", "Empathic coaching", "Dream interpretation"
        ),
        businessIdeas = listOf(
            "Poetry publishing",
            "Music blog",
            "Creative writing courses",
            "Spiritual newsletter",
            "Art teaching",
            "Empathic communication coaching",
            "Dream journal app",
            "Intuitive messaging service"
        ),
        workStyle = "Creative communication, needs inspiration, empathic interaction",
        idealWorkEnvironment = "Artistic, spiritually open, creative freedom in expression",
        leadershipStyle = "Leads through inspiration and empathic communication",

        loveStyle = "Poetic romance, expresses love creatively",
        romanticNeeds = listOf("Deep conversations", "Poetic expression", "Spiritual talk"),
        idealPartnerTraits = listOf("Articulate", "Empathic", "Creative", "Spiritual"),
        relationshipChallenges = listOf("Vague communication", "Avoiding difficult talks", "Mental escapism"),
        dealbreakers = listOf("Harsh speech", "Insensitivity", "Lack of imagination", "Cruelty"),

        moneyApproach = "Earns through writing, music, teaching, spiritual communication",
        incomeStreams = listOf(
            "Writing income", "Music royalties", "Teaching fees",
            "Creative content", "Spiritual talks", "Podcasts"
        ),
        spendingTendencies = "Spends on books, music, courses, spiritual learning",
        wealthBuildingTips = listOf(
            "Monetize writing gifts",
            "Build creative content brand",
            "Teach spiritual communication",
            "Create artistic courses"
        ),

        learningStyle = "Intuitive, imaginative, learns through stories and immersion",
        educationApproach = "Creative learning, spiritual studies, arts education",
        skillDevelopment = listOf("Writing", "Music", "Empathic listening", "Spiritual communication"),
        mentalStrengths = listOf("Imagination", "Poetic thinking", "Empathic understanding"),

        healthFocus = listOf("Lungs", "Nervous system", "Hands", "Mental health"),
        wellnessActivities = listOf(
            "Breathwork", "Meditation", "Gentle movement", "Writing therapy",
            "Music therapy", "Art therapy"
        ),
        stressManagement = "Creative writing, music, meditation, spiritual study",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Poetry writing", "Music listening", "Creative journaling", "Spiritual reading",
            "Blogging", "Dream study", "Short trips to water", "Art classes"
        ),
        creativeOutlets = listOf("Poetry", "Music", "Creative writing", "Spiritual blogging"),
        leisureActivities = listOf("Reading", "Music", "Conversations", "Learning", "Local exploration"),

        lifeThemes = listOf("Poetic expression", "Empathic communication", "Creative thinking", "Spiritual learning"),
        soulPurpose = "To communicate compassionately and inspire through words",
        karmaLessons = listOf("Clear communication", "Mental focus", "Boundaries in speech"),
        spiritualGifts = listOf("Channeled writing", "Empathic listening", "Poetic vision"),

        homeStyle = "Books, music, creative spaces, peaceful communication areas",
        familyRole = "The poetic one, empathic listener, creative teacher",
        domesticNeeds = listOf("Writing space", "Music room", "Quiet areas", "Inspiration"),

        socialStyle = "Empathic, poetic, gentle in conversations",
        communicationStrengths = listOf("Empathy", "Poetry", "Storytelling", "Intuitive understanding"),
        networkingApproach = "Through creative circles, spiritual groups, gentle connections",
        friendshipStyle = "Empathic friend, creative conversations, spiritual discussions"
    )

    private fun pisces4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 4,

        strengths = listOf("Compassionate home", "Spiritual roots", "Artistic sanctuary", "Emotional depth"),
        challenges = listOf("Boundary-less family", "Escapist at home", "Victim family patterns", "Emotional overwhelm"),
        motivations = listOf("Peaceful home", "Family healing", "Spiritual foundation"),
        talents = listOf("Home healing", "Creating sanctuary", "Family compassion"),
        coreTraits = listOf("Spiritually rooted", "Compassionate at core", "Artistic home", "Emotionally deep"),

        energyType = EnergyType.RECEPTIVE,
        expressionStyle = "Identity through compassionate home and spiritual roots",

        careerFields = listOf(
            "Home-based healing", "Family therapy", "Interior design (spiritual)",
            "Real estate (ocean)", "Ancestral healing", "Home art business"
        ),
        businessIdeas = listOf(
            "Home healing practice",
            "Spiritual family counseling",
            "Ocean property rentals",
            "Home art studio",
            "Ancestral healing service",
            "Family constellation work",
            "Home sanctuary design",
            "Ocean retreat center"
        ),
        workStyle = "May work from home sanctuary, needs peaceful base",
        idealWorkEnvironment = "Home office, spiritual atmosphere, ocean views",
        leadershipStyle = "Nurturing, compassionate, leads family through love",

        loveStyle = "Wants spiritual home with partner, family-oriented",
        romanticNeeds = listOf("Peaceful home", "Emotional depth", "Family compassion"),
        idealPartnerTraits = listOf("Family-oriented", "Spiritual", "Compassionate", "Peaceful"),
        relationshipChallenges = listOf("Boundary-less home", "Family martyrdom", "Emotional overwhelm"),
        dealbreakers = listOf("Harsh home", "Family cruelty", "Chaos", "Emotional coldness"),

        moneyApproach = "Invests in home sanctuary, ocean property, spiritual foundation",
        incomeStreams = listOf(
            "Home business", "Family healing", "Property rentals (ocean)",
            "Home art sales", "Ancestral work", "Home sanctuary services"
        ),
        spendingTendencies = "Spends on home beauty, spiritual objects, family needs",
        wealthBuildingTips = listOf(
            "Ocean property investment",
            "Home healing business",
            "Spiritual sanctuary rentals",
            "Family healing practice"
        ),

        learningStyle = "Learns from family, emotional patterns, spiritual roots",
        educationApproach = "Family systems, emotional healing, ancestral study",
        skillDevelopment = listOf("Emotional healing", "Home sanctuary creation", "Family compassion"),
        mentalStrengths = listOf("Emotional intelligence", "Family wisdom", "Spiritual intuition"),

        healthFocus = listOf("Stomach", "Chest", "Emotional health", "Digestive sensitivity"),
        wellnessActivities = listOf(
            "Home yoga", "Meditation at home", "Ocean time", "Family healing",
            "Emotional release", "Water therapy"
        ),
        stressManagement = "Home retreat, ocean visits, family time, spiritual practice",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Home decoration", "Family genealogy", "Ocean visits", "Home art",
            "Spiritual family work", "Ancestral healing", "Home gardening (water)"
        ),
        creativeOutlets = listOf("Home art", "Family storytelling", "Ancestral creativity"),
        leisureActivities = listOf("Home relaxation", "Family gatherings", "Ocean retreats"),

        lifeThemes = listOf("Spiritual home", "Family compassion", "Emotional sanctuary", "Ancestral healing"),
        soulPurpose = "To create spiritual sanctuary and heal family patterns",
        karmaLessons = listOf("Boundaries at home", "Emotional grounding", "Family discernment"),
        spiritualGifts = listOf("Home healing", "Ancestral connection", "Emotional wisdom"),

        homeStyle = "Dreamy, artistic, water features, spiritual sanctuary",
        familyRole = "The healer, compassionate one, spiritual guide, emotional support",
        domesticNeeds = listOf("Peace", "Beauty", "Spiritual space", "Ocean access"),

        socialStyle = "Private about home, selective with family matters",
        communicationStrengths = listOf("Emotional depth", "Family compassion", "Spiritual home talk"),
        networkingApproach = "Through family, spiritual communities, home circles",
        friendshipStyle = "Friends become family, home hospitality, compassionate support"
    )

    private fun pisces5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 5,

        strengths = listOf("Artistic creativity", "Romantic idealism", "Playful compassion", "Spiritual joy"),
        challenges = listOf("Romantic martyrdom", "Creative escapism", "Boundary-less play", "Idealization"),
        motivations = listOf("Creative expression", "Romantic transcendence", "Artistic joy"),
        talents = listOf("Arts", "Music", "Dance", "Romantic poetry", "Creative healing"),
        coreTraits = listOf("Artistically gifted", "Romantically idealistic", "Playfully spiritual", "Creatively compassionate"),

        energyType = EnergyType.RECEPTIVE,
        expressionStyle = "Identity through artistic creativity and romantic idealism",

        careerFields = listOf(
            "Arts", "Music", "Film", "Dance", "Theater",
            "Children's healing", "Creative therapy", "Entertainment", "Romance writing"
        ),
        businessIdeas = listOf(
            "Art business",
            "Music production",
            "Film company",
            "Dance studio",
            "Children's art therapy",
            "Creative healing center",
            "Romance content creation",
            "Spiritual entertainment"
        ),
        workStyle = "Creative, inspired, needs artistic freedom and joy",
        idealWorkEnvironment = "Artistic, playful, spiritually creative, expressive freedom",
        leadershipStyle = "Inspires through art and compassionate creativity",

        loveStyle = "Romantic idealist, seeks soulmate, poetic love",
        romanticNeeds = listOf("Romance", "Spiritual connection", "Artistic sharing", "Idealistic love"),
        idealPartnerTraits = listOf("Romantic", "Artistic", "Spiritual", "Compassionate", "Dreamy"),
        relationshipChallenges = listOf("Idealization", "Romantic martyrdom", "Escapism together", "Boundary-less love"),
        dealbreakers = listOf("Unromantic", "Artistic insensitivity", "Materialism", "Cruelty"),

        moneyApproach = "Earns through arts, music, creative expression, romance content",
        incomeStreams = listOf(
            "Art sales", "Music income", "Performance fees", "Creative work",
            "Children's services", "Romance writing", "Entertainment"
        ),
        spendingTendencies = "Spends on art, romance, creative pursuits, dates, entertainment",
        wealthBuildingTips = listOf(
            "Monetize artistic gifts",
            "Build creative brand",
            "Sell spiritual art",
            "Create passive art income"
        ),

        learningStyle = "Creative, imaginative, learns through art and play",
        educationApproach = "Arts education, creative learning, spiritual joy",
        skillDevelopment = listOf("Artistic mastery", "Creative expression", "Romantic arts", "Playful healing"),
        mentalStrengths = listOf("Creative imagination", "Artistic vision", "Romantic ideation"),

        healthFocus = listOf("Heart", "Back", "Spine", "Creative energy", "Emotional health"),
        wellnessActivities = listOf(
            "Dance", "Yoga", "Swimming", "Creative movement",
            "Water dance", "Heart-opening practices", "Playful exercise"
        ),
        stressManagement = "Art, music, dance, romance, creative play, water activities",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Painting", "Music", "Dance", "Poetry", "Romance",
            "Creative hobbies", "Art classes", "Film", "Theater"
        ),
        creativeOutlets = listOf("Visual art", "Music", "Dance", "Poetry", "Film", "Romance writing"),
        leisureActivities = listOf("Artistic pursuits", "Romantic dates", "Creative play", "Entertainment"),

        lifeThemes = listOf("Artistic creativity", "Romantic idealism", "Playful spirituality", "Creative joy"),
        soulPurpose = "To create beauty and inspire through compassionate art",
        karmaLessons = listOf("Romantic boundaries", "Creative discipline", "Joyful realism"),
        spiritualGifts = listOf("Artistic channeling", "Romantic vision", "Creative healing"),

        homeStyle = "Artistic, romantic, creative spaces, playful beauty",
        familyRole = "The artist, romantic dreamer, creative inspiration, playful spirit",
        domesticNeeds = listOf("Art studio", "Music space", "Creative freedom", "Romantic environment"),

        socialStyle = "Artistic, romantic, playful, compassionate in fun",
        communicationStrengths = listOf("Artistic expression", "Romantic poetry", "Creative storytelling"),
        networkingApproach = "Through arts, creative circles, romantic events, spiritual play",
        friendshipStyle = "Artistic friendships, creative collaborations, playful compassion"
    )

    private fun pisces6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 6,

        strengths = listOf("Compassionate service", "Healing work", "Intuitive health", "Artistic routine"),
        challenges = listOf("Work martyrdom", "Health escapism", "Boundary-less service", "Victim at work"),
        motivations = listOf("Serving others", "Healing", "Spiritual work", "Health compassion"),
        talents = listOf("Healing touch", "Intuitive diagnosis", "Compassionate care", "Artistic service"),
        coreTraits = listOf("Service-oriented", "Healing presence", "Health-intuitive", "Compassionately dedicated"),

        energyType = EnergyType.RECEPTIVE,
        expressionStyle = "Identity through compassionate service and healing work",

        careerFields = listOf(
            "Healing professions", "Nursing", "Psychology", "Social work",
            "Veterinary care", "Art therapy", "Music therapy", "Holistic health"
        ),
        businessIdeas = listOf(
            "Healing practice",
            "Art therapy studio",
            "Holistic health center",
            "Spiritual wellness coaching",
            "Compassionate care service",
            "Intuitive health consulting",
            "Water therapy business",
            "Energy healing practice"
        ),
        workStyle = "Compassionate service, needs meaningful work, healing focus",
        idealWorkEnvironment = "Healing-focused, spiritually-aligned, compassionate, service-oriented",
        leadershipStyle = "Leads through compassion and healing example",

        loveStyle = "Serves partner compassionately, may over-sacrifice",
        romanticNeeds = listOf("Mutual service", "Health consciousness", "Spiritual wellness"),
        idealPartnerTraits = listOf("Compassionate", "Health-conscious", "Service-oriented", "Gentle"),
        relationshipChallenges = listOf("Work martyrdom", "Over-serving", "Boundary-less care"),
        dealbreakers = listOf("Selfishness", "Health neglect", "Cruelty to service workers"),

        moneyApproach = "Earns through healing, service, compassionate work",
        incomeStreams = listOf(
            "Healing services", "Therapy income", "Wellness coaching",
            "Art therapy", "Holistic health", "Care services"
        ),
        spendingTendencies = "Spends on health, wellness, spiritual practices, service tools",
        wealthBuildingTips = listOf(
            "Build healing practice",
            "Create wellness brand",
            "Offer spiritual health services",
            "Develop passive healing income"
        ),

        learningStyle = "Intuitive learning about health and service, experiential",
        educationApproach = "Healing arts, wellness training, spiritual health education",
        skillDevelopment = listOf("Healing modalities", "Compassionate care", "Health intuition", "Service excellence"),
        mentalStrengths = listOf("Intuitive diagnosis", "Empathic understanding", "Holistic thinking"),

        healthFocus = listOf("Digestive system", "Immune system", "Feet", "Psychosomatic illness", "Sensitivity"),
        wellnessActivities = listOf(
            "Gentle yoga", "Swimming", "Water therapy", "Energy healing",
            "Meditation", "Holistic practices", "Intuitive movement"
        ),
        stressManagement = "Healing practices, water therapy, spiritual wellness, gentle exercise",
        bodyAreas = listOf("Intestines", "Digestive system", "Feet", "Immune system"),

        hobbySuggestions = listOf(
            "Healing practices", "Wellness study", "Service volunteering",
            "Health arts", "Water activities", "Spiritual routines"
        ),
        creativeOutlets = listOf("Healing art", "Wellness content", "Service creativity"),
        leisureActivities = listOf("Wellness retreats", "Healing practices", "Gentle activities"),

        lifeThemes = listOf("Compassionate service", "Healing work", "Spiritual wellness", "Intuitive health"),
        soulPurpose = "To heal and serve with compassion and spiritual awareness",
        karmaLessons = listOf("Work boundaries", "Self-care", "Discernment in service", "Health discipline"),
        spiritualGifts = listOf("Healing presence", "Intuitive health sense", "Compassionate service"),

        homeStyle = "Healing space, wellness-focused, peaceful, service-oriented",
        familyRole = "The healer, compassionate server, health guide, gentle support",
        domesticNeeds = listOf("Wellness space", "Healing room", "Peace", "Health tools"),

        socialStyle = "Compassionate, service-oriented, healing presence",
        communicationStrengths = listOf("Empathic listening", "Healing words", "Gentle guidance"),
        networkingApproach = "Through healing circles, wellness communities, service groups",
        friendshipStyle = "Healing friendships, compassionate support, wellness connections"
    )

    private fun pisces7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 7,

        strengths = listOf("Compassionate partnership", "Spiritual union", "Romantic idealism", "Empathic relating"),
        challenges = listOf("Boundary-less relationships", "Martyrdom", "Idealizing partners", "Victim dynamics"),
        motivations = listOf("Soulmate connection", "Spiritual partnership", "Transcendent love"),
        talents = listOf("Empathic relating", "Romantic partnership", "Spiritual connection"),
        coreTraits = listOf("Idealistic partner", "Compassionate in relationships", "Spiritually connected", "Romantically devoted"),

        energyType = EnergyType.RECEPTIVE,
        expressionStyle = "Identity through compassionate partnerships and spiritual union",

        careerFields = listOf(
            "Relationship counseling", "Spiritual partnerships", "Collaborative arts",
            "Healing partnerships", "Mediation (spiritual)", "Wedding planning", "Romance coaching"
        ),
        businessIdeas = listOf(
            "Relationship healing practice",
            "Spiritual partnership coaching",
            "Soulmate consulting",
            "Collaborative art ventures",
            "Wedding spirituality services",
            "Couples healing retreats",
            "Partnership mediation",
            "Romance content creation"
        ),
        workStyle = "Works best with compassionate partners, spiritual collaboration",
        idealWorkEnvironment = "Partnership-based, spiritually-aligned, compassionate, collaborative",
        leadershipStyle = "Leads partnerships through compassion and spiritual vision",

        loveStyle = "Seeks soulmate, idealistic romance, spiritual union",
        romanticNeeds = listOf("Soulmate connection", "Spiritual depth", "Romance", "Compassion"),
        idealPartnerTraits = listOf("Spiritual", "Compassionate", "Romantic", "Artistic", "Empathic"),
        relationshipChallenges = listOf("Idealization", "Martyrdom", "Boundary-less love", "Victim patterns"),
        dealbreakers = listOf("Materialism", "Cruelty", "Lack of spirituality", "Emotional coldness"),

        moneyApproach = "Earns through partnerships, relationship work, collaborative ventures",
        incomeStreams = listOf(
            "Partnership income", "Relationship coaching", "Collaborative art",
            "Couples services", "Wedding work", "Partnership consulting"
        ),
        spendingTendencies = "Spends on partner, relationships, spiritual partnership work",
        wealthBuildingTips = listOf(
            "Build relationship practice",
            "Create partnership ventures",
            "Spiritual union services",
            "Collaborative art income"
        ),

        learningStyle = "Learns through relationships, spiritual partnership, empathic connection",
        educationApproach = "Relationship studies, spiritual partnership, collaborative learning",
        skillDevelopment = listOf("Empathic relating", "Partnership skills", "Spiritual connection", "Compassionate communication"),
        mentalStrengths = listOf("Relationship intuition", "Partnership vision", "Empathic understanding"),

        healthFocus = listOf("Kidneys", "Lower back", "Bladder", "Partnership stress", "Emotional health"),
        wellnessActivities = listOf(
            "Partner yoga", "Couples meditation", "Water activities together",
            "Healing partnerships", "Spiritual practices with partner"
        ),
        stressManagement = "Partner time, spiritual connection, compassionate relating, water therapy",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Partner meditation", "Couples art", "Spiritual partnership study",
            "Romantic activities", "Healing together", "Water activities"
        ),
        creativeOutlets = listOf("Partnership art", "Relationship poetry", "Collaborative creativity"),
        leisureActivities = listOf("Romantic dates", "Spiritual retreats together", "Partner activities"),

        lifeThemes = listOf("Spiritual partnership", "Compassionate relating", "Soulmate connection", "Idealistic love"),
        soulPurpose = "To embody spiritual union and compassionate partnership",
        karmaLessons = listOf("Relationship boundaries", "Realistic love", "Self in partnership", "Discernment"),
        spiritualGifts = listOf("Soulmate magnetism", "Partnership healing", "Empathic union"),

        homeStyle = "Shared sanctuary, romantic, spiritual partnership space",
        familyRole = "The romantic partner, spiritual connector, compassionate spouse",
        domesticNeeds = listOf("Partner space", "Spiritual environment", "Romantic sanctuary"),

        socialStyle = "Partnership-oriented, compassionate in relating, spiritual connections",
        communicationStrengths = listOf("Empathic relating", "Romantic expression", "Spiritual partnership talk"),
        networkingApproach = "Through partnerships, spiritual couples, collaborative circles",
        friendshipStyle = "Compassionate friendships, spiritual connections, partnership-based"
    )

    private fun pisces8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 8,

        strengths = listOf("Spiritual transformation", "Psychic depth", "Healing crisis", "Transcendent intimacy"),
        challenges = listOf("Escapist transformation", "Victim in crisis", "Boundary-less intimacy", "Financial martyrdom"),
        motivations = listOf("Spiritual rebirth", "Psychic power", "Deep healing", "Transcendence"),
        talents = listOf("Psychic ability", "Crisis healing", "Spiritual transformation", "Deep empathy"),
        coreTraits = listOf("Spiritually transformative", "Psychically deep", "Healing presence", "Transcendent"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Identity through spiritual transformation and psychic depth",

        careerFields = listOf(
            "Psychology", "Spiritual healing", "Mediumship", "Hospice work",
            "Transformational therapy", "Psychic services", "Crisis counseling", "Death doula"
        ),
        businessIdeas = listOf(
            "Psychic practice",
            "Transformational healing",
            "Spiritual psychology",
            "Crisis coaching",
            "Mediumship services",
            "Past life regression",
            "Death transition support",
            "Spiritual finance coaching"
        ),
        workStyle = "Deep, transformative, spiritual crisis work, psychic focus",
        idealWorkEnvironment = "Spiritually transformative, deep healing, psychic-friendly, crisis-oriented",
        leadershipStyle = "Leads through spiritual transformation and psychic wisdom",

        loveStyle = "Deep spiritual intimacy, transcendent sexuality, soul merging",
        romanticNeeds = listOf("Spiritual depth", "Psychic connection", "Transformative love", "Soul intimacy"),
        idealPartnerTraits = listOf("Spiritually deep", "Psychically aware", "Transformative", "Compassionate"),
        relationshipChallenges = listOf("Boundary-less intimacy", "Martyrdom", "Escapist sexuality", "Financial fusion"),
        dealbreakers = listOf("Superficiality", "Spiritual coldness", "Psychic insensitivity", "Materialism"),

        moneyApproach = "Spiritual approach to shared resources, intuitive investing, may inherit",
        incomeStreams = listOf(
            "Psychic income", "Healing services", "Transformational work",
            "Spiritual finance", "Inheritance", "Crisis consulting"
        ),
        spendingTendencies = "Spends on spiritual transformation, healing, psychic development",
        wealthBuildingTips = listOf(
            "Build psychic practice",
            "Spiritual finance consulting",
            "Transformational services",
            "Intuitive investing with guidance"
        ),

        learningStyle = "Psychic learning, spiritual transformation study, crisis wisdom",
        educationApproach = "Psychology, spiritual transformation, psychic development, death studies",
        skillDevelopment = listOf("Psychic abilities", "Crisis healing", "Spiritual transformation", "Deep empathy"),
        mentalStrengths = listOf("Psychic intuition", "Deep understanding", "Transformational vision"),

        healthFocus = listOf("Reproductive system", "Elimination", "Psychic health", "Transformational health"),
        wellnessActivities = listOf(
            "Water therapy", "Energy healing", "Psychic cleansing",
            "Transformational yoga", "Spiritual practices", "Deep meditation"
        ),
        stressManagement = "Psychic practices, water immersion, spiritual transformation, deep healing",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder"),

        hobbySuggestions = listOf(
            "Psychic development", "Transformational study", "Spiritual practice",
            "Death meditation", "Crisis volunteering", "Deep healing"
        ),
        creativeOutlets = listOf("Psychic art", "Transformational expression", "Spiritual creativity"),
        leisureActivities = listOf("Deep meditation", "Psychic exploration", "Transformational retreats"),

        lifeThemes = listOf("Spiritual transformation", "Psychic depth", "Crisis healing", "Transcendence"),
        soulPurpose = "To guide spiritual transformation and heal through psychic compassion",
        karmaLessons = listOf("Boundaries in depth", "Grounded transformation", "Discernment", "Self-preservation"),
        spiritualGifts = listOf("Psychic mastery", "Transformational healing", "Death wisdom"),

        homeStyle = "Spiritually transformative, psychic space, deep privacy, healing sanctuary",
        familyRole = "The psychic, transformer, crisis healer, spiritual guide",
        domesticNeeds = listOf("Privacy", "Spiritual space", "Psychic sanctuary", "Transformation room"),

        socialStyle = "Deep connections, psychic circles, transformational relationships",
        communicationStrengths = listOf("Psychic communication", "Deep empathy", "Transformational talk"),
        networkingApproach = "Through spiritual transformation, psychic circles, crisis support",
        friendshipStyle = "Deep soul bonds, psychic connections, transformational friendships"
    )

    private fun pisces9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 9,

        strengths = listOf("Spiritual philosophy", "Mystical beliefs", "Compassionate teaching", "Transcendent wisdom"),
        challenges = listOf("Vague beliefs", "Escapist philosophy", "Martyrdom beliefs", "Boundary-less teaching"),
        motivations = listOf("Spiritual truth", "Mystical adventure", "Compassionate teaching"),
        talents = listOf("Spiritual teaching", "Mystical wisdom", "Compassionate guidance", "Transcendent vision"),
        coreTraits = listOf("Spiritually philosophical", "Mystical believer", "Compassionate teacher", "Transcendent seeker"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity through spiritual philosophy and mystical wisdom",

        careerFields = listOf(
            "Spiritual teaching", "Mysticism", "Comparative religion", "Philosophical writing",
            "Spiritual travel", "Higher education (spirituality)", "Publishing (spiritual)", "Retreat leadership"
        ),
        businessIdeas = listOf(
            "Spiritual teaching platform",
            "Mystical courses",
            "Spiritual travel company",
            "Philosophy blog",
            "Retreat center",
            "Spiritual publishing",
            "Compassionate teaching",
            "Transcendent education"
        ),
        workStyle = "Spiritually expansive, teaching-oriented, mystical focus, compassionate",
        idealWorkEnvironment = "Spiritual freedom, teaching opportunities, mystical openness, expansive",
        leadershipStyle = "Teaches through compassion and spiritual wisdom",

        loveStyle = "Seeks spiritual partner, shared mystical beliefs important",
        romanticNeeds = listOf("Spiritual alignment", "Mystical exploration", "Growth together", "Compassion"),
        idealPartnerTraits = listOf("Spiritual", "Open-minded", "Mystical", "Compassionate", "Growth-oriented"),
        relationshipChallenges = listOf("Vague beliefs", "Escapist together", "Martyrdom philosophy"),
        dealbreakers = listOf("Materialism", "Spiritual closed-mindedness", "Cruelty", "No depth"),

        moneyApproach = "Earns through spiritual teaching, travel, publishing, mystical work",
        incomeStreams = listOf(
            "Teaching income", "Spiritual travel", "Publishing", "Retreats",
            "Courses", "Spiritual guidance", "Mystical consulting"
        ),
        spendingTendencies = "Spends on spiritual travel, education, books, retreats, expansion",
        wealthBuildingTips = listOf(
            "Build spiritual teaching business",
            "Create mystical courses",
            "Spiritual travel income",
            "Publish spiritual wisdom"
        ),

        learningStyle = "Spiritual, mystical, learns through experience and transcendence",
        educationApproach = "Higher spiritual education, mystical study, compassionate teaching",
        skillDevelopment = listOf("Spiritual teaching", "Mystical philosophy", "Compassionate guidance", "Transcendent thinking"),
        mentalStrengths = listOf("Spiritual vision", "Mystical understanding", "Compassionate wisdom"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Travel health", "Spiritual health"),
        wellnessActivities = listOf(
            "Yoga", "Spiritual walking", "Water sports", "Gentle hiking",
            "Meditation retreats", "Spiritual practices", "Expansive movement"
        ),
        stressManagement = "Spiritual travel, meditation, teaching, mystical exploration, water activities",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Spiritual travel", "Mystical study", "Philosophy reading", "Retreat attending",
            "Teaching spirituality", "Religious exploration", "Publishing spiritual content"
        ),
        creativeOutlets = listOf("Spiritual writing", "Mystical art", "Teaching content", "Philosophy blogs"),
        leisureActivities = listOf("Spiritual travel", "Meditation", "Teaching", "Mystical exploration"),

        lifeThemes = listOf("Spiritual philosophy", "Mystical wisdom", "Compassionate teaching", "Transcendent truth"),
        soulPurpose = "To teach spiritual wisdom and guide mystical expansion",
        karmaLessons = listOf("Grounded spirituality", "Clear beliefs", "Boundaries in teaching", "Practical wisdom"),
        spiritualGifts = listOf("Mystical vision", "Spiritual teaching", "Compassionate guidance"),

        homeStyle = "Spiritual decor, mystical objects, books, travel souvenirs, expansive",
        familyRole = "The spiritual teacher, mystical guide, compassionate mentor, wisdom holder",
        domesticNeeds = listOf("Meditation space", "Library", "Spiritual environment", "Expansive feeling"),

        socialStyle = "Spiritual friendships, mystical circles, compassionate teaching presence",
        communicationStrengths = listOf("Spiritual teaching", "Mystical expression", "Compassionate guidance"),
        networkingApproach = "Through spiritual communities, mystical groups, teaching circles",
        friendshipStyle = "Spiritual friends, mystical connections, compassionate teaching relationships"
    )

    private fun pisces10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 10,

        strengths = listOf("Compassionate leadership", "Artistic career", "Spiritual reputation", "Healing profession"),
        challenges = listOf("Vague career", "Public martyrdom", "Boundary-less profession", "Victim reputation"),
        motivations = listOf("Spiritual success", "Artistic recognition", "Compassionate impact"),
        talents = listOf("Artistic career", "Healing leadership", "Spiritual profession", "Compassionate public work"),
        coreTraits = listOf("Spiritually ambitious", "Artistically professional", "Compassionate leader", "Healing reputation"),

        energyType = EnergyType.RECEPTIVE,
        expressionStyle = "Identity through compassionate career and spiritual reputation",

        careerFields = listOf(
            "Arts", "Music", "Film", "Healing professions", "Spirituality",
            "Non-profit leadership", "Psychology", "Ocean careers", "Charity work"
        ),
        businessIdeas = listOf(
            "Spiritual business",
            "Art company",
            "Healing practice",
            "Music production",
            "Film company",
            "Non-profit leadership",
            "Compassionate consulting",
            "Ocean conservation"
        ),
        workStyle = "Compassionate career path, artistic profession, spiritual leadership",
        idealWorkEnvironment = "Spiritually-aligned, artistic, compassionate mission, healing-focused",
        leadershipStyle = "Leads through compassion and spiritual vision, inspires artistically",

        loveStyle = "Career may be artistic or healing, seeks partner who respects spiritual work",
        romanticNeeds = listOf("Support for spiritual career", "Artistic appreciation", "Compassion"),
        idealPartnerTraits = listOf("Supportive of career", "Spiritual", "Artistic appreciation", "Compassionate"),
        relationshipChallenges = listOf("Work martyrdom", "Public vs private", "Career boundaries"),
        dealbreakers = listOf("Career sabotage", "Spiritual insensitivity", "Materialism over mission"),

        moneyApproach = "Earns through spiritual work, arts, healing, compassionate leadership",
        incomeStreams = listOf(
            "Artistic income", "Healing services", "Spiritual work",
            "Non-profit salary", "Music/film", "Compassionate consulting"
        ),
        spendingTendencies = "Spends on career image (spiritual/artistic), professional development, charity",
        wealthBuildingTips = listOf(
            "Build spiritual brand",
            "Artistic career income",
            "Healing practice growth",
            "Compassionate leadership consulting"
        ),

        learningStyle = "Spiritual career education, artistic profession learning, healing studies",
        educationApproach = "Arts education, healing professions, spiritual leadership, psychology",
        skillDevelopment = listOf("Artistic mastery", "Healing skills", "Spiritual leadership", "Compassionate management"),
        mentalStrengths = listOf("Spiritual vision", "Artistic strategy", "Compassionate leadership"),

        healthFocus = listOf("Knees", "Bones", "Skin", "Career stress", "Spiritual health"),
        wellnessActivities = listOf(
            "Gentle yoga", "Swimming", "Water therapy", "Meditation",
            "Artistic movement", "Spiritual practices", "Healing therapies"
        ),
        stressManagement = "Spiritual practices, artistic expression, water activities, compassionate self-care",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Teeth"),

        hobbySuggestions = listOf(
            "Professional art", "Spiritual practice", "Ocean activities",
            "Healing hobbies", "Music", "Career networking (spiritual)"
        ),
        creativeOutlets = listOf("Professional art", "Music career", "Film work", "Spiritual content"),
        leisureActivities = listOf("Art events", "Spiritual networking", "Ocean retreats", "Industry compassion work"),

        lifeThemes = listOf("Spiritual career", "Artistic profession", "Compassionate leadership", "Healing reputation"),
        soulPurpose = "To lead with compassion and build spiritual/artistic career legacy",
        karmaLessons = listOf("Career boundaries", "Professional grounding", "Realistic ambition", "Self-care in success"),
        spiritualGifts = listOf("Spiritual authority", "Artistic career vision", "Compassionate leadership"),

        homeStyle = "Status through spiritual/artistic home, ocean views, professional sanctuary",
        familyRole = "The spiritual provider, artistic role model, compassionate leader",
        domesticNeeds = listOf("Home office (spiritual)", "Art space", "Professional sanctuary", "Ocean access"),

        socialStyle = "Professional spiritual networking, artistic circles, compassionate leadership",
        communicationStrengths = listOf("Spiritual authority", "Artistic professionalism", "Compassionate leadership"),
        networkingApproach = "Through spiritual communities, artistic circles, healing professions",
        friendshipStyle = "Professional spiritual relationships, artistic connections, compassionate colleagues"
    )

    private fun pisces11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 11,

        strengths = listOf("Compassionate community", "Spiritual friendships", "Artistic networks", "Universal goals"),
        challenges = listOf("Boundary-less friendships", "Group martyrdom", "Vague goals", "Escapist community"),
        motivations = listOf("Universal compassion", "Spiritual community", "Artistic collective", "Transcendent goals"),
        talents = listOf("Compassionate networking", "Spiritual community building", "Artistic collaboration"),
        coreTraits = listOf("Universally compassionate", "Spiritually social", "Artistically networked", "Transcendent goals"),

        energyType = EnergyType.RECEPTIVE,
        expressionStyle = "Identity through compassionate community and spiritual friendships",

        careerFields = listOf(
            "Non-profit work", "Spiritual community", "Artistic collectives", "Social work",
            "Universal causes", "Healing communities", "Ocean conservation", "Compassionate technology"
        ),
        businessIdeas = listOf(
            "Spiritual community platform",
            "Artistic collective",
            "Non-profit social venture",
            "Healing community",
            "Universal compassion app",
            "Ocean conservation group",
            "Spiritual networking",
            "Compassionate innovation"
        ),
        workStyle = "Community-focused, spiritual networking, compassionate collaboration, artistic groups",
        idealWorkEnvironment = "Spiritual community, artistic collective, compassionate mission, universal goals",
        leadershipStyle = "Leads through compassion and spiritual community vision",

        loveStyle = "Friends first, spiritual community important, universal love approach",
        romanticNeeds = listOf("Spiritual friendship", "Community acceptance", "Compassionate connection"),
        idealPartnerTraits = listOf("Spiritual", "Community-oriented", "Compassionate", "Artistic", "Universal values"),
        relationshipChallenges = listOf("Boundary-less friendships", "Group over couple", "Martyrdom in community"),
        dealbreakers = listOf("Social cruelty", "Community insensitivity", "Materialism", "Spiritual closed-mindedness"),

        moneyApproach = "Earns through spiritual community, artistic networks, compassionate ventures",
        incomeStreams = listOf(
            "Community income", "Spiritual networks", "Artistic collectives",
            "Non-profit work", "Universal causes", "Compassionate innovation"
        ),
        spendingTendencies = "Spends on friends, spiritual community, universal causes, artistic groups",
        wealthBuildingTips = listOf(
            "Build spiritual network business",
            "Artistic collective income",
            "Non-profit leadership",
            "Compassionate innovation ventures"
        ),

        learningStyle = "Community learning, spiritual groups, artistic collaboration, universal study",
        educationApproach = "Spiritual community education, artistic collectives, compassionate causes",
        skillDevelopment = listOf("Community building", "Spiritual networking", "Artistic collaboration", "Universal compassion"),
        mentalStrengths = listOf("Universal vision", "Spiritual community sense", "Compassionate innovation"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Community stress", "Spiritual health"),
        wellnessActivities = listOf(
            "Group yoga", "Community swimming", "Spiritual circles", "Artistic movement",
            "Water-based group activities", "Healing communities", "Universal wellness"
        ),
        stressManagement = "Community time, spiritual friends, artistic groups, water activities, universal meditation",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "Community art", "Spiritual groups", "Ocean cleanups", "Universal causes",
            "Artistic collectives", "Friend gatherings", "Compassionate volunteering"
        ),
        creativeOutlets = listOf("Community art", "Spiritual group projects", "Artistic collaboration", "Universal creativity"),
        leisureActivities = listOf("Friend time", "Spiritual circles", "Community events", "Artistic gatherings"),

        lifeThemes = listOf("Universal compassion", "Spiritual community", "Artistic networks", "Transcendent goals"),
        soulPurpose = "To build compassionate community and inspire universal spiritual connection",
        karmaLessons = listOf("Friendship boundaries", "Grounded community", "Realistic goals", "Discernment in groups"),
        spiritualGifts = listOf("Universal love", "Spiritual community building", "Compassionate networking"),

        homeStyle = "Community space, spiritual gatherings, artistic friends, universal decor",
        familyRole = "The community connector, spiritual friend bringer, universal compassion holder",
        domesticNeeds = listOf("Gathering space", "Spiritual circle room", "Artistic collaboration area"),

        socialStyle = "Universally compassionate, spiritual community leader, artistic networker",
        communicationStrengths = listOf("Compassionate community talk", "Spiritual group expression", "Universal vision"),
        networkingApproach = "Through spiritual communities, artistic collectives, compassionate causes",
        friendshipStyle = "Compassionate friend circles, spiritual connections, universal love, artistic collaborations"
    )

    private fun pisces12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Pisces",
        houseNumber = 12,

        strengths = listOf("Spiritual mastery", "Psychic gifts", "Compassionate solitude", "Transcendent awareness"),
        challenges = listOf("Escapism", "Victim consciousness", "Boundary dissolution", "Self-undoing"),
        motivations = listOf("Spiritual enlightenment", "Transcendence", "Universal compassion", "Divine connection"),
        talents = listOf("Psychic mastery", "Spiritual channeling", "Dream wisdom", "Universal healing"),
        coreTraits = listOf("Spiritually transcendent", "Psychically gifted", "Universally compassionate", "Mystically aware"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through spiritual transcendence and psychic mastery",

        careerFields = listOf(
            "Spirituality", "Psychic work", "Meditation teaching", "Hospital/prison work",
            "Behind-scenes arts", "Spiritual retreat", "Dream work", "Universal healing"
        ),
        businessIdeas = listOf(
            "Spiritual retreat center",
            "Psychic practice",
            "Meditation teaching",
            "Dream coaching",
            "Universal healing",
            "Behind-scenes art",
            "Spiritual channeling",
            "Transcendent therapy"
        ),
        workStyle = "Behind-scenes spiritual work, psychic focus, solitude-based, transcendent service",
        idealWorkEnvironment = "Private, spiritual, meditative, retreat-like, universal compassion focus",
        leadershipStyle = "Spiritual guide from behind, psychic wisdom, universal compassion",

        loveStyle = "Spiritual soulmate seeking, universal love, transcendent connection needed",
        romanticNeeds = listOf("Spiritual depth", "Psychic bond", "Universal understanding", "Solitude respect"),
        idealPartnerTraits = listOf("Spiritually evolved", "Psychically aware", "Compassionate", "Transcendent"),
        relationshipChallenges = listOf("Escapism together", "Boundary dissolution", "Martyrdom", "Victim patterns"),
        dealbreakers = listOf("Materialism", "Spiritual closed-mindedness", "Psychic insensitivity", "Cruelty"),

        moneyApproach = "Earns through spiritual work, psychic services, behind-scenes arts, universal healing",
        incomeStreams = listOf(
            "Spiritual work", "Psychic income", "Meditation teaching",
            "Behind-scenes arts", "Dream work", "Universal healing", "Retreat services"
        ),
        spendingTendencies = "Spends on spiritual growth, retreats, psychic development, universal causes",
        wealthBuildingTips = listOf(
            "Build spiritual practice",
            "Psychic services income",
            "Retreat center business",
            "Behind-scenes art income"
        ),

        learningStyle = "Intuitive, spiritual, learns through dreams and meditation, universal wisdom",
        educationApproach = "Spiritual mastery, psychic development, meditation, transcendent study",
        skillDevelopment = listOf("Psychic mastery", "Spiritual channeling", "Dream work", "Universal healing"),
        mentalStrengths = listOf("Psychic intuition", "Spiritual wisdom", "Universal understanding", "Transcendent vision"),

        healthFocus = listOf("Feet", "Immune system", "Psychic health", "Spiritual wellness", "Hidden illness"),
        wellnessActivities = listOf(
            "Meditation", "Yoga", "Swimming", "Spiritual practices",
            "Dream work", "Energy healing", "Water therapy", "Solitude healing"
        ),
        stressManagement = "Deep meditation, spiritual retreat, water immersion, dream work, universal compassion practice",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Meditation", "Dream journaling", "Spiritual study", "Psychic development",
            "Water activities", "Solitude practices", "Universal compassion meditation"
        ),
        creativeOutlets = listOf("Spiritual art", "Psychic expression", "Dream creativity", "Universal healing art"),
        leisureActivities = listOf("Spiritual retreats", "Meditation", "Solitude", "Water immersion", "Dream exploration"),

        lifeThemes = listOf("Spiritual transcendence", "Psychic mastery", "Universal compassion", "Divine connection"),
        soulPurpose = "To master spiritual transcendence and channel universal divine compassion",
        karmaLessons = listOf("Grounding spirituality", "Healthy boundaries", "Avoiding escapism", "Self-care"),
        spiritualGifts = listOf("Psychic mastery", "Spiritual channeling", "Universal healing", "Divine connection"),

        homeStyle = "Sacred sanctuary, meditation space, water features, spiritual retreat, universal energy",
        familyRole = "The spiritual mystic, psychic guide, universal healer, transcendent presence",
        domesticNeeds = listOf("Privacy", "Meditation room", "Spiritual sanctuary", "Water access", "Solitude space"),

        socialStyle = "Private, few deep spiritual connections, universal compassion, psychic circles",
        communicationStrengths = listOf("Psychic communication", "Spiritual channeling", "Universal compassion", "Divine wisdom"),
        networkingApproach = "Through spiritual communities, psychic circles, retreat centers, universal healing networks",
        friendshipStyle = "Few deep spiritual soulmates, psychic connections, universal love bonds, transcendent friendships"
    )
}
