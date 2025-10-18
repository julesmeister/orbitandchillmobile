package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Cancer Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Cancer: Cardinal Water - Nurturing, protective, emotional, intuitive, home-loving
 *
 * Moon in Cancer = DIGNIFIED placement (Moon rules Cancer)
 * The Moon is most comfortable and powerful here - deeply emotional, nurturing, intuitive
 */
object MoonInCancerAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> cancer1stHouse()
            2 -> cancer2ndHouse()
            3 -> cancer3rdHouse()
            4 -> cancer4thHouse()
            5 -> cancer5thHouse()
            6 -> cancer6thHouse()
            7 -> cancer7thHouse()
            8 -> cancer8thHouse()
            9 -> cancer9thHouse()
            10 -> cancer10thHouse()
            11 -> cancer11thHouse()
            12 -> cancer12thHouse()
            else -> null
        }
    }

    private fun cancer1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 1,

        strengths = listOf("Deep emotional intuition", "Natural nurturing presence", "Strong protective instincts", "Psychic sensitivity", "Caring personality"),
        challenges = listOf("Overly sensitive", "Mood swings visible", "Defensive shell", "Taking things personally", "Emotional overwhelm"),
        motivations = listOf("Emotional security", "Nurturing others", "Creating safe spaces", "Family connection", "Intuitive living"),
        talents = listOf("Reading emotions", "Caring for others", "Creating comfort", "Intuitive knowing", "Emotional depth"),
        coreTraits = listOf("Deeply sensitive", "Naturally nurturing", "Emotionally intuitive", "Protective", "Home-loving identity"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity rooted in emotions and nurturing, wears heart on sleeve, deeply intuitive presence",

        // CAREER & BUSINESS
        careerFields = listOf(
            "Emotional counseling", "Childcare/early education", "Nursing/caregiving",
            "Family therapy", "Nutrition/cooking professionally", "Home design",
            "Intuitive healing", "Psychology", "Social work", "Hospice care"
        ),
        businessIdeas = listOf(
            "Home-based nurturing business",
            "Emotional wellness coaching",
            "Meal prep/comfort food service",
            "Childcare/daycare center",
            "Family counseling practice",
            "Intuitive reading services",
            "Home staging/comfort design",
            "Memory preservation services"
        ),
        workStyle = "Emotionally invested in work, needs to care for others, intuitive approach, sensitive to environment",
        idealWorkEnvironment = "Safe, comfortable, family-like, emotionally supportive, allows nurturing expression",
        leadershipStyle = "Leads with empathy and emotional intelligence, creates safe team culture, nurturing boss",

        // LOVE & RELATIONSHIPS
        loveStyle = "Deeply caring, protective of partner, emotionally devoted, needs emotional security",
        romanticNeeds = listOf("Emotional safety", "Deep nurturing bond", "Family potential", "Intuitive connection", "Home life together", "Loyalty"),
        idealPartnerTraits = listOf("Emotionally safe", "Family-oriented", "Loyal", "Protective", "Understanding", "Nurturing"),
        relationshipChallenges = listOf("Moodiness", "Over-sensitivity", "Clinginess", "Emotional walls when hurt", "Taking things too personally"),
        dealbreakers = listOf("Emotional cruelty", "Disloyalty", "No family values", "Coldness", "Abandonment", "Mocking sensitivity"),

        // MONEY & FINANCES
        moneyApproach = "Emotionally driven spending, focuses on security and comfort, saves for family and home",
        incomeStreams = listOf(
            "Caregiving income", "Counseling fees", "Cooking/food business",
            "Home-based services", "Nurturing professions", "Intuitive services"
        ),
        spendingTendencies = "Emotional purchases, comfort spending, invests in home and family, mood-based shopping",
        wealthBuildingTips = listOf(
            "Create emotional security fund first",
            "Invest in real estate/home",
            "Monetize nurturing gifts",
            "Build family-legacy wealth",
            "Avoid emotional revenge spending"
        ),

        // LEARNING & GROWTH
        learningStyle = "Learns through emotional connection, needs to care about subject, intuitive absorption, memory-based",
        educationApproach = "Emotionally invested in studies, learns best in safe environment, strong memory for feelings",
        skillDevelopment = listOf("Emotional intelligence mastery", "Intuitive development", "Nurturing skills", "Empathy deepening", "Memory strengthening"),
        mentalStrengths = listOf("Emotional memory", "Intuitive knowing", "Empathetic understanding", "Pattern recognition through feeling"),

        // HEALTH & WELLNESS
        healthFocus = listOf("Stomach/digestive sensitivity", "Emotional eating", "Breast health", "Water retention", "Mood-body connection"),
        wellnessActivities = listOf(
            "Swimming/water activities", "Gentle yoga", "Emotional release work",
            "Cooking healing foods", "Moon ritual baths", "Walking in nature", "Comfort movement"
        ),
        stressManagement = "Home time, water therapy, cooking, nurturing self/others, crying, journaling, family connection",
        bodyAreas = listOf("Stomach", "Breasts", "Chest", "Digestive system", "Uterus"),

        // HOBBIES & INTERESTS
        hobbySuggestions = listOf(
            "Cooking/baking", "Gardening", "Memory keeping/scrapbooking",
            "Genealogy research", "Interior decorating", "Collecting sentimental items",
            "Moon watching", "Intuitive arts", "Family history preservation"
        ),
        creativeOutlets = listOf("Emotional writing", "Memory art", "Comfort crafts", "Intuitive painting", "Family storytelling"),
        leisureActivities = listOf("Home time", "Family gatherings", "Water activities", "Cooking", "Nest building", "Sentimental projects"),

        // LIFE PATH & PURPOSE
        lifeThemes = listOf("Emotional authenticity", "Nurturing others", "Creating safety", "Intuitive living", "Family bonds"),
        soulPurpose = "To nurture the world with emotional wisdom and create safe spaces for authentic feeling",
        karmaLessons = listOf("Healthy emotional boundaries", "Not taking everything personally", "Releasing past hurts", "Independence within connection"),
        spiritualGifts = listOf("Deep empathy", "Psychic intuition", "Healing presence", "Emotional wisdom", "Unconditional nurturing"),

        // HOME & FAMILY
        homeStyle = "Cozy, comfortable, sentimental items everywhere, kitchen as heart, safe sanctuary, memory-filled",
        familyRole = "The nurturer, emotional heart of family, memory keeper, protective caregiver, intuitive connector",
        domesticNeeds = listOf("Comfortable spaces", "Emotional safety", "Family connection", "Private retreat areas", "Kitchen access"),

        // SOCIAL & COMMUNICATION
        socialStyle = "Warm but selective, deeply loyal to inner circle, emotionally intuitive with people",
        communicationStrengths = listOf("Empathetic listening", "Emotional articulation", "Nurturing words", "Intuitive understanding", "Memory for details"),
        networkingApproach = "Builds family-like connections, emotionally authentic networking, loyal professional relationships",
        friendshipStyle = "Deeply loyal, nurturing friends, emotionally invested, protective, remembers everything about loved ones"
    )

    private fun cancer2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 2,

        strengths = listOf("Emotional connection to money", "Nurturing approach to resources", "Saves for security", "Intuitive about value", "Family-focused finances"),
        challenges = listOf("Emotional spending", "Hoarding possessions", "Money moodiness", "Financial insecurity fears", "Too attached to things"),
        motivations = listOf("Financial security for family", "Comfortable resources", "Building nest egg", "Nurturing through money"),
        talents = listOf("Intuitive investing", "Comfort-creating with money", "Saving instincts", "Emotional value assessment"),
        coreTraits = listOf("Emotionally tied to money", "Security-focused earner", "Nostalgic about possessions", "Nurturing with resources"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions deeply connected to financial security, earns to nurture and create comfort, values sentimental worth",

        careerFields = listOf(
            "Financial planning (family-focused)", "Real estate", "Food industry income",
            "Home-based income", "Antiques/nostalgia sales", "Comfort products", "Family business",
            "Emotional value assessment", "Catering/personal chef"
        ),
        businessIdeas = listOf(
            "Family-focused financial planning",
            "Comfort food business",
            "Home goods/nostalgia shop",
            "Meal prep service",
            "Family heirloom services",
            "Emotional wellness products",
            "Real estate staging",
            "Memory preservation business"
        ),
        workStyle = "Earns to create security, emotionally invested in financial work, intuitive about value",
        idealWorkEnvironment = "Financially stable, family-supportive benefits, allows work-life balance for home",
        leadershipStyle = "Manages resources with care and emotional intelligence, protective of team finances",

        loveStyle = "Shows love through providing comfort and security, shares resources deeply with loved ones",
        romanticNeeds = listOf("Financial security together", "Shared values about home/family", "Comfort in relationship", "Emotional money alignment"),
        idealPartnerTraits = listOf("Financially responsible", "Values home", "Generous", "Security-minded", "Family-oriented with money"),
        relationshipChallenges = listOf("Money mood swings", "Over-attachment to joint resources", "Financial fears affecting relationship"),
        dealbreakers = listOf("Financial irresponsibility", "Not valuing security", "Wasting money", "No shared financial goals"),

        moneyApproach = "Emotionally driven earning/spending, saves for emotional security, invests in home and comfort",
        incomeStreams = listOf(
            "Home-based income", "Food/cooking income", "Caregiving pay",
            "Real estate", "Family business", "Nostalgia products", "Comfort services"
        ),
        spendingTendencies = "Comfort purchases, emotional shopping, home investments, food spending, sentimental items, security-focused",
        wealthBuildingTips = listOf(
            "Build strong emergency fund (critical for emotional security)",
            "Invest in real estate",
            "Create home-based income",
            "Save for family legacy",
            "Avoid emotional spending when moody"
        ),

        learningStyle = "Learns about money through emotional connection, needs to feel safe with finances, memory-based learning",
        educationApproach = "Values education that increases earning/security, emotionally invested in financial learning",
        skillDevelopment = listOf("Emotional financial intelligence", "Intuitive investing", "Value assessment", "Security building"),
        mentalStrengths = listOf("Intuitive sense of value", "Emotional money memory", "Security planning instincts"),

        healthFocus = listOf("Emotional eating", "Throat/neck tension from money stress", "Comfort food issues", "Digestive sensitivity to finances"),
        wellnessActivities = listOf(
            "Cooking healthy comfort foods", "Walking after meals", "Water therapy",
            "Mindful eating", "Financial stress yoga", "Throat chakra work"
        ),
        stressManagement = "Comfort food (healthy versions), ensuring savings are secure, home time, nurturing self, cooking",
        bodyAreas = listOf("Throat", "Neck", "Thyroid", "Jaw", "Stomach connection"),

        hobbySuggestions = listOf(
            "Cooking/food hobbies", "Collecting valuable sentimentals", "Gardening for food",
            "Financial planning hobby", "Antique shopping", "Family heirloom care", "Comfort crafts for sale"
        ),
        creativeOutlets = listOf("Cooking as art", "Comfort crafts", "Nostalgia-based creation", "Value-adding projects"),
        leisureActivities = listOf("Shopping for home", "Cooking", "Building security", "Family financial planning", "Comfort seeking"),

        lifeThemes = listOf("Emotional security through money", "Nurturing with resources", "Building comfort", "Family financial legacy"),
        soulPurpose = "To create emotional and financial security for self and loved ones",
        karmaLessons = listOf("Detachment from possessions", "Healthy emotional spending", "Trusting abundance", "Sharing resources"),
        spiritualGifts = listOf("Intuitive value sensing", "Security creation", "Nurturing abundance", "Emotional wealth wisdom"),

        homeStyle = "Filled with valuable sentimentals, comfortable investments, well-stocked kitchen and pantry, cozy expensive items",
        familyRole = "Financial nurturer, saves for family, provides comfort, protective of resources, generous with loved ones",
        domesticNeeds = listOf("Financial security at home", "Comfortable possessions", "Well-stocked supplies", "Valuable sentimentals"),

        socialStyle = "Generous with close circle, shares resources emotionally, values friends who appreciate sentimentality",
        communicationStrengths = listOf("Talking about values", "Emotional financial discussions", "Nurturing money conversations"),
        networkingApproach = "Builds financially supportive connections, values-based networking, family business orientation",
        friendshipStyle = "Generous with trusted friends, shares resources emotionally, remembers what people value"
    )

    private fun cancer3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 3,

        strengths = listOf("Emotionally intuitive communication", "Nurturing speaker", "Empathetic listener", "Sensitive to words", "Caring with siblings"),
        challenges = listOf("Overly emotional communication", "Taking words personally", "Moody speech", "Defensive in conversation"),
        motivations = listOf("Emotional connection through words", "Nurturing communication", "Creating safe conversations", "Family storytelling"),
        talents = listOf("Emotional articulation", "Intuitive listening", "Comforting words", "Memory for conversations", "Empathetic teaching"),
        coreTraits = listOf("Emotionally expressive communicator", "Sensitive listener", "Nurturing speaker", "Intuitive with words"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Communicates with emotional depth and nurturing tone, listens with empathy, sensitive to how words feel",

        careerFields = listOf(
            "Emotional writing/blogging", "Counseling communication", "Teaching with care",
            "Family therapy", "Emotional journalism", "Memory writing", "Caring customer service",
            "Sibling mediation", "Intuitive coaching communication", "Nurturing public speaking"
        ),
        businessIdeas = listOf(
            "Emotional communication coaching",
            "Family storytelling services",
            "Nurturing content creation",
            "Empathy training workshops",
            "Memory preservation writing",
            "Caring customer service consulting",
            "Emotional intelligence courses",
            "Sibling relationship counseling"
        ),
        workStyle = "Communicates with emotional authenticity, needs caring work environment, intuitive in messaging",
        idealWorkEnvironment = "Emotionally safe communication culture, supportive team, family-like colleagues",
        leadershipStyle = "Communicates with empathy and care, creates psychologically safe team conversations",

        loveStyle = "Needs deep emotional communication, shares feelings easily, nurturing words, sensitive to partner's tone",
        romanticNeeds = listOf("Emotional conversations", "Caring communication", "Listening with empathy", "Sharing feelings daily", "Gentle words"),
        idealPartnerTraits = listOf("Emotionally articulate", "Good listener", "Caring communicator", "Sensitive to tone", "Family-minded talker"),
        relationshipChallenges = listOf("Hurt by insensitive words", "Moody communication", "Over-analyzing conversations", "Needing constant reassurance"),
        dealbreakers = listOf("Harsh communication", "Dismissive of feelings", "Poor listening", "Cruel words", "Emotional invalidation"),

        moneyApproach = "Earns through emotional communication work, spends on learning and sibling connections",
        incomeStreams = listOf(
            "Writing income", "Teaching/coaching fees", "Counseling communication",
            "Content creation", "Emotional workshops", "Customer service pay"
        ),
        spendingTendencies = "Emotional book/course purchases, communication tools, visits with siblings/family, comfort learning",
        wealthBuildingTips = listOf(
            "Monetize emotional communication skills",
            "Create content about feelings/family",
            "Build coaching based on empathy",
            "Teach emotional intelligence"
        ),

        learningStyle = "Learns through emotional connection to material, needs caring teachers, sensitive student, memory-based",
        educationApproach = "Emotionally invested in learning, close bonds with teachers, nurturing study groups",
        skillDevelopment = listOf("Emotional communication mastery", "Empathetic listening", "Nurturing teaching", "Intuitive expression"),
        mentalStrengths = listOf("Emotional memory for words", "Intuitive understanding", "Empathetic thinking", "Caring articulation"),

        healthFocus = listOf("Shoulder/arm tension from emotional stress", "Breathing affected by feelings", "Nervous system sensitivity", "Hand tension"),
        wellnessActivities = listOf(
            "Journaling emotions", "Talking through feelings", "Gentle arm/shoulder stretches",
            "Breathing exercises", "Emotional writing", "Caring conversations"
        ),
        stressManagement = "Talking to safe people, emotional writing, sibling connection, crying, nurturing self-talk",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Emotional journaling", "Family storytelling", "Caring blogging",
            "Sibling bonding activities", "Memory writing", "Empathy practice",
            "Neighborhood community building", "Gentle learning pursuits"
        ),
        creativeOutlets = listOf("Emotional writing", "Memory stories", "Caring poetry", "Family history documentation"),
        leisureActivities = listOf("Reading emotional books", "Talking with siblings", "Journaling", "Learning about feelings", "Neighborhood walks"),

        lifeThemes = listOf("Emotional communication", "Nurturing with words", "Sibling care", "Creating safe conversations"),
        soulPurpose = "To communicate emotional truth with care and create safe spaces for authentic expression",
        karmaLessons = listOf("Not taking all words personally", "Emotional communication boundaries", "Detachment from others' words"),
        spiritualGifts = listOf("Empathetic communication", "Intuitive word choice", "Healing through speech", "Emotional articulation"),

        homeStyle = "Encourages emotional conversations, family talks prioritized, comfortable communication spaces, caring atmosphere",
        familyRole = "Emotional communicator, close with siblings, family storyteller, caring listener, memory keeper",
        domesticNeeds = listOf("Safe conversation spaces", "Family communication time", "Emotional expression freedom", "Caring atmosphere"),

        socialStyle = "Emotionally connected locally, caring neighbor, close with siblings, nurturing in community",
        communicationStrengths = listOf("Empathetic listening", "Emotional articulation", "Caring tone", "Intuitive understanding", "Nurturing words"),
        networkingApproach = "Builds emotionally authentic connections, caring professional communication, family-like networks",
        friendshipStyle = "Deep emotional conversations, caring listener friend, remembers what friends share, nurturing communication"
    )

    private fun cancer4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 4,

        strengths = listOf("STRONGEST placement for home/family", "Deep roots", "Ultimate nurturer", "Powerful family bonds", "Ancestral connection"),
        challenges = listOf("Too attached to past", "Difficulty leaving home", "Overly tied to family", "Emotionally dependent on roots", "Nostalgia trap"),
        motivations = listOf("Creating perfect home sanctuary", "Nurturing family deeply", "Honoring ancestry", "Emotional foundation building"),
        talents = listOf("Home creation mastery", "Family nurturing", "Emotional security building", "Ancestral wisdom channeling"),
        coreTraits = listOf("Home is EVERYTHING", "Ultimate family person", "Deeply rooted", "Emotionally secure through family", "Natural homemaker"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity rooted in home and family, emotions strongest in private, ultimate nesting energy, ancestral connection",

        careerFields = listOf(
            "Real estate (passionate)", "Interior design (comfort focus)", "Family counseling",
            "Home-based business (ideal)", "Genealogy", "Family history preservation",
            "Maternal health", "Childcare from home", "Property management", "Ancestral healing work"
        ),
        businessIdeas = listOf(
            "Home staging/design business",
            "Family counseling practice",
            "Genealogy services",
            "Home-based daycare",
            "Meal prep from home kitchen",
            "Ancestral healing retreats",
            "Real estate specializing in family homes",
            "Memory preservation services"
        ),
        workStyle = "Works best from home, needs strong work-life balance, emotionally invested in home-related work",
        idealWorkEnvironment = "HOME or home-like office, family-supportive, flexible for family needs",
        leadershipStyle = "Creates family-like team culture, nurtures employees, works from secure base",

        loveStyle = "Partner becomes family, creates home together, deeply devoted, needs shared roots and family values",
        romanticNeeds = listOf("Building home together", "Family planning alignment", "Deep emotional security", "Shared family values", "Home as sanctuary"),
        idealPartnerTraits = listOf("Family-oriented", "Wants home/roots", "Nurturing", "Loyal", "Emotionally secure", "Values tradition"),
        relationshipChallenges = listOf("Family enmeshment", "Too much time at home", "Difficulty with partner's family", "Overly dependent"),
        dealbreakers = listOf("Not wanting family/home", "Disrespecting family", "No roots", "Coldness at home", "Constant moving"),

        moneyApproach = "Earns for home security, invests heavily in property, saves for family legacy, spends on comfort",
        incomeStreams = listOf(
            "Home-based income (ideal)", "Real estate investments", "Family business",
            "Property income", "Home services", "Caregiving from home"
        ),
        spendingTendencies = "Heavy home investment, comfort spending, family spending, property improvement, nostalgic purchases",
        wealthBuildingTips = listOf(
            "Invest in real estate (natural talent)",
            "Create home-based income streams",
            "Build family wealth legacy",
            "Save for ultimate dream home",
            "Monetize home skills"
        ),

        learningStyle = "Learns best at home, emotionally connected to family history, memory-based, needs security to learn",
        educationApproach = "Home schooling appeal, family-supported education, emotionally invested in roots/history",
        skillDevelopment = listOf("Home mastery", "Family dynamics expertise", "Emotional security building", "Ancestral wisdom", "Nurturing perfection"),
        mentalStrengths = listOf("Deep emotional memory", "Ancestral intuition", "Family pattern recognition", "Home intelligence"),

        healthFocus = listOf("Stomach/digestive system (emotions + Cancer)", "Emotional eating at home", "Chest/breast health", "Family stress manifestation"),
        wellnessActivities = listOf(
            "Home workouts", "Cooking healing foods", "Family fitness",
            "Garden therapy", "Water features at home", "Comfort movement", "Home spa rituals"
        ),
        stressManagement = "Home time (essential), cooking, nesting, family connection, privacy, comfortable environment, crying at home",
        bodyAreas = listOf("Stomach", "Breasts", "Chest", "Digestive system", "Uterus"),

        hobbySuggestions = listOf(
            "Home improvement projects", "Cooking/baking mastery", "Gardening",
            "Genealogy research", "Family scrapbooking", "Interior decorating",
            "Family history preservation", "Nest building", "Collecting family heirlooms"
        ),
        creativeOutlets = listOf("Home decorating", "Cooking as art", "Family memory art", "Comfort crafts", "Ancestral honoring"),
        leisureActivities = listOf("Home time (primary)", "Family gatherings", "Cooking", "Nest building", "Memory organizing", "Property dreaming"),

        lifeThemes = listOf("Home as sanctuary", "Family devotion", "Ancestral honoring", "Emotional foundation", "Creating security"),
        soulPurpose = "To create ultimate emotional sanctuary and nurture family with deep ancestral wisdom",
        karmaLessons = listOf("Leaving nest when needed", "Balancing family and independence", "Not living in past", "Releasing family patterns"),
        spiritualGifts = listOf("Ancestral connection", "Ultimate nurturing", "Home magic", "Emotional foundation mastery", "Family healing"),

        homeStyle = "ULTIMATE COZY SANCTUARY, museum of memories, perfectly comfortable, family-centered, ancestral items, kitchen as heart",
        familyRole = "THE NURTURER, family emotional center, tradition keeper, home creator, mother figure (any gender), family glue",
        domesticNeeds = listOf("MUST have comfortable home", "Private sanctuary", "Family spaces", "Kitchen access", "Memory displays", "Ancestral altar"),

        socialStyle = "Private but welcoming to inner circle, prefers home entertaining, selective about who enters sanctuary",
        communicationStrengths = listOf("Emotional family conversations", "Nurturing home discussions", "Ancestral storytelling", "Private sharing"),
        networkingApproach = "Creates family-like professional bonds, home-based networking, values roots in business",
        friendshipStyle = "Friends become family, welcomes to home, nurturing host, deeply loyal, remembers everyone's home/family"
    )

    private fun cancer5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 5,

        strengths = listOf("Deeply nurturing with children", "Emotionally creative", "Protective in romance", "Sentimental joy", "Family-oriented play"),
        challenges = listOf("Overly protective of children", "Emotional drama in romance", "Moody creativity", "Fear of romantic hurt"),
        motivations = listOf("Nurturing children", "Creating emotional art", "Safe romantic love", "Family joy", "Sentimental pleasure"),
        talents = listOf("Childcare natural", "Emotional creativity", "Nurturing romance", "Memory-based art", "Protective play"),
        coreTraits = listOf("Emotionally playful", "Nurturing parent", "Sentimental romantic", "Creative with feelings", "Family joy focus"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Joy through nurturing children and emotional creativity, romance feels like family, sentimental pleasures",

        careerFields = listOf(
            "Childcare/teaching young children", "Children's emotional counseling", "Family entertainment",
            "Emotional arts/crafts", "Children's book writing", "Family photography",
            "Pediatric care", "Family events planning", "Sentimental products", "Creative therapy with children"
        ),
        businessIdeas = listOf(
            "Home daycare/childcare",
            "Children's emotional coaching",
            "Family-oriented art business",
            "Sentimental crafts sales",
            "Children's memory services",
            "Family event planning",
            "Emotional creativity workshops",
            "Nostalgic toy/game business"
        ),
        workStyle = "Emotionally creative work, needs to nurture through work, protective of creative projects",
        idealWorkEnvironment = "Family-friendly, allows emotional expression, creative freedom, child-safe",
        leadershipStyle = "Nurtures creative teams, protective of projects, creates emotionally safe creative space",

        loveStyle = "Romance feels like family, deeply devoted, nurturing partner, sentimental dates, protective love",
        romanticNeeds = listOf("Emotional safety in romance", "Nurturing love", "Family future together", "Sentimental courtship", "Protective partner", "Children discussion"),
        idealPartnerTraits = listOf("Wants family/children", "Emotionally safe", "Nurturing", "Sentimental", "Loyal", "Playful but caring"),
        relationshipChallenges = listOf("Too protective", "Emotional romance drama", "Moodiness in love", "Clingy", "Fear of heartbreak"),
        dealbreakers = listOf("Doesn't want children", "Emotionally unsafe", "Casual romance only", "Not sentimental", "Cruel to kids"),

        moneyApproach = "Earns through childcare/creative work, spends on children and sentimental items, careful with creative investments",
        incomeStreams = listOf(
            "Childcare income", "Teaching children", "Emotional art sales",
            "Family entertainment", "Children's products", "Creative therapy fees"
        ),
        spendingTendencies = "Spending on children (own or others), sentimental purchases, emotional art supplies, family activities, nostalgic toys",
        wealthBuildingTips = listOf(
            "Monetize childcare gifts",
            "Create emotional art for income",
            "Build family entertainment business",
            "Careful with speculative emotional investments",
            "Save for children's future"
        ),

        learningStyle = "Learns creatively with emotional connection, playful education, memory-based, needs nurturing teachers",
        educationApproach = "Emotionally invested in creative subjects, playful learning, child development interest",
        skillDevelopment = listOf("Childcare mastery", "Emotional creativity", "Nurturing arts", "Sentimental expression", "Protective skills"),
        mentalStrengths = listOf("Emotional creativity", "Intuition with children", "Memory for sentimental details", "Nurturing intelligence"),

        healthFocus = listOf("Heart health (emotions + 5th house)", "Back issues from childcare", "Emotional stress affecting heart", "Reproductive health"),
        wellnessActivities = listOf(
            "Playing with children", "Emotional creative movement", "Swimming with family",
            "Gentle family activities", "Creative expression", "Heart-opening yoga", "Sentimental dancing"
        ),
        stressManagement = "Time with children, emotional creativity, sentimental activities, nurturing others, family play, crying, comfort",
        bodyAreas = listOf("Heart", "Back", "Spine", "Upper back"),

        hobbySuggestions = listOf(
            "Childcare activities", "Emotional arts/crafts", "Family scrapbooking",
            "Children's storytelling", "Sentimental collecting", "Family games",
            "Memory-making activities", "Nostalgic hobbies", "Creative parenting projects"
        ),
        creativeOutlets = listOf("Emotional painting/art", "Children's creativity", "Sentimental crafts", "Memory books", "Family photography"),
        leisureActivities = listOf("Time with children", "Emotional creativity", "Family fun", "Sentimental pleasures", "Nostalgic entertainment"),

        lifeThemes = listOf("Nurturing children", "Emotional creativity", "Sentimental joy", "Protective love", "Family-centered pleasure"),
        soulPurpose = "To nurture children and create emotional art that brings sentimental joy to others",
        karmaLessons = listOf("Not over-protecting children", "Emotional boundaries in romance", "Letting kids grow", "Detachment from outcomes"),
        spiritualGifts = listOf("Natural nurturing of children", "Emotional creativity", "Sentimental magic", "Protective love energy"),

        homeStyle = "Child-friendly, emotionally safe play spaces, sentimental family items, creative areas, nurturing atmosphere for joy",
        familyRole = "Nurturing parent, emotionally playful family member, protector of children, creative fun organizer",
        domesticNeeds = listOf("Space for children", "Creative areas", "Sentimental joy items", "Safe play environment", "Family fun zones"),

        socialStyle = "Playful with children, emotionally creative socially, protective of young people, sentimental in joy",
        communicationStrengths = listOf("Talking to children with empathy", "Emotional creative expression", "Sentimental storytelling", "Nurturing words"),
        networkingApproach = "Family/child-focused connections, creative emotional networking, protective of creative circle",
        friendshipStyle = "Playful nurturing friendships, emotionally creative together, protective of friends' children, sentimental fun"
    )

    private fun cancer6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 6,

        strengths = listOf("Emotionally caring service", "Nurturing daily work", "Intuitive health instincts", "Protective of routines", "Sensitive to needs"),
        challenges = listOf("Emotional eating habits", "Work-mood connection", "Over-giving in service", "Digestive sensitivity", "Routine moodiness"),
        motivations = listOf("Nurturing through service", "Emotional health", "Caring for daily needs", "Creating comfort routines"),
        talents = listOf("Intuitive caregiving", "Emotional service", "Comfort creation", "Health nurturing", "Routine sensitivity"),
        coreTraits = listOf("Emotionally invested in work", "Nurturing server", "Sensitive to health", "Caring daily worker"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Serves with emotional care, daily routines tied to feelings, nurturing approach to health and work",

        careerFields = listOf(
            "Nursing/caregiving", "Nutrition/dietetics", "Emotional wellness coaching", "Home health care",
            "Compassionate medical care", "Animal care (nurturing)", "Food service (comfort focus)",
            "Cleaning/organizing (creating comfort)", "Hospice care", "Massage therapy"
        ),
        businessIdeas = listOf(
            "Meal prep/comfort food service",
            "Emotional wellness coaching",
            "Home healthcare services",
            "Nurturing pet care",
            "Comfort food catering",
            "Gentle cleaning services",
            "Holistic health coaching",
            "Emotional eating counseling"
        ),
        workStyle = "Needs emotionally caring work, nurturing approach to tasks, sensitive to work environment, devoted server",
        idealWorkEnvironment = "Emotionally supportive, family-like, allows nurturing, flexible for health needs, comfortable",
        leadershipStyle = "Manages with care and compassion, creates comfortable work environment, protective of team health",

        loveStyle = "Shows love through daily care and service, nurtures partner's health, creates comfortable routines together",
        romanticNeeds = listOf("Partner appreciates service", "Shared health values", "Comfortable daily life", "Emotional support in routines"),
        idealPartnerTraits = listOf("Appreciates nurturing", "Health-conscious", "Emotionally supportive", "Values daily comfort", "Kind"),
        relationshipChallenges = listOf("Over-serving partner", "Emotional eating stress", "Moodiness affecting routines", "Martyrdom"),
        dealbreakers = listOf("Taking service for granted", "Unhealthy lifestyle", "No appreciation", "Cruelty in daily life", "Laziness"),

        moneyApproach = "Earns through caring service, spends on health and comfort, budgets for emotional eating",
        incomeStreams = listOf(
            "Caregiving income", "Health services", "Food service pay",
            "Nurturing work", "Wellness coaching fees", "Comfort services"
        ),
        spendingTendencies = "Emotional eating spending, health products, comfort food, wellness services, daily comfort items",
        wealthBuildingTips = listOf(
            "Monetize nurturing service skills",
            "Create health/wellness income",
            "Build caregiving business",
            "Manage emotional spending on food",
            "Invest in wellness industry"
        ),

        learningStyle = "Learns through emotional connection to health topics, caring about subjects, memory-based skills",
        educationApproach = "Emotionally invested in health/service education, nurturing learning environment needed",
        skillDevelopment = listOf("Caregiving mastery", "Emotional service", "Health intuition", "Comfort creation", "Routine optimization"),
        mentalStrengths = listOf("Intuitive health insights", "Emotional task management", "Memory for daily details", "Caring efficiency"),

        healthFocus = listOf("Digestive system HIGHLY sensitive", "Emotional eating patterns", "Stomach issues from work stress", "Food-mood connection", "Breast health"),
        wellnessActivities = listOf(
            "Gentle nurturing exercise", "Swimming", "Emotional eating awareness",
            "Cooking healthy comfort foods", "Yoga for digestion", "Walking", "Self-care routines"
        ),
        stressManagement = "CRITICAL - Self-care (tends to over-give), healthy emotional eating, nurturing self, comfortable routines, rest",
        bodyAreas = listOf("Intestines", "Digestive system", "Stomach", "Nervous system affecting digestion"),

        hobbySuggestions = listOf(
            "Cooking healthy comfort foods", "Self-care routines", "Gentle exercise",
            "Pet care", "Organizing for comfort", "Health journaling",
            "Meal prep hobby", "Wellness practices", "Nurturing daily rituals"
        ),
        creativeOutlets = listOf("Comfort food creation", "Self-care rituals", "Health journaling", "Routine beautification"),
        leisureActivities = listOf("Self-nurturing activities", "Gentle movement", "Cooking", "Health reading", "Comfortable routines"),

        lifeThemes = listOf("Nurturing service", "Emotional health", "Daily comfort", "Caring work", "Self-care learning"),
        soulPurpose = "To serve others with emotional care while honoring own health and needs",
        karmaLessons = listOf("Self-care equal to other-care", "Healthy emotional eating", "Work boundaries", "Not martyring"),
        spiritualGifts = listOf("Healing nurturing presence", "Intuitive health wisdom", "Emotional service", "Comfort creation"),

        homeStyle = "Comfortable daily routines, well-organized for efficiency, health-supportive, nurturing daily atmosphere",
        familyRole = "Daily nurturer, meal preparer, health supporter, creates comfortable routines, caring service provider",
        domesticNeeds = listOf("Comfortable routines", "Health-supportive home", "Organized for efficiency", "Self-care space", "Kitchen access"),

        socialStyle = "Serves community with care, emotionally supportive coworker, nurturing helper, sensitive to others' needs",
        communicationStrengths = listOf("Caring service communication", "Empathetic health discussions", "Nurturing feedback", "Sensitive instructions"),
        networkingApproach = "Service-based connections, caring professional relationships, health/wellness networking",
        friendshipStyle = "Serves friends with care, nurturing helper, remembers health details, emotionally supportive daily"
    )

    private fun cancer7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 7,

        strengths = listOf("Deeply nurturing partnerships", "Emotionally devoted partner", "Creates family with partner", "Protective in relationships", "Intuitive about partner"),
        challenges = listOf("Overly dependent on partner", "Moody in relationship", "Too clingy", "Over-protective of partner", "Attracting needy partners"),
        motivations = listOf("Creating emotional family with partner", "Nurturing deep bond", "Building home together", "Emotional security through partnership"),
        talents = listOf("Deeply nurturing partner", "Intuitive about relationship needs", "Creating comfortable partnership", "Emotional devotion"),
        coreTraits = listOf("Partner becomes family", "Emotionally devoted", "Nurturing in love", "Seeks emotional security through relationship"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions fulfilled through partnership, attracts nurturing partners, creates family-like bond, deeply devoted",

        careerFields = listOf(
            "Marriage/family counseling", "Partnership mediation (emotional)", "Wedding planning (sentimental)",
            "Couples therapy", "Relationship coaching (nurturing)", "Family law (caring approach)",
            "Partnership consulting (emotional intelligence)", "Romantic event planning"
        ),
        businessIdeas = listOf(
            "Emotional couples coaching",
            "Wedding planning (sentimental focus)",
            "Partnership retreats",
            "Family mediation services",
            "Relationship counseling practice",
            "Couples retreat center",
            "Marriage preparation courses",
            "Partnership healing services"
        ),
        workStyle = "Works best with emotional partner, collaborative but nurturing, needs partnership to feel complete",
        idealWorkEnvironment = "Collaborative partnerships, emotionally supportive business relationships, family-like partnerships",
        leadershipStyle = "Leads through partnership with emotional intelligence, co-leadership style, nurturing collaboration",

        loveStyle = "DEEPLY devoted, partner becomes family, nurturing committed love, creates home together, emotionally all-in",
        romanticNeeds = listOf("Deep emotional commitment", "Partner becomes family", "Building home together", "Emotional security", "Nurturing devotion", "Loyalty", "Creating family"),
        idealPartnerTraits = listOf("Emotionally available", "Family-oriented", "Nurturing", "Loyal", "Wants home/commitment", "Protective", "Sensitive"),
        relationshipChallenges = listOf("Emotional dependency", "Clinginess", "Moodiness affecting relationship", "Over-protection", "Attracting needy partners", "Losing self in partner"),
        dealbreakers = listOf("Emotional unavailability", "Not wanting commitment/family", "Coldness", "Disloyalty", "No nurturing capacity", "Abandonment"),

        moneyApproach = "Earns through partnership work, shares resources deeply with partner, joint finances, comfortable spending together",
        incomeStreams = listOf(
            "Partnership business income", "Relationship coaching", "Couples work",
            "Collaborative ventures", "Marriage-related services", "Mediation fees"
        ),
        spendingTendencies = "Spending on partner and relationship, home with partner, shared emotional purchases, family planning costs",
        wealthBuildingTips = listOf(
            "Build partnership-based income",
            "Invest in relationship work skills",
            "Create joint financial security",
            "Monetize relationship wisdom",
            "Healthy financial boundaries despite emotional closeness"
        ),

        learningStyle = "Learns best with partner/collaborator, emotionally invested in relationship topics, memory through partnership",
        educationApproach = "Partnership-focused learning, emotional connection to relationship subjects, collaborative study",
        skillDevelopment = listOf("Nurturing partnership skills", "Emotional collaboration", "Relationship wisdom", "Committed devotion mastery"),
        mentalStrengths = listOf("Intuitive about partner's needs", "Emotional partnership intelligence", "Memory for relationship details"),

        healthFocus = listOf("Kidney health (7th house)", "Lower back issues", "Health affected by relationship emotional state", "Bladder sensitivity"),
        wellnessActivities = listOf(
            "Partner workouts", "Couples activities", "Swimming together",
            "Emotional partnership processing", "Gentle couples yoga", "Water therapy together"
        ),
        stressManagement = "Partner time, relationship communication, nurturing partner, creating comfortable home, emotional sharing, family time",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder", "Adrenals"),

        hobbySuggestions = listOf(
            "Couples activities", "Relationship growth work", "Building home together",
            "Family planning", "Partner hobbies", "Emotional connection practices",
            "Creating family traditions", "Sentimental couple projects"
        ),
        creativeOutlets = listOf("Relationship journaling", "Couple memory-making", "Home creation together", "Partnership art projects"),
        leisureActivities = listOf("Quality time with partner", "Building life together", "Family activities", "Nurturing relationship", "Home time"),

        lifeThemes = listOf("Devoted partnership", "Creating family through relationship", "Emotional commitment", "Nurturing love"),
        soulPurpose = "To create deeply nurturing, family-like partnership and experience emotional wholeness through committed love",
        karmaLessons = listOf("Healthy dependency vs codependency", "Maintaining self in partnership", "Not losing identity", "Emotional boundaries in love"),
        spiritualGifts = listOf("Deeply nurturing partnership", "Emotional devotion", "Creating family", "Intuitive relationship wisdom"),

        homeStyle = "Created WITH partner, family-oriented couple space, comfortable for both, sentimental shared items, nest for two becoming family",
        familyRole = "Devoted partner, creates new family with relationship, nurturing spouse, emotionally committed, protective of partnership",
        domesticNeeds = listOf("Home WITH partner", "Shared emotional spaces", "Comfortable couple areas", "Family-building environment", "Sentimental togetherness"),

        socialStyle = "Social as couple, partner-focused, attracts emotionally available people, creates family-like friendships through partner",
        communicationStrengths = listOf("Emotional partnership communication", "Nurturing relationship talk", "Intuitive understanding of partner", "Caring couple dialogue"),
        networkingApproach = "Partnership-based professional connections, collaborative networking, emotionally invested in business relationships",
        friendshipStyle = "Friends with couples, partner is best friend, nurturing in friendships, loyal, friends become family through partnership"
    )

    private fun cancer8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 8,

        strengths = listOf("Deep emotional intimacy", "Intuitive about taboos", "Psychic sensitivity to undercurrents", "Nurturing through crisis", "Emotional transformation power"),
        challenges = listOf("Emotional intensity overwhelming", "Difficulty letting go", "Psychic overwhelm", "Fears around death/loss", "Emotional control issues"),
        motivations = listOf("Deep emotional bonding", "Understanding emotional mysteries", "Transforming through nurturing", "Healing family wounds"),
        talents = listOf("Emotional depth work", "Intuitive crisis support", "Deep nurturing", "Psychic emotional reading", "Transformation through care"),
        coreTraits = listOf("Deeply emotionally intense", "Psychically sensitive", "Transformative nurturer", "Intimately caring", "Emotionally powerful"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions run deep and psychic, intuitive about hidden things, transforms through emotional depth, nurturing in crisis",

        careerFields = listOf(
            "Psychotherapy (deep emotional)", "Death doula/hospice (nurturing end-of-life)", "Trauma counseling",
            "Psychic/intuitive counseling", "Financial therapy", "Inheritance/estate work (emotional)",
            "Sex therapy (nurturing approach)", "Grief counseling", "Deep transformation coaching"
        ),
        businessIdeas = listOf(
            "Deep emotional healing practice",
            "Psychic intuitive services",
            "Grief support services",
            "Trauma therapy practice",
            "Financial emotional counseling",
            "End-of-life doula services",
            "Deep transformation retreats",
            "Intimacy coaching (emotional)"
        ),
        workStyle = "Needs deep emotional work, intuitive approach, transformative projects, crisis-ready, nurturing in intensity",
        idealWorkEnvironment = "Allows emotional depth, crisis work, transformation focus, psychically safe, private enough for intensity",
        leadershipStyle = "Leads through emotional depth and intuitive crisis management, nurtures through transformation",

        loveStyle = "Intensely emotionally intimate, psychically bonded, transformative relationships, deep nurturing, possessive love",
        romanticNeeds = listOf("Deep emotional intimacy", "Psychic connection", "Sexual emotional bonding", "Shared resources deeply", "Transformation together", "Loyalty", "Soul merging"),
        idealPartnerTraits = listOf("Emotionally deep", "Psychically open", "Loyal", "Transformative", "Intimately nurturing", "Handles intensity", "Trustworthy"),
        relationshipChallenges = listOf("Emotional intensity overwhelming", "Possessiveness", "Difficulty with emotional letting go", "Power struggles", "Psychic overwhelm", "Fear of betrayal"),
        dealbreakers = listOf("Emotional betrayal", "Superficiality", "Disloyalty", "No depth", "Financial dishonesty", "Sexual coldness", "Abandonment"),

        moneyApproach = "Emotional about shared resources, intuitive about investments, inheritance possible, deeply invested in joint finances",
        incomeStreams = listOf(
            "Deep transformation work income", "Psychic services", "Therapy fees",
            "Crisis work pay", "Inheritance (possible)", "Emotional financial work", "Intimacy coaching"
        ),
        spendingTendencies = "Emotional spending on depth work, psychic services, transformation, crisis needs, joint emotional purchases",
        wealthBuildingTips = listOf(
            "Monetize deep emotional work",
            "Intuitive investing",
            "Build crisis/transformation skills (valuable)",
            "Careful with emotional joint finances",
            "Create depth-based income"
        ),

        learningStyle = "Learns through deep emotional engagement, psychic absorption, transformative education, crisis learning",
        educationApproach = "Emotionally invested in psychology/mystery topics, deep student, transformative learning",
        skillDevelopment = listOf("Deep emotional mastery", "Psychic development", "Crisis nurturing", "Transformation skills", "Intimacy intelligence"),
        mentalStrengths = listOf("Psychic emotional intuition", "Deep pattern recognition", "Intuitive crisis understanding", "Transformation wisdom"),

        healthFocus = listOf("Reproductive health (emotional connection)", "Sexual organs", "Eliminative system", "Psychosomatic issues from emotional depth"),
        wellnessActivities = listOf(
            "Deep emotional release work", "Transformative yoga", "Water therapy (deep)",
            "Psychic protection practices", "Sexual health nurturing", "Emotional healing modalities"
        ),
        stressManagement = "CRITICAL - Deep emotional processing, psychic protection, transformation work, therapy, water, privacy, nurturing self through intensity",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder", "Sexual organs"),

        hobbySuggestions = listOf(
            "Psychic development", "Deep emotional study", "Transformation work",
            "Genealogy (family mysteries)", "Occult studies", "Death/rebirth practices",
            "Deep water activities", "Crisis volunteering", "Emotional depth exploration"
        ),
        creativeOutlets = listOf("Deep emotional art", "Psychic expression", "Transformation journaling", "Intimate creative work"),
        leisureActivities = listOf("Deep emotional processing", "Psychic exploration", "Transformation practices", "Intimate activities", "Crisis support"),

        lifeThemes = listOf("Deep emotional transformation", "Psychic nurturing", "Intimate bonding", "Crisis care", "Emotional rebirth"),
        soulPurpose = "To transform through deep emotional work and nurture others through crisis and intimacy",
        karmaLessons = listOf("Healthy emotional boundaries in depth", "Letting go", "Trust without control", "Managing psychic sensitivity", "Releasing past wounds"),
        spiritualGifts = listOf("Psychic emotional intuition", "Deep nurturing", "Transformation power", "Crisis wisdom", "Emotional healing presence"),

        homeStyle = "Deeply private emotional sanctuary, psychically protected, allows transformation, intimate safe space, intense but nurturing",
        familyRole = "Deep family emotional healer, psychic one, transforms family patterns, nurtures through crisis, keeps family secrets",
        domesticNeeds = listOf("Deep privacy", "Psychic safety", "Transformation space", "Emotional intimacy areas", "Protected sanctuary"),

        socialStyle = "Selectively deeply intimate socially, psychically reads people, intense emotional connections, crisis support friend",
        communicationStrengths = listOf("Deep emotional conversations", "Psychic communication", "Intimacy discussions", "Transformation talk", "Crisis support words"),
        networkingApproach = "Deep intimate professional connections, psychically selective, transformation-based networking",
        friendshipStyle = "Few but deeply intimate friendships, psychically bonded, nurtures through crisis, loyal, transformative relationships"
    )

    private fun cancer9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 9,

        strengths = listOf("Intuitive philosophy", "Emotional connection to beliefs", "Nurturing teaching style", "Ancestral wisdom seeking", "Sentimental travel"),
        challenges = listOf("Emotional attachment to beliefs", "Homesickness when traveling", "Difficulty with foreign/different", "Nostalgic philosophy"),
        motivations = listOf("Emotional truth-seeking", "Connecting to ancestral wisdom", "Nurturing through teaching", "Comfortable exploration"),
        talents = listOf("Intuitive teaching", "Emotional philosophy", "Nurturing guidance", "Ancestral knowledge channeling", "Comfort-based learning"),
        coreTraits = listOf("Emotionally philosophical", "Intuitively faithful", "Nurturing teacher", "Comfort-seeking explorer", "Sentimental believer"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Beliefs rooted in emotions and intuition, teaches with nurturing care, explores with comfort needs",

        careerFields = listOf(
            "Emotional/spiritual teaching", "Family history education", "Nurturing higher education",
            "Ancestral wisdom teaching", "Emotional philosophy", "Cultural anthropology (family focus)",
            "Publishing family stories", "Intuitive guidance", "Comfortable travel guidance"
        ),
        businessIdeas = listOf(
            "Emotional wisdom teaching",
            "Ancestral healing retreats",
            "Family history services",
            "Intuitive spiritual coaching",
            "Comfortable travel planning",
            "Nurturing educational courses",
            "Cultural family connections",
            "Emotional philosophy workshops"
        ),
        workStyle = "Teaches with emotional care, needs belief in work, intuitive approach to ideas, comfortable exploration",
        idealWorkEnvironment = "Emotionally supportive, allows intuitive teaching, family-like educational community, comfortable travel",
        leadershipStyle = "Leads with emotional wisdom and nurturing guidance, creates safe learning environment",

        loveStyle = "Needs partner with shared emotional beliefs, comfortable exploration together, family-oriented faith",
        romanticNeeds = listOf("Shared emotional values", "Comfortable adventures", "Intuitive connection", "Family-minded philosophy", "Nurturing growth together"),
        idealPartnerTraits = listOf("Emotionally wise", "Open-minded but rooted", "Family-oriented beliefs", "Comfortable explorer", "Intuitive", "Nurturing teacher"),
        relationshipChallenges = listOf("Different belief systems", "Homesickness affecting relationship", "Emotional attachment to own philosophy"),
        dealbreakers = listOf("Mocking beliefs", "No family values", "Cold philosophy", "Constant uncomfortable travel", "No intuitive connection"),

        moneyApproach = "Earns through emotional teaching, comfortable with education investments, saves for meaningful travel",
        incomeStreams = listOf(
            "Teaching income", "Spiritual coaching fees", "Publishing ancestral wisdom",
            "Comfortable travel guiding", "Educational services", "Intuitive guidance fees"
        ),
        spendingTendencies = "Emotional education spending, comfortable travel, spiritual growth, family history research, sentimental cultural items",
        wealthBuildingTips = listOf(
            "Monetize emotional wisdom teaching",
            "Publish ancestral knowledge",
            "Create comfortable travel services",
            "Build intuitive coaching business",
            "Education investments aligned with beliefs"
        ),

        learningStyle = "Emotionally invested in big ideas, intuitive learning, needs to feel beliefs, comfortable educational environments",
        educationApproach = "Values emotional and ancestral wisdom, nurturing educational experiences, intuitive philosophy student",
        skillDevelopment = listOf("Intuitive teaching", "Emotional wisdom", "Ancestral knowledge", "Comfortable exploration", "Nurturing guidance"),
        mentalStrengths = listOf("Intuitive philosophical understanding", "Emotional wisdom", "Ancestral pattern recognition", "Comfort-based learning"),

        healthFocus = listOf("Hip/thigh health", "Liver health", "Travel-related health sensitivity", "Emotional stress from belief challenges"),
        wellnessActivities = listOf(
            "Comfortable outdoor activities", "Gentle exploration hikes", "Swimming",
            "Yoga with philosophical focus", "Emotional movement", "Nurturing travel wellness"
        ),
        stressManagement = "Connecting to beliefs, ancestral practices, comfortable exploration, home base, family wisdom, intuitive practices",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Ancestral research", "Emotional philosophy study", "Comfortable travel",
            "Family history writing", "Intuitive practices", "Cultural family exploration",
            "Spiritual nurturing practices", "Teaching/mentoring", "Sentimental journeys"
        ),
        creativeOutlets = listOf("Writing family wisdom", "Emotional philosophy expression", "Ancestral art", "Comfortable travel journaling"),
        leisureActivities = listOf("Meaningful comfortable travel", "Spiritual reading", "Ancestral practices", "Family wisdom exploration", "Intuitive study"),

        lifeThemes = listOf("Emotional wisdom", "Ancestral connection", "Intuitive beliefs", "Nurturing teaching", "Comfortable exploration"),
        soulPurpose = "To teach emotional wisdom and ancestral knowledge with nurturing care",
        karmaLessons = listOf("Opening to different beliefs", "Comfortable with unfamiliar", "Balancing roots and exploration", "Teaching without imposing"),
        spiritualGifts = listOf("Intuitive wisdom", "Ancestral channeling", "Emotional philosophy", "Nurturing guidance", "Psychic teaching"),

        homeStyle = "Globally inspired but comfortable, ancestral items, philosophical atmosphere, family wisdom displayed, comfortable for learning",
        familyRole = "Family wisdom teacher, ancestral knowledge keeper, nurturing guide, emotional philosopher, comfortable explorer",
        domesticNeeds = listOf("Space for spiritual practices", "Ancestral altar", "Comfortable study area", "Family wisdom library", "Intuitive sanctuary"),

        socialStyle = "Emotionally open to different cultures (if comfortable), nurturing with diverse people, family-like global connections",
        communicationStrengths = listOf("Nurturing teaching", "Emotional wisdom sharing", "Intuitive philosophy expression", "Ancestral storytelling"),
        networkingApproach = "Emotional wisdom-based connections, comfortable international networking, family-like educational relationships",
        friendshipStyle = "Emotionally philosophical friendships, shares beliefs with care, nurtures friends' growth, comfortable exploration together"
    )

    private fun cancer10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 10,

        strengths = listOf("Nurturing public presence", "Emotionally intelligent leadership", "Creates family-like teams", "Protective of career", "Intuitive professional moves"),
        challenges = listOf("Career mood swings", "Public emotional sensitivity", "Over-attachment to career", "Difficulty with harsh professional environments"),
        motivations = listOf("Emotionally fulfilling career", "Nurturing through work", "Creating professional family", "Building secure career legacy"),
        talents = listOf("Emotionally intelligent leadership", "Nurturing management", "Public empathy", "Intuitive career moves", "Creating safe professional culture"),
        coreTraits = listOf("Emotionally invested in career", "Nurturing leader", "Public nurturer", "Security-driven professional", "Family-like boss"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Career identity rooted in emotional intelligence and nurturing, public presence caring and protective",

        careerFields = listOf(
            "CEO of family-oriented business", "Emotionally intelligent leadership", "Public caregiving roles",
            "Nonprofit leadership (nurturing causes)", "Family business leadership", "Childcare center director",
            "Emotional wellness organization head", "Public nutrition/health", "Maternal health leadership", "Social work director"
        ),
        businessIdeas = listOf(
            "Family-oriented business empire",
            "Emotional intelligence training company",
            "Nurturing leadership consulting",
            "Public caregiving services",
            "Family-friendly products business",
            "Emotional wellness organization",
            "Home-based business scaled publicly",
            "Comfort-focused brand"
        ),
        workStyle = "Emotionally intelligent professional, nurturing leadership, needs meaningful career, protective of team, intuitive decisions",
        idealWorkEnvironment = "Family-friendly, emotionally supportive culture, allows work-life balance, public caregiving role, leadership position",
        leadershipStyle = "Nurtures team like family, emotionally intelligent boss, protective of employees, creates psychologically safe workplace",

        loveStyle = "Career often demanding, needs partner who understands professional nurturing role, emotionally devoted when present",
        romanticNeeds = listOf("Understanding of career devotion", "Work-life balance support", "Family-minded partner", "Emotional support for public role"),
        idealPartnerTraits = listOf("Career-supportive", "Emotionally mature", "Family-oriented", "Independent enough", "Patient", "Proud of accomplishments"),
        relationshipChallenges = listOf("Career consuming emotional energy", "Public life affecting privacy", "Work-home balance", "Emotional exhaustion"),
        dealbreakers = listOf("Jealousy of career", "No family orientation", "Demanding too much time", "Not emotionally supportive", "Career sabotage"),

        moneyApproach = "Earns through emotionally intelligent leadership, builds career wealth for family security, nurturing with professional resources",
        incomeStreams = listOf(
            "Executive leadership salary", "Business ownership (family-oriented)", "Public caregiving pay",
            "Emotional intelligence consulting", "Nonprofit leadership", "Board positions", "Family business income"
        ),
        spendingTendencies = "Professional image spending (comfortable style), career development, family support, work-life balance investments",
        wealthBuildingTips = listOf(
            "Leverage emotional intelligence in career",
            "Build family-oriented business",
            "Nurturing leadership consulting",
            "Invest career earnings in security",
            "Create legacy wealth for family"
        ),

        learningStyle = "Emotionally invested in career education, needs nurturing professional development, leadership learning",
        educationApproach = "Career-advancing education with emotional intelligence focus, family-supportive learning",
        skillDevelopment = listOf("Emotional intelligence mastery", "Nurturing leadership", "Public caregiving", "Professional empathy", "Intuitive management"),
        mentalStrengths = listOf("Emotional intelligence", "Intuitive career decisions", "Public empathy", "Nurturing leadership wisdom"),

        healthFocus = listOf("Knee health", "Career stress affecting body", "Emotional exhaustion", "Digestive issues from work stress", "Bone health"),
        wellnessActivities = listOf(
            "Work-life balance exercise", "Nurturing self-care", "Family fitness",
            "Stress management (critical)", "Swimming for relaxation", "Gentle executive wellness"
        ),
        stressManagement = "CRITICAL - Work-life boundaries, family time, home sanctuary, emotional processing, self-nurturing, therapy, vacation",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Teeth", "Digestive system from stress"),

        hobbySuggestions = listOf(
            "Non-work family time (critical)", "Emotional wellness practices", "Home projects",
            "Family activities", "Leadership development", "Professional networking (caring)",
            "Work-life balance hobbies", "Nurturing self-care"
        ),
        creativeOutlets = listOf("Leadership thought sharing", "Emotional intelligence writing", "Family-work balance expression", "Nurturing innovation"),
        leisureActivities = listOf("Family time (essential)", "Home sanctuary time", "Emotional rest", "Comfortable relaxation", "Professional care events"),

        lifeThemes = listOf("Emotionally intelligent leadership", "Nurturing career", "Public caregiving", "Family-work balance", "Professional legacy"),
        soulPurpose = "To lead with emotional intelligence and create family-like professional environments that nurture people",
        karmaLessons = listOf("Work-life balance", "Not over-identifying with career", "Receiving nurturing (not just giving)", "Emotional boundaries professionally"),
        spiritualGifts = listOf("Emotional leadership wisdom", "Public nurturing presence", "Intuitive career guidance", "Creating safe professional spaces"),

        homeStyle = "Sanctuary from public career, family-focused, comfortable rest space, separates work and home, nurturing private retreat",
        familyRole = "Successful nurturer, provides for family through career, emotionally present when home, protective provider, work-life balancer",
        domesticNeeds = listOf("Separate work-home spaces", "Family sanctuary", "Comfortable rest areas", "Emotional privacy", "Nurturing retreat"),

        socialStyle = "Publicly nurturing and emotionally intelligent, professional family-building, caring public presence, protective of team",
        communicationStrengths = listOf("Emotionally intelligent leadership communication", "Public empathy", "Nurturing professional voice", "Caring management"),
        networkingApproach = "Emotionally authentic professional connections, family-like business relationships, nurturing networking, protective of professional circle",
        friendshipStyle = "Professional friendships like family, emotionally supportive colleagues, protective of career circle, nurturing mentor/mentee bonds"
    )

    private fun cancer11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 11,

        strengths = listOf("Deeply nurturing friendships", "Emotionally intuitive with groups", "Creates family-like community", "Protective of friends", "Sentimental about causes"),
        challenges = listOf("Over-emotional in groups", "Hurt by community dynamics", "Moody with friends", "Too attached to social circles"),
        motivations = listOf("Creating emotional community", "Nurturing friendships", "Comfortable group belonging", "Emotionally meaningful causes"),
        talents = listOf("Building family-like friendships", "Intuitive community building", "Emotional group facilitation", "Nurturing social causes"),
        coreTraits = listOf("Emotionally invested in friendships", "Nurturing friend", "Creates community family", "Intuitively social", "Protective of groups"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions fulfilled through friendships and community, creates family-like social circles, nurturing with groups",

        careerFields = listOf(
            "Community emotional organizing", "Nurturing group facilitation", "Family-oriented nonprofit work",
            "Emotional support groups leadership", "Friendship coaching", "Community caregiving coordination",
            "Social work (community focus)", "Family-like team building", "Emotionally supportive networking"
        ),
        businessIdeas = listOf(
            "Community emotional wellness services",
            "Family-like networking groups",
            "Nurturing social platforms",
            "Emotional support community",
            "Friend-matching services (emotional focus)",
            "Community caregiving coordination",
            "Group emotional coaching",
            "Family-oriented social causes"
        ),
        workStyle = "Collaborative with emotional bonds, creates family-like teams, intuitive with group dynamics, nurturing in collaboration",
        idealWorkEnvironment = "Team feels like family, emotionally supportive groups, community-focused, collaborative with care",
        leadershipStyle = "Leads groups with nurturing care, creates emotionally safe community, protective of team",

        loveStyle = "Needs partner who's also best friend, values shared friend circle, creates family with partner's friends too",
        romanticNeeds = listOf("Partner as best friend", "Shared caring friend group", "Community involvement together", "Emotional social connection"),
        idealPartnerTraits = listOf("Great friend first", "Emotionally open socially", "Values community", "Nurturing with friends", "Family-minded social"),
        relationshipChallenges = listOf("Friends affecting relationship", "Emotional friend drama", "Over-involvement in friend issues", "Moodiness in social settings"),
        dealbreakers = listOf("Isolating from friends", "Mean to friend group", "No social emotional intelligence", "Competitive with friends"),

        moneyApproach = "Earns through emotionally intelligent community work, spends on friends and causes, crowdfunding for emotional purposes",
        incomeStreams = listOf(
            "Community services income", "Group facilitation fees", "Friendship coaching",
            "Emotional networking income", "Social cause work", "Community caregiving pay"
        ),
        spendingTendencies = "Generous spending on friends, emotional cause donations, group activities, community support, sentimental friend gifts",
        wealthBuildingTips = listOf(
            "Monetize community building skills",
            "Create emotional networking income",
            "Build friendship-based business",
            "Set boundaries on friend spending",
            "Leverage social emotional intelligence"
        ),

        learningStyle = "Learns in emotionally supportive groups, collaborative caring study, peer emotional connections important",
        educationApproach = "Emotionally invested in community/social topics, group learning appeal, nurturing study groups",
        skillDevelopment = listOf("Emotional community building", "Nurturing group facilitation", "Friendship intelligence", "Social emotional skills"),
        mentalStrengths = listOf("Intuitive group dynamics reading", "Emotional social intelligence", "Memory for friend details", "Community empathy"),

        healthFocus = listOf("Ankle/calf health", "Circulatory system", "Social stress affecting health", "Emotional community stress"),
        wellnessActivities = listOf(
            "Group fitness (family-like)", "Swimming with friends", "Team gentle activities",
            "Community wellness events", "Social emotional support", "Friend exercise dates"
        ),
        stressManagement = "Time with caring friends, emotional community support, nurturing friendships, group activities (comfortable), family-like gatherings",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "Family-like friend activities", "Community emotional volunteering", "Group nurturing hobbies",
            "Friend gatherings", "Social causes (emotional)", "Community building",
            "Support group participation", "Friend circle creation"
        ),
        creativeOutlets = listOf("Community emotional art", "Group creative projects", "Friendship expression", "Social nurturing creativity"),
        leisureActivities = listOf("Friend family time", "Community gatherings", "Emotional group activities", "Comfortable social events"),

        lifeThemes = listOf("Emotionally nurturing community", "Family-like friendships", "Caring causes", "Intuitive social connection"),
        soulPurpose = "To create family-like communities and nurture friendships with emotional depth and care",
        karmaLessons = listOf("Healthy friend boundaries", "Not taking group dynamics personally", "Independence within community", "Releasing toxic friendships"),
        spiritualGifts = listOf("Community nurturing power", "Friendship emotional intelligence", "Social intuition", "Group healing presence"),

        homeStyle = "Welcoming to friends (home is community hub), comfortable for groups, nurturing social space, friends feel like family here",
        familyRole = "Brings friends into family, nurtures community connections, creates social family, protective of friend circle",
        domesticNeeds = listOf("Space for friend gatherings", "Comfortable group areas", "Welcoming atmosphere", "Community hospitality", "Emotional social zones"),

        socialStyle = "Deeply nurturing with friends, emotionally intuitive in groups, creates family-like social circles, protective of community",
        communicationStrengths = listOf("Emotional friend conversations", "Nurturing group communication", "Intuitive social connection", "Caring community voice"),
        networkingApproach = "Emotionally authentic social connections, family-like professional networks, nurturing community building",
        friendshipStyle = "DEEPLY DEVOTED friendships (friends are family), emotionally nurturing, loyal, protective, remembers everything about friends, intuitive support"
    )

    private fun cancer12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Cancer",
        houseNumber = 12,

        strengths = listOf("Deep psychic intuition", "Emotional spiritual connection", "Unconscious nurturing power", "Ancestral healing gifts", "Compassionate solitude"),
        challenges = listOf("Unconscious emotional patterns from childhood", "Hidden fears around safety", "Difficulty expressing needs", "Emotional overwhelm", "Repressed feelings"),
        motivations = listOf("Healing ancestral wounds", "Spiritual emotional connection", "Understanding unconscious patterns", "Finding inner sanctuary"),
        talents = listOf("Psychic nurturing", "Spiritual emotional healing", "Dream wisdom", "Unconscious empathy", "Ancestral channeling"),
        coreTraits = listOf("Deeply psychic", "Unconsciously nurturing", "Spiritually emotional", "Hidden sensitivity", "Ancestrally connected"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions deeply hidden but powerful, psychic sensitivity, unconscious nurturing, spiritual emotional connection",

        careerFields = listOf(
            "Spiritual counseling (emotional)", "Hospital/hospice (nurturing end-of-life)", "Prison emotional support",
            "Retreat center (nurturing)", "Dream therapy", "Ancestral healing work",
            "Psychic emotional services", "Behind-scenes caregiving", "Unconscious pattern therapy", "Isolated nurturing work"
        ),
        businessIdeas = listOf(
            "Emotional spiritual retreat center",
            "Psychic nurturing services",
            "Ancestral healing practice",
            "Dream interpretation services",
            "Hidden emotional healing",
            "Spiritual caregiving",
            "Unconscious pattern coaching",
            "Solitary emotional sanctuary"
        ),
        workStyle = "Works best in solitude or behind scenes, deeply intuitive work, emotional spiritual approach, hidden nurturing",
        idealWorkEnvironment = "Private, spiritually supportive, allows emotional depth, solitary or small intimate groups, healing focus",
        leadershipStyle = "Leads quietly through emotional wisdom and psychic intuition, nurtures from behind scenes",

        loveStyle = "Hidden emotional depths, secretly deeply devoted, needs emotional privacy, psychic bond, fears vulnerability",
        romanticNeeds = listOf("Understanding of emotional privacy", "Psychic connection", "Spiritual bond", "Patience with hidden feelings", "Emotional safety", "Solitude time"),
        idealPartnerTraits = listOf("Psychically sensitive", "Emotionally patient", "Spiritually aware", "Respects privacy", "Understands hidden depths", "Nurturing"),
        relationshipChallenges = listOf("Hidden emotional needs", "Difficulty expressing feelings", "Unconscious patterns surfacing", "Too much emotional privacy", "Psychic overwhelm"),
        dealbreakers = listOf("Emotional invasion", "Spiritual closed-mindedness", "No empathy", "Forcing emotional expression", "Mocking sensitivity"),

        moneyApproach = "Unconscious emotional spending patterns, behind-scenes income, intuitive about hidden finances, spiritual money views",
        incomeStreams = listOf(
            "Spiritual healing income", "Retreat facilitation", "Psychic services",
            "Behind-scenes caregiving", "Dream work fees", "Ancestral healing", "Isolated emotional work"
        ),
        spendingTendencies = "Hidden emotional shopping, spiritual spending, unconscious comfort purchases, private emotional spending",
        wealthBuildingTips = listOf(
            "Monetize psychic/spiritual gifts",
            "Create solitary income streams",
            "Address unconscious money patterns",
            "Build healing-based income",
            "Ancestral wealth healing work"
        ),

        learningStyle = "Learns through intuition and dreams, absorbs unconsciously, needs emotional privacy to study, spiritual learning",
        educationApproach = "Emotionally invested in psychology/spirituality, private study, unconscious absorption, dream learning",
        skillDevelopment = listOf("Psychic intuition mastery", "Emotional healing", "Dream work", "Ancestral channeling", "Unconscious pattern recognition"),
        mentalStrengths = listOf("Deep psychic intuition", "Unconscious emotional wisdom", "Dream intelligence", "Ancestral knowing", "Spiritual empathy"),

        healthFocus = listOf("Feet health", "Lymphatic system", "Immune system (emotions)", "Psychosomatic issues", "Unconscious stress manifestation"),
        wellnessActivities = listOf(
            "Swimming (spiritual)", "Gentle water therapy", "Dream work", "Meditation",
            "Emotional energy healing", "Barefoot grounding", "Spiritual movement", "Ancestral healing practices"
        ),
        stressManagement = "CRITICAL - Solitude, emotional sanctuary time, water therapy, meditation, dream work, therapy, spiritual practices, crying privately",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Pineal gland", "Unconscious body"),

        hobbySuggestions = listOf(
            "Meditation/spiritual practices", "Dream journaling", "Ancestral research",
            "Psychic development", "Private emotional art", "Water activities (alone)",
            "Retreat participation", "Unconscious exploration", "Solitary nurturing hobbies"
        ),
        creativeOutlets = listOf("Dream art", "Spiritual emotional expression", "Ancestral creativity", "Private nurturing art", "Unconscious channeling"),
        leisureActivities = listOf("Solitary sanctuary time", "Spiritual practices", "Dream work", "Emotional privacy", "Water meditation", "Ancestral connection"),

        lifeThemes = listOf("Psychic emotional healing", "Ancestral wisdom", "Unconscious nurturing", "Spiritual empathy", "Hidden sensitivity"),
        soulPurpose = "To heal unconscious emotional patterns and ancestral wounds through psychic nurturing and spiritual compassion",
        karmaLessons = listOf("Expressing hidden emotions healthily", "Balancing solitude and connection", "Healing childhood wounds", "Conscious emotional patterns", "Healthy boundaries"),
        spiritualGifts = listOf("POWERFUL psychic intuition", "Ancestral channeling", "Emotional spiritual healing", "Dream wisdom", "Unconscious empathy", "Compassionate presence"),

        homeStyle = "ULTIMATE private sanctuary, spiritually protective, emotionally safe, allows deep feeling privacy, ancestral altar, water features",
        familyRole = "Hidden emotional healer, psychic family member, ancestral wisdom keeper, private nurturer, behind-scenes family support",
        domesticNeeds = listOf("DEEP privacy", "Spiritual sanctuary", "Emotional safety", "Water access", "Solitude space", "Ancestral honoring area"),

        socialStyle = "Privately psychic, selectively social, hidden emotional depths, spiritual connections, compassionate but boundaried",
        communicationStrengths = listOf("Psychic emotional understanding", "Spiritual empathy communication", "Dream sharing", "Ancestral wisdom (private)"),
        networkingApproach = "Behind-scenes emotional connections, spiritual professional relationships, psychically selective, compassionate networking",
        friendshipStyle = "Few deeply psychic friendships, hidden loyalty, spiritual bonds, emotionally private but devoted, unconscious understanding"
    )
}
