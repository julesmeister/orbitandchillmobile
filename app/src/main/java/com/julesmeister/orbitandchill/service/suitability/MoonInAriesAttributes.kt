package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Aries Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Aries: Cardinal Fire - Bold, pioneering, assertive, independent, courageous
 *
 * Moon in Aries = Emotional warrior, instinctive courage, need for independence in feelings
 */
object MoonInAriesAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> aries1stHouse()
            2 -> aries2ndHouse()
            3 -> aries3rdHouse()
            4 -> aries4thHouse()
            5 -> aries5thHouse()
            6 -> aries6thHouse()
            7 -> aries7thHouse()
            8 -> aries8thHouse()
            9 -> aries9thHouse()
            10 -> aries10thHouse()
            11 -> aries11thHouse()
            12 -> aries12thHouse()
            else -> null
        }
    }

    private fun aries1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 1,

        strengths = listOf("Emotional courage", "Quick instincts", "Independent feelings", "Passionate nature", "Emotional honesty"),
        challenges = listOf("Emotional impulsivity", "Mood swings", "Impatient with feelings", "Reactive emotions"),
        motivations = listOf("Emotional independence", "Being first emotionally", "Passionate expression", "Instinctive action"),
        talents = listOf("Quick emotional responses", "Courageous feelings", "Passionate expression", "Emotional leadership"),
        coreTraits = listOf("Emotionally bold", "Instinctively reactive", "Passionate", "Independent feeler", "Quick to anger/joy"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions worn on sleeve, instinctively bold and reactive, feelings drive identity",

        // CAREER & BUSINESS
        careerFields = listOf(
            "Emergency response counseling", "Crisis intervention", "Motivational coaching",
            "Athletic psychology", "Anger management specialist", "First responder support",
            "Emotional freedom coaching", "Passion-driven entrepreneurship"
        ),
        businessIdeas = listOf(
            "Emotional courage coaching",
            "Crisis response consulting",
            "Passionate personal branding",
            "Bold emotional wellness app",
            "First-to-market emotional products",
            "Anger transformation workshops",
            "Instinct-based decision coaching",
            "Pioneering therapy methods"
        ),
        workStyle = "Emotionally driven, needs passionate engagement, works best when emotionally invested",
        idealWorkEnvironment = "Fast-paced, emotionally honest, allows passionate expression, pioneering",
        leadershipStyle = "Leads with passion and emotional courage, inspires through authentic feeling",

        // LOVE & RELATIONSHIPS
        loveStyle = "Passionate, emotionally direct, needs excitement and independence in love",
        romanticNeeds = listOf("Emotional excitement", "Independence in feelings", "Passionate expression", "Emotional honesty", "Space to feel"),
        idealPartnerTraits = listOf("Emotionally brave", "Passionate", "Independent", "Honest about feelings", "Exciting"),
        relationshipChallenges = listOf("Emotional reactivity", "Need for independence", "Impatience", "Quick to anger"),
        dealbreakers = listOf("Emotional manipulation", "Passive-aggressive behavior", "Lack of passion", "Emotional dependency"),

        // MONEY & FINANCES
        moneyApproach = "Emotionally driven spending, impulsive purchases when excited, earns through passion",
        incomeStreams = listOf(
            "Passion projects", "Emotional coaching", "Crisis work bonuses",
            "First-to-market ventures", "Courage-based consulting"
        ),
        spendingTendencies = "Impulsive emotional purchases, spends on exciting experiences and independence",
        wealthBuildingTips = listOf(
            "Wait 24 hours before emotional purchases",
            "Channel passion into income",
            "Invest in what excites you (carefully)",
            "Create emergency savings for emotional security"
        ),

        // LEARNING & GROWTH
        learningStyle = "Learns through emotional engagement, needs passion for subject, hands-on emotional processing",
        educationApproach = "Emotionally invested learning, passionate about subjects of interest",
        skillDevelopment = listOf("Emotional intelligence", "Passion channeling", "Courage building", "Quick instinct following"),
        mentalStrengths = listOf("Quick emotional reads", "Instinctive understanding", "Passionate focus", "Emotional courage"),

        // HEALTH & WELLNESS
        healthFocus = listOf("Stomach/digestive stress from emotions", "Head tension", "Adrenal health", "Emotional burnout prevention"),
        wellnessActivities = listOf(
            "High-intensity cardio for emotional release", "Boxing/martial arts", "Passionate dance",
            "Anger release work", "Competitive sports", "Adventure activities"
        ),
        stressManagement = "Physical movement, emotional honesty, passionate outlets, independence time",
        bodyAreas = listOf("Stomach (Moon)", "Head (Aries)", "Digestive system", "Adrenals"),

        // HOBBIES & INTERESTS
        hobbySuggestions = listOf(
            "Passionate hobbies (whatever excites)", "Competitive activities", "Emotional journaling",
            "Bold adventures", "Independent pursuits", "Anger art", "Passionate advocacy"
        ),
        creativeOutlets = listOf("Emotional painting", "Passionate writing", "Bold performance", "Instinctive art"),
        leisureActivities = listOf("Solo adventures", "Passionate projects", "Emotional processing activities", "Bold experiences"),

        // LIFE PATH & PURPOSE
        lifeThemes = listOf("Emotional courage", "Passionate living", "Independent feeling", "Instinctive action"),
        soulPurpose = "To pioneer emotional honesty and courage, lead with passionate feelings",
        karmaLessons = listOf("Emotional patience", "Thinking before reacting", "Emotional empathy", "Gentleness with self"),
        spiritualGifts = listOf("Emotional courage", "Passionate heart", "Instinctive wisdom", "Fearless feeling"),

        // HOME & FAMILY
        homeStyle = "Emotionally honest, allows passionate expression, independent spaces, active energy",
        familyRole = "The emotionally honest one, passionate family member, independent nurturer",
        domesticNeeds = listOf("Space for emotional expression", "Independence", "Passionate atmosphere", "Honest communication"),

        // SOCIAL & COMMUNICATION
        socialStyle = "Emotionally direct, passionate in friendships, honest about feelings",
        communicationStrengths = listOf("Emotional honesty", "Passionate expression", "Direct feeling communication", "Courageous vulnerability"),
        networkingApproach = "Emotionally authentic connections, passionate networking, bold introductions",
        friendshipStyle = "Passionate friendships, emotionally honest, independent but loyal"
    )

    private fun aries2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 2,

        strengths = listOf("Passionate about earning", "Emotionally driven income", "Bold financial instincts", "Independent earner"),
        challenges = listOf("Impulsive spending when emotional", "Financial mood swings", "Impatience with money growth"),
        motivations = listOf("Financial independence", "Passionate earning", "Being first in income ventures"),
        talents = listOf("Quick financial instincts", "Passionate value assessment", "Bold earning moves"),
        coreTraits = listOf("Emotionally invested in money", "Passionate earner", "Bold spender", "Independent financially"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions tied to money and possessions, passionate about values, bold financial moves",

        careerFields = listOf(
            "Sales (high commission)", "Independent trading", "Passionate product creation",
            "Financial crisis consulting", "Bold investment advising", "Entrepreneurial ventures",
            "Commission-based emotional coaching", "Emergency financial planning"
        ),
        businessIdeas = listOf(
            "Passion-driven product line",
            "Bold financial coaching",
            "First-to-market products",
            "Emotional value assessment service",
            "Independent trading platform",
            "Passionate brand building",
            "Crisis financial consulting",
            "Courage-based investment education"
        ),
        workStyle = "Emotionally invested in earnings, passionate about financial work, bold with money",
        idealWorkEnvironment = "Independent earning, commission-based, allows financial boldness",
        leadershipStyle = "Leads with passionate value-building, bold financial decisions",

        loveStyle = "Values passion and independence in relationships, emotionally invested in partner's values",
        romanticNeeds = listOf("Shared financial independence", "Passionate values alignment", "Honest money talks", "Exciting earning together"),
        idealPartnerTraits = listOf("Financially independent", "Passionate earner", "Shares bold values", "Emotionally honest about money"),
        relationshipChallenges = listOf("Arguments about money", "Impulsive joint spending", "Financial independence conflicts"),
        dealbreakers = listOf("Financial dependence expectations", "Passive money approach", "Lack of earning passion"),

        moneyApproach = "Emotionally driven earning and spending, passionate investments, bold financial moves",
        incomeStreams = listOf(
            "Independent business income", "Commission sales", "Passionate products",
            "Bold investments", "First-to-market ventures", "Emotional value creation"
        ),
        spendingTendencies = "Impulsive purchases on passions, bold splurges, emotional shopping",
        wealthBuildingTips = listOf(
            "Create emotional spending rules",
            "Channel passion into earning",
            "Invest in what you're passionate about",
            "Build emergency fund for emotional security",
            "Wait before big emotional purchases"
        ),

        learningStyle = "Learns about money through emotional engagement, passionate financial education",
        educationApproach = "Values education that leads to earning, passionate learning investments",
        skillDevelopment = listOf("Bold negotiation", "Passionate sales", "Emotional value reading", "Quick financial instincts"),
        mentalStrengths = listOf("Quick value assessment", "Instinctive earning moves", "Passionate focus on money"),

        healthFocus = listOf("Emotional eating", "Stress eating when anxious", "Throat/neck tension from money stress"),
        wellnessActivities = listOf(
            "Physical activity for emotional eating prevention", "Passionate cooking",
            "Bold food experiments", "Independent meal prep", "Competitive eating challenges"
        ),
        stressManagement = "Physical movement before emotional eating, passionate hobbies, financial action",
        bodyAreas = listOf("Throat", "Neck", "Stomach (emotions)", "Jaw"),

        hobbySuggestions = listOf(
            "Passionate collecting", "Bold shopping", "Independent crafting for sale",
            "Competitive cooking", "Financial podcasts", "Value hunting", "Passionate gardening"
        ),
        creativeOutlets = listOf("Creating passionate products", "Bold art for sale", "Emotional value expression"),
        leisureActivities = listOf("Shopping for passions", "Financial planning", "Bold experiences", "Independent pursuits"),

        lifeThemes = listOf("Passionate earning", "Financial independence", "Bold value creation", "Emotional security"),
        soulPurpose = "To pioneer passionate earning and bold financial independence",
        karmaLessons = listOf("Financial patience", "Emotional spending control", "Value beyond money", "Sharing resources"),
        spiritualGifts = listOf("Instinctive value sensing", "Passionate earning drive", "Bold financial courage"),

        homeStyle = "Invests emotionally in possessions, passionate decor, bold statement pieces, independent resources",
        familyRole = "Passionate provider, independent earner, emotionally invested in family resources",
        domesticNeeds = listOf("Own financial space", "Passionate possessions", "Bold home investments", "Resource independence"),

        socialStyle = "Passionate about shared values, bold in discussing money, honest about finances",
        communicationStrengths = listOf("Honest money talk", "Passionate value expression", "Bold negotiation"),
        networkingApproach = "Values passionate connections, bold about financial networking, independent value-building",
        friendshipStyle = "Passionate about friends' values, independent financially, honest about money"
    )

    private fun aries3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 3,

        strengths = listOf("Emotionally direct communication", "Passionate speaking", "Quick-thinking", "Bold ideas", "Honest expression"),
        challenges = listOf("Speaking without thinking", "Emotional arguments", "Impatient listening", "Reactive words"),
        motivations = listOf("Passionate communication", "Being first with ideas", "Emotional honesty in speech"),
        talents = listOf("Quick emotional expression", "Passionate teaching", "Bold messaging", "Instinctive communication"),
        coreTraits = listOf("Emotionally direct speaker", "Passionate communicator", "Quick thinker", "Bold with words"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions expressed immediately through words, passionate communication, bold ideas shared quickly",

        careerFields = listOf(
            "Passionate journalism", "Emotional crisis hotline", "Bold public speaking",
            "Sales communication", "Passionate teaching", "Emergency dispatch",
            "Motivational speaking", "Direct communication coaching", "Passionate writing"
        ),
        businessIdeas = listOf(
            "Emotional communication coaching",
            "Passionate content creation",
            "Bold podcasting",
            "Crisis communication consulting",
            "Direct messaging service",
            "Passionate writing courses",
            "Quick-response communication platform",
            "Honest conversation facilitation"
        ),
        workStyle = "Communicates passionately, needs emotional engagement in messaging, bold with ideas",
        idealWorkEnvironment = "Allows passionate expression, values direct communication, fast-paced",
        leadershipStyle = "Leads through passionate communication and emotional directness",

        loveStyle = "Needs passionate communication in love, emotionally direct partner, honest conversations",
        romanticNeeds = listOf("Passionate talks", "Emotional honesty", "Direct communication", "Exciting conversations", "Independent thinking"),
        idealPartnerTraits = listOf("Emotionally articulate", "Passionate communicator", "Honest speaker", "Bold thinker", "Direct"),
        relationshipChallenges = listOf("Heated arguments", "Speaking before thinking", "Impatient communication", "Emotional reactivity in fights"),
        dealbreakers = listOf("Passive-aggressive communication", "Dishonesty", "Boring conversations", "Emotional manipulation through words"),

        moneyApproach = "Earns through passionate communication, impulsive learning investments, bold messaging",
        incomeStreams = listOf(
            "Speaking fees", "Passionate writing", "Communication coaching",
            "Bold content creation", "Teaching income", "Messaging platforms"
        ),
        spendingTendencies = "Impulsive purchases on learning, communication tools, passionate courses",
        wealthBuildingTips = listOf(
            "Monetize passionate communication",
            "Invest in communication skills",
            "Create content about your passions",
            "Build audience through honest expression"
        ),

        learningStyle = "Passionate, hands-on learning, needs emotional engagement with material, learns by doing",
        educationApproach = "Emotionally invested in interesting subjects, passionate student, bold questions",
        skillDevelopment = listOf("Passionate speaking", "Emotional communication", "Quick thinking", "Bold writing", "Direct expression"),
        mentalStrengths = listOf("Quick emotional processing", "Instinctive idea generation", "Passionate focus", "Bold thinking"),

        healthFocus = listOf("Nervous system from emotional reactivity", "Shoulder/arm tension", "Breathing affected by emotions", "Anxiety from overthinking"),
        wellnessActivities = listOf(
            "Passionate journaling", "Talking through emotions", "Physical activity before difficult conversations",
            "Breathing exercises", "Emotional writing", "Bold communication practice"
        ),
        stressManagement = "Emotional expression through words, passionate writing, physical movement, honest conversations",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Passionate blogging", "Emotional podcasting", "Bold public speaking clubs",
            "Writing passionate stories", "Learning exciting topics", "Sibling adventures",
            "Neighborhood activism", "Direct communication practice"
        ),
        creativeOutlets = listOf("Passionate writing", "Emotional speaking", "Bold storytelling", "Honest poetry"),
        leisureActivities = listOf("Passionate reading", "Exciting conversations", "Bold learning", "Emotional expression"),

        lifeThemes = listOf("Passionate communication", "Emotional honesty", "Bold ideas", "Direct expression"),
        soulPurpose = "To pioneer emotional honesty in communication and passionate expression",
        karmaLessons = listOf("Thinking before speaking", "Patient listening", "Gentle communication", "Emotional control in words"),
        spiritualGifts = listOf("Emotional communication power", "Passionate expression", "Honest speaking courage"),

        homeStyle = "Emotionally communicative household, passionate conversations, bold idea exchange, honest family talks",
        familyRole = "Passionate communicator, emotionally honest sibling/relative, bold idea sharer",
        domesticNeeds = listOf("Space for passionate expression", "Honest communication", "Emotional talking time", "Bold conversations"),

        socialStyle = "Passionate in local community, emotionally direct with neighbors, bold communicator",
        communicationStrengths = listOf("Emotional directness", "Passionate speaking", "Honest expression", "Bold messaging", "Quick wit"),
        networkingApproach = "Passionate introductions, emotionally honest networking, bold idea sharing",
        friendshipStyle = "Passionate conversations with friends, emotionally honest, direct communication, exciting talks"
    )

    private fun aries4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 4,

        strengths = listOf("Emotional independence at home", "Passionate family bonds", "Bold about personal needs", "Private courage"),
        challenges = listOf("Family conflicts", "Emotional reactivity at home", "Impatience with family", "Need for independence vs belonging"),
        motivations = listOf("Emotional security through independence", "Passionate home life", "Family leadership"),
        talents = listOf("Creating passionate home", "Emotionally courageous in private", "Bold family advocacy"),
        coreTraits = listOf("Emotionally independent at home", "Passionate about family", "Bold in private", "Needs emotional freedom"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions strongest at home, needs independence in private life, passionate about family and roots",

        careerFields = listOf(
            "Home-based passionate business", "Real estate (bold sales)", "Family crisis counseling",
            "Emotional home design", "Independent home services", "Passionate interior design",
            "Home security/independence", "Family therapy (direct approach)"
        ),
        businessIdeas = listOf(
            "Home-based passion business",
            "Emotional home staging",
            "Bold real estate ventures",
            "Independent home services",
            "Passionate family coaching",
            "Home independence consulting",
            "Emotional security products",
            "Family adventure planning"
        ),
        workStyle = "Works best from home or with emotional independence, passionate about work-life balance",
        idealWorkEnvironment = "Home office, independent space, allows passionate expression, emotional freedom",
        leadershipStyle = "Leads family/team with passion and emotional directness",

        loveStyle = "Needs emotional independence even in committed relationships, passionate about creating home together",
        romanticNeeds = listOf("Independent home space", "Passionate home life", "Emotional freedom", "Bold about needs", "Private adventures"),
        idealPartnerTraits = listOf("Respects emotional independence", "Passionate about home", "Honest about feelings", "Bold", "Family-oriented but independent"),
        relationshipChallenges = listOf("Arguments at home", "Need for space vs togetherness", "Emotional reactivity in private", "Family boundary issues"),
        dealbreakers = listOf("Smothering", "Passive home life", "No private space", "Emotional manipulation at home"),

        moneyApproach = "Earns from home when possible, passionate about property/home investments, bold real estate moves",
        incomeStreams = listOf(
            "Home-based business", "Real estate investments", "Passionate home services",
            "Independent contracting from home", "Family business income"
        ),
        spendingTendencies = "Impulsive home purchases, emotional real estate decisions, passionate home improvements",
        wealthBuildingTips = listOf(
            "Build home-based income",
            "Invest in property (after research)",
            "Create emotional security savings",
            "Channel family passion into wealth"
        ),

        learningStyle = "Learns best at home, emotionally invested in family history, passionate about roots",
        educationApproach = "Home schooling appeal, independent study, emotionally engaged learning",
        skillDevelopment = listOf("Emotional independence", "Passionate home management", "Bold boundary-setting", "Family leadership"),
        mentalStrengths = listOf("Strong emotional foundation", "Instinctive family understanding", "Passionate protection"),

        healthFocus = listOf("Stomach issues from family stress", "Emotional digestive problems", "Chest/breast health", "Stress from home conflicts"),
        wellnessActivities = listOf(
            "Home workouts (passionate)", "Family fitness activities", "Private emotional processing",
            "Bold home yoga", "Independent exercise space", "Passionate cooking for health"
        ),
        stressManagement = "Private time alone, passionate home activities, physical movement at home, emotional journaling",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Passionate home projects", "Family history research", "Bold home improvement",
            "Private creative pursuits", "Independent gardening", "Home-based passions",
            "Family adventure planning", "Emotional genealogy work"
        ),
        creativeOutlets = listOf("Home-based art", "Passionate cooking", "Bold interior design", "Emotional family projects"),
        leisureActivities = listOf("Private passionate pursuits", "Family activities", "Home adventures", "Independent relaxation"),

        lifeThemes = listOf("Emotional independence", "Passionate family", "Bold foundations", "Private courage"),
        soulPurpose = "To create emotionally independent foundation while honoring passionate family bonds",
        karmaLessons = listOf("Family patience", "Emotional gentleness at home", "Balancing independence and belonging", "Softness with loved ones"),
        spiritualGifts = listOf("Emotional courage foundation", "Passionate family protection", "Independent security creation"),

        homeStyle = "Passionate decor, independent spaces, bold colors, emotionally honest atmosphere, allows freedom",
        familyRole = "Emotionally independent family member, passionate about family, bold boundary-setter, private leader",
        domesticNeeds = listOf("Private space", "Emotional independence", "Passionate atmosphere", "Bold honest communication", "Room for feelings"),

        socialStyle = "Private but passionate, selective about who enters inner circle, emotionally protective",
        communicationStrengths = listOf("Honest about family needs", "Passionate family advocacy", "Bold boundary communication"),
        networkingApproach = "Private but bold, passionate about family/home topics, independent but loyal",
        friendshipStyle = "Welcomes close friends to home passionately, emotionally independent, honest about needs"
    )

    private fun aries5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 5,

        strengths = listOf("Passionate creativity", "Emotionally playful", "Bold in romance", "Adventurous with joy", "Spontaneous fun"),
        challenges = listOf("Impulsive in romance", "Emotional risk-taking", "Impatient with creative process", "Drama in love"),
        motivations = listOf("Passionate joy", "Romantic excitement", "Creative boldness", "Adventurous pleasure"),
        talents = listOf("Spontaneous creativity", "Passionate performance", "Bold romance", "Instinctive play"),
        coreTraits = listOf("Emotionally playful", "Passionate lover", "Bold creative", "Adventurous with joy", "Spontaneous"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through passionate creativity and romance, bold expression of joy, spontaneous pleasure",

        careerFields = listOf(
            "Passionate performance", "Bold entertainment", "Creative sports",
            "Children's adventure programs", "Romantic event planning", "Creative coaching",
            "Passionate arts", "Bold speculation/trading", "Adventure recreation"
        ),
        businessIdeas = listOf(
            "Passionate creative studio",
            "Bold performance coaching",
            "Romantic adventure planning",
            "Children's courage programs",
            "Creative risk-taking courses",
            "Passionate art sales",
            "Adventure entertainment",
            "Spontaneous event company"
        ),
        workStyle = "Needs creative passion, playful work environment, emotional investment in projects",
        idealWorkEnvironment = "Creative freedom, allows passionate expression, playful atmosphere, bold projects",
        leadershipStyle = "Leads with creative passion and playful courage, inspires joy",

        loveStyle = "Passionate, impulsive romance, emotionally bold in love, needs excitement and adventure",
        romanticNeeds = listOf("Passionate romance", "Exciting dates", "Emotional boldness", "Creative courtship", "Independent passion", "Spontaneous love"),
        idealPartnerTraits = listOf("Passionate", "Adventurous", "Playful", "Bold", "Spontaneous", "Emotionally honest", "Creative"),
        relationshipChallenges = listOf("Impulsive relationships", "Rushing romance", "Need for constant excitement", "Dramatic emotions", "Impatience"),
        dealbreakers = listOf("Boring romance", "Passive partners", "Lack of passion", "Emotional games", "No adventure"),

        moneyApproach = "Risky emotional investments, passionate creative income, impulsive speculation, bold financial creativity",
        incomeStreams = listOf(
            "Creative passions", "Performance income", "Speculative gains",
            "Passionate teaching children", "Entertainment ventures", "Bold artistic sales"
        ),
        spendingTendencies = "Impulsive spending on fun, romantic splurges, creative materials, adventure experiences",
        wealthBuildingTips = listOf(
            "Channel creative passion into income",
            "Careful with speculative risks",
            "Monetize hobbies you're passionate about",
            "Set limits on impulsive fun spending"
        ),

        learningStyle = "Learns through play and passion, needs creative engagement, competitive learning",
        educationApproach = "Passionate about interesting subjects, playful learning, creative education",
        skillDevelopment = listOf("Passionate creativity", "Bold performance", "Emotional risk-taking", "Spontaneous expression", "Playful courage"),
        mentalStrengths = listOf("Creative instincts", "Passionate focus on joy", "Bold imagination", "Quick creative ideas"),

        healthFocus = listOf("Heart health (emotions + Leo area)", "Back issues from bold activities", "Adrenaline management", "Burnout from too much excitement"),
        wellnessActivities = listOf(
            "Passionate sports", "Competitive fun activities", "Adventure athletics",
            "Creative movement", "Dancing with passion", "Playful workouts", "Bold physical challenges"
        ),
        stressManagement = "Play, creative expression, passionate hobbies, adventure, spontaneous fun, romance",
        bodyAreas = listOf("Heart", "Back", "Spine", "Sides"),

        hobbySuggestions = listOf(
            "Passionate creative projects", "Bold performances", "Adventure sports",
            "Romantic hobbies", "Competitive games", "Spontaneous art",
            "Playful adventures", "Creative risk-taking", "Children's activities"
        ),
        creativeOutlets = listOf("Passionate painting", "Bold performance art", "Spontaneous creativity", "Emotional expression through art"),
        leisureActivities = listOf("Romantic adventures", "Passionate play", "Creative fun", "Bold experiences", "Spontaneous joy"),

        lifeThemes = listOf("Passionate creativity", "Bold romance", "Joyful courage", "Spontaneous pleasure"),
        soulPurpose = "To express joy and creativity with passion and courage, pioneer new forms of pleasure",
        karmaLessons = listOf("Patience in romance", "Sustained creative effort", "Gentleness in play", "Emotional control in passion"),
        spiritualGifts = listOf("Creative courage", "Passionate heart", "Spontaneous joy", "Bold love"),

        homeStyle = "Playful passionate atmosphere, creative bold spaces, allows spontaneous expression, romantic touches",
        familyRole = "Playful passionate family member, fun adventurous with children, creative bold relative",
        domesticNeeds = listOf("Creative space", "Room for passionate play", "Spontaneous atmosphere", "Bold expression allowed"),

        socialStyle = "Passionate in social play, bold at parties, creative social expression, playful connections",
        communicationStrengths = listOf("Passionate storytelling", "Bold creative expression", "Playful communication", "Romantic words"),
        networkingApproach = "Playful passionate networking, creative bold connections, spontaneous social",
        friendshipStyle = "Passionate fun friendships, bold playful bonds, creative adventures together, spontaneous joy"
    )

    private fun aries6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 6,

        strengths = listOf("Passionate work ethic", "Quick emotional service", "Bold health initiatives", "Independent daily routines"),
        challenges = listOf("Burnout from overwork", "Impatient with routines", "Stress-related health issues", "Emotional reactivity at work"),
        motivations = listOf("Passionate service", "Being first in efficiency", "Bold health", "Independent work"),
        talents = listOf("Quick task completion", "Passionate helping", "Bold problem-solving", "Instinctive service"),
        coreTraits = listOf("Emotionally invested in work", "Passionate helper", "Bold with health", "Independent worker"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through daily work and service, passionate routines, bold health approach",

        careerFields = listOf(
            "Emergency medical services", "Passionate personal training", "Crisis management",
            "Bold nutritionist", "Independent health coach", "Fast-paced service work",
            "Emotional wellness coaching", "Veterinary emergency care", "Occupational courage therapy"
        ),
        businessIdeas = listOf(
            "Passionate fitness coaching",
            "Bold health consulting",
            "Emergency wellness services",
            "Independent daily service app",
            "Crisis health response",
            "Passionate meal prep",
            "Quick-service emotional support",
            "Bold routine optimization"
        ),
        workStyle = "Passionate about daily tasks, needs independence in work, bold service approach, quick completion",
        idealWorkEnvironment = "Fast-paced, allows independence, values passionate service, emergency response",
        leadershipStyle = "Leads through passionate work example and bold service",

        loveStyle = "Shows love through passionate acts of service, needs partner who appreciates bold help",
        romanticNeeds = listOf("Appreciation of service", "Passionate daily life together", "Independent routines", "Active partnership", "Health-conscious partner"),
        idealPartnerTraits = listOf("Appreciates service", "Health-conscious", "Independent", "Active", "Emotionally honest at work"),
        relationshipChallenges = listOf("Overworking instead of connecting", "Impatience with partner's routines", "Burnout affecting relationship"),
        dealbreakers = listOf("Laziness", "Taking service for granted", "Unhealthy lifestyle", "Passive daily life"),

        moneyApproach = "Earns through passionate daily work, independent service income, bold health ventures",
        incomeStreams = listOf(
            "Service work passion pay", "Health coaching income", "Independent contracting",
            "Emergency services bonuses", "Passionate helping fees", "Wellness consulting"
        ),
        spendingTendencies = "Impulsive health purchases, passionate wellness spending, emotional stress shopping",
        wealthBuildingTips = listOf(
            "Monetize passionate service skills",
            "Invest in health wisely",
            "Build independent service income",
            "Avoid burnout spending"
        ),

        learningStyle = "Learns through doing daily work, passionate skill-building, hands-on service training",
        educationApproach = "Practical passionate learning, service-oriented education, bold skill development",
        skillDevelopment = listOf("Passionate efficiency", "Bold problem-solving", "Quick service skills", "Emotional wellness", "Independent work mastery"),
        mentalStrengths = listOf("Quick task analysis", "Instinctive service", "Passionate focus on health", "Bold efficiency"),

        healthFocus = listOf("Digestive issues from stress", "Burnout prevention critical", "Adrenal fatigue", "Stress-related illness", "Inflammatory conditions"),
        wellnessActivities = listOf(
            "High-intensity workouts (but balance)", "Passionate fitness routines", "Bold health experiments",
            "Martial arts for discipline", "Competitive wellness", "Independent exercise", "Stress-release activities"
        ),
        stressManagement = "CRITICAL - Physical activity, passionate hobbies outside work, emotional boundaries, rest",
        bodyAreas = listOf("Intestines", "Digestive system", "Stomach", "Nervous system from stress"),

        hobbySuggestions = listOf(
            "Passionate fitness hobbies", "Service volunteering", "Pet care (bold animals)",
            "Health optimization", "Routine adventures", "Efficiency projects",
            "Emotional wellness practices", "Independent skill-building"
        ),
        creativeOutlets = listOf("Service art", "Health blogging", "Passionate cooking", "Wellness content creation"),
        leisureActivities = listOf("Active rest", "Health pursuits", "Service projects", "Passionate self-care", "Bold routine changes"),

        lifeThemes = listOf("Passionate service", "Bold health", "Independent work", "Emotional wellness"),
        soulPurpose = "To serve with passion and courage, pioneer bold health approaches",
        karmaLessons = listOf("Work-life balance", "Patience with routines", "Gentleness with self and others", "Sustainable pace"),
        spiritualGifts = listOf("Healing courage", "Service passion", "Health intuition", "Quick helping instinct"),

        homeStyle = "Efficient passionate home, bold health focus, independent daily routines, active household",
        familyRole = "Passionate daily helper, health-conscious family member, independent routine keeper",
        domesticNeeds = listOf("Efficient home systems", "Health-focused environment", "Independent routine space", "Active lifestyle support"),

        socialStyle = "Passionate helper in community, bold service provider, emotionally honest at work",
        communicationStrengths = listOf("Direct work communication", "Passionate service feedback", "Bold health advocacy"),
        networkingApproach = "Service-based passionate connections, bold professional networking, independent but helpful",
        friendshipStyle = "Shows friendship through service, passionate helping, emotionally honest about needs"
    )

    private fun aries7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 7,

        strengths = listOf("Passionate partnerships", "Emotionally direct with partners", "Bold in relationships", "Attracts exciting partners"),
        challenges = listOf("Attracts aggressive partners", "Partnership conflicts", "Impulsive commitments", "Need for independence vs partnership"),
        motivations = listOf("Passionate partnership", "Exciting relationships", "Independent togetherness", "Emotionally honest bonds"),
        talents = listOf("Passionate relating", "Bold partnership building", "Emotional courage in relationships", "Instinctive partner reading"),
        coreTraits = listOf("Needs passionate partners", "Emotionally bold in relationships", "Independent together", "Honest in partnerships"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through partnerships, attracts passionate bold partners, needs independence in relationship",

        careerFields = listOf(
            "Passionate relationship coaching", "Bold mediation", "Partnership consulting",
            "Marriage counseling (direct approach)", "Business partnership facilitation",
            "Legal advocacy (passionate)", "Couples therapy", "Relationship crisis intervention"
        ),
        businessIdeas = listOf(
            "Passionate partnership coaching",
            "Bold couples retreats",
            "Independent partnership consulting",
            "Relationship courage workshops",
            "Honest mediation services",
            "Passionate wedding planning",
            "Partnership adventure planning",
            "Emotional honesty relationship courses"
        ),
        workStyle = "Works best with passionate partners, needs independent role in partnerships, bold collaborations",
        idealWorkEnvironment = "Partnership-based but allows independence, passionate collaborations, honest relationships",
        leadershipStyle = "Leads through passionate partnerships and emotional honesty in relationships",

        loveStyle = "Passionately seeks exciting committed partnership, emotionally direct, needs both independence and deep bond",
        romanticNeeds = listOf("Passionate committed partner", "Emotional honesty", "Independent space within relationship", "Exciting partnership", "Bold love", "Direct communication"),
        idealPartnerTraits = listOf("Passionate", "Independent", "Emotionally honest", "Bold", "Adventurous", "Direct communicator", "Confident"),
        relationshipChallenges = listOf("Attracting too aggressive partners", "Power struggles", "Need for independence creating conflict", "Impulsive commitments", "Heated arguments"),
        dealbreakers = listOf("Passive partners", "Dishonesty", "Boring relationship", "Smothering", "Lack of passion", "Emotional manipulation"),

        moneyApproach = "Earns through partnerships, passionate collaborations, bold joint ventures, impulsive partnership investments",
        incomeStreams = listOf(
            "Partnership business income", "Relationship coaching", "Bold collaborations",
            "Joint ventures", "Passionate consulting partnerships", "Mediation fees"
        ),
        spendingTendencies = "Impulsive spending with/on partners, passionate joint purchases, emotional relationship spending",
        wealthBuildingTips = listOf(
            "Choose business partners carefully",
            "Create clear financial boundaries in partnerships",
            "Channel relationship passion into income",
            "Wait before impulsive joint purchases"
        ),

        learningStyle = "Learns best with passionate partners/coaches, competitive learning, bold educational partnerships",
        educationApproach = "Partnership-focused learning, passionate mentorship, independent but collaborative study",
        skillDevelopment = listOf("Passionate relating", "Bold communication", "Emotional honesty", "Partnership courage", "Independent collaboration"),
        mentalStrengths = listOf("Quick partner reading", "Instinctive relationship moves", "Passionate partnership focus"),

        healthFocus = listOf("Kidney health (7th house area)", "Lower back issues", "Stress from partnerships", "Bladder sensitivity to emotions"),
        wellnessActivities = listOf(
            "Partner workouts (passionate)", "Competitive couples activities", "Independent exercise (important)",
            "Relationship stress management", "Bold physical activities with partner", "Martial arts with partner"
        ),
        stressManagement = "Honest conversations with partner, independent time, passionate couple activities, physical movement, emotional expression",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder", "Adrenals (stress)"),

        hobbySuggestions = listOf(
            "Passionate partner hobbies", "Couples adventures", "Independent pursuits (necessary)",
            "Relationship workshops", "Competitive activities with partner", "Bold social activities as couple",
            "Honest communication practice", "Partnership projects"
        ),
        creativeOutlets = listOf("Partner art projects", "Relationship journaling", "Passionate couple creativity", "Bold collaborative art"),
        leisureActivities = listOf("Exciting dates", "Passionate couple time", "Independent adventures (balancing)", "Social events with partner"),

        lifeThemes = listOf("Passionate partnership", "Relationship courage", "Independent togetherness", "Emotional honesty in love"),
        soulPurpose = "To create passionate, honest, courageous partnerships while maintaining independence",
        karmaLessons = listOf("Partnership patience", "Compromising without losing self", "Gentle communication", "Choosing partners wisely", "Balancing needs"),
        spiritualGifts = listOf("Relationship courage", "Passionate commitment", "Emotional honesty", "Partnership instincts"),

        homeStyle = "Passionate couple space, allows both togetherness and independence, bold decor together, honest atmosphere",
        familyRole = "Passionate partner, emotionally honest in relationships, independent family member, bold in commitments",
        domesticNeeds = listOf("Partner space plus independent space", "Passionate atmosphere", "Honest communication", "Room for both people"),

        socialStyle = "Social as passionate couple, attracts bold friends, emotionally honest in public partnerships",
        communicationStrengths = listOf("Honest partner communication", "Passionate relating", "Bold relationship talk", "Direct with others"),
        networkingApproach = "Partnership-focused networking, passionate business relationships, bold collaborations",
        friendshipStyle = "Passionate one-on-one friendships, emotionally honest connections, independent but committed"
    )

    private fun aries8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 8,

        strengths = listOf("Emotional courage in crisis", "Passionate transformation", "Bold with taboos", "Deep emotional honesty", "Fearless feeling"),
        challenges = listOf("Emotional intensity", "Power struggles", "Impulsive deep bonds", "Aggressive in intimacy", "Reactive to betrayal"),
        motivations = listOf("Emotional depth and honesty", "Passionate transformation", "Sexual boldness", "Fearless intimacy"),
        talents = listOf("Emotional crisis navigation", "Passionate deep bonding", "Instinctive psychological reading", "Bold transformation"),
        coreTraits = listOf("Emotionally intense", "Passionately deep", "Boldly intimate", "Courageously transformative", "Fearlessly feeling"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions run deep and intense, passionate about transformation, bold with intimacy and taboos",

        careerFields = listOf(
            "Crisis psychology", "Passionate sex therapy", "Emergency trauma counseling",
            "Bold death doula", "Intense financial planning", "Passionate research",
            "Crisis transformation coaching", "Fearless investigation", "Emotional depth work"
        ),
        businessIdeas = listOf(
            "Passionate transformation coaching",
            "Bold crisis intervention services",
            "Emotional depth workshops",
            "Fearless intimacy coaching",
            "Passionate estate planning",
            "Crisis investment consulting",
            "Deep emotional healing retreats",
            "Taboo-breaking therapy practice"
        ),
        workStyle = "Emotionally intense work, passionate about deep transformation, bold with difficult topics",
        idealWorkEnvironment = "Allows emotional depth, crisis work, transformation-focused, fearless culture, intense but honest",
        leadershipStyle = "Leads through emotional courage and passionate transformation, fearless with deep issues",

        loveStyle = "Intensely passionate intimacy, emotionally fearless, needs deep bold connection, sexually direct",
        romanticNeeds = listOf("Deep emotional honesty", "Passionate sexuality", "Fearless intimacy", "Transformative bond", "Emotional intensity", "Bold vulnerability"),
        idealPartnerTraits = listOf("Emotionally courageous", "Sexually passionate", "Psychologically deep", "Fearlessly honest", "Transformative", "Intense"),
        relationshipChallenges = listOf("Too intense too fast", "Power struggles", "Possessiveness", "Emotional extremes", "Sexual aggression", "Jealousy"),
        dealbreakers = listOf("Emotional superficiality", "Sexual dishonesty", "Betrayal", "Lack of depth", "Passive intimacy", "Hiding"),

        moneyApproach = "Passionate about shared resources, impulsive with joint finances, bold investments, emotional money power",
        incomeStreams = listOf(
            "Inheritance (possible)", "Passionate investment gains", "Crisis work income",
            "Deep transformation coaching fees", "Bold financial management", "Intense research grants"
        ),
        spendingTendencies = "Impulsive deep purchases, emotional power spending, passionate transformation investments",
        wealthBuildingTips = listOf(
            "Channel emotional intensity into income",
            "Research before passionate investments",
            "Build crisis management skills (valuable)",
            "Careful with impulsive joint finances",
            "Use emotional courage for financial boldness (wisely)"
        ),

        learningStyle = "Learns through emotional intensity, passionate deep study, fearless research, transformative education",
        educationApproach = "Deeply invested emotionally in subjects, passionate about psychology/taboos, bold learning",
        skillDevelopment = listOf("Emotional depth mastery", "Passionate transformation", "Crisis courage", "Fearless intimacy", "Psychological boldness"),
        mentalStrengths = listOf("Deep emotional understanding", "Instinctive psychological reading", "Passionate focus on mysteries", "Fearless analysis"),

        healthFocus = listOf("Reproductive/sexual health", "Eliminative system", "Emotional stress manifesting physically", "Adrenal burnout from intensity"),
        wellnessActivities = listOf(
            "Intense passionate workouts", "Transformative yoga", "Bold physical challenges",
            "Sexual health practices", "Emotional release work", "Deep breathing exercises",
            "Powerful martial arts", "Intense meditation"
        ),
        stressManagement = "CRITICAL - Deep emotional processing, passionate physical release, transformation work, therapy, honest expression",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder", "Sexual organs"),

        hobbySuggestions = listOf(
            "Passionate psychology study", "Fearless research", "Occult/taboo exploration",
            "Deep transformation work", "Intense physical pursuits", "Sexual education",
            "Crisis volunteering", "Emotional depth practices", "Power dynamics study"
        ),
        creativeOutlets = listOf("Intense emotional art", "Passionate dark creativity", "Transformative expression", "Fearless taboo art"),
        leisureActivities = listOf("Deep emotional processing", "Passionate intimacy", "Transformation practices", "Fearless exploration"),

        lifeThemes = listOf("Emotional transformation", "Passionate depth", "Fearless intimacy", "Courageous crisis navigation"),
        soulPurpose = "To fearlessly transform through emotional intensity and passionate depth",
        karmaLessons = listOf("Healthy intensity levels", "Trust without control", "Gentle power", "Emotional balance", "Patience with transformation"),
        spiritualGifts = listOf("Emotional depth courage", "Passionate transformation power", "Fearless intimacy", "Crisis wisdom"),

        homeStyle = "Intensely private space, passionate deep atmosphere, allows transformation, fearless honesty, powerful energy",
        familyRole = "Emotionally intense family member, passionate about family secrets/depth, transformative presence, fearless truth-teller",
        domesticNeeds = listOf("Deep privacy", "Emotional safety for intensity", "Transformative space", "Fearless honesty allowed", "Powerful personal area"),

        socialStyle = "Selectively deep socially, passionate intense connections, fearless with taboos in trusted circles",
        communicationStrengths = listOf("Fearless emotional honesty", "Passionate deep talk", "Bold taboo discussion", "Intense vulnerability"),
        networkingApproach = "Deep intense networking, passionate powerful connections, fearless professional intimacy",
        friendshipStyle = "Intensely loyal passionate friendships, emotionally fearless, deep bonds, transformative relationships"
    )

    private fun aries9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 9,

        strengths = listOf("Passionate beliefs", "Emotional courage in exploration", "Bold philosophy", "Adventurous learner", "Fearless faith"),
        challenges = listOf("Impulsive travel", "Aggressive about beliefs", "Impatient with philosophy", "Emotionally reactive to different views"),
        motivations = listOf("Passionate truth-seeking", "Bold adventures", "Independent beliefs", "Exciting exploration"),
        talents = listOf("Fearless exploration", "Passionate teaching", "Bold idea-sharing", "Instinctive philosophy"),
        coreTraits = listOf("Emotionally adventurous", "Passionate believer", "Bold explorer", "Independent thinker", "Fearless seeker"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions through adventure and beliefs, passionate about exploration, bold philosophy",

        careerFields = listOf(
            "Passionate adventure guide", "Bold motivational speaking", "Travel crisis management",
            "Passionate philosophy teaching", "Independent publishing", "Fearless cultural exchange",
            "Adventure therapy", "Bold higher education", "Passionate missionary work"
        ),
        businessIdeas = listOf(
            "Passionate adventure travel company",
            "Bold philosophy courses",
            "Fearless cultural tours",
            "Independent publishing ventures",
            "Passionate belief-based coaching",
            "Adventure education programs",
            "Bold international business",
            "Emotional courage retreats abroad"
        ),
        workStyle = "Needs adventurous passionate work, independent thinking valued, bold idea-sharing, exploratory",
        idealWorkEnvironment = "International, allows travel, values bold ideas, passionate truth-seeking, independent",
        leadershipStyle = "Leads through passionate vision and fearless exploration, inspires bold thinking",

        loveStyle = "Needs adventurous passionate partner, shared bold beliefs, exciting exploration together",
        romanticNeeds = listOf("Adventurous partner", "Shared passionate beliefs", "Travel together", "Bold philosophy alignment", "Independent thinking", "Exciting exploration"),
        idealPartnerTraits = listOf("Adventurous", "Passionate believer", "Open-minded but strong", "Culturally curious", "Fearless explorer", "Independent thinker"),
        relationshipChallenges = listOf("Impulsive travel disrupting relationship", "Arguments about beliefs", "Too much independence", "Restlessness"),
        dealbreakers = listOf("Closed-mindedness", "Lack of adventure", "Passive beliefs", "No curiosity", "Fear of exploration"),

        moneyApproach = "Earns through passionate teaching/travel, impulsive spending on adventures, bold international ventures",
        incomeStreams = listOf(
            "Teaching passionate subjects", "Adventure guiding income", "Publishing fees",
            "International business", "Speaking fees", "Cultural consulting", "Travel blogging"
        ),
        spendingTendencies = "Impulsive travel spending, passionate education investments, emotional adventure purchases",
        wealthBuildingTips = listOf(
            "Monetize adventure passion",
            "Publish bold ideas",
            "Create adventure-based income",
            "Budget for exploration",
            "International income streams"
        ),

        learningStyle = "Passionate about big ideas, learns through adventure, bold higher education, independent study",
        educationApproach = "Emotionally invested in beliefs, passionate student of life, adventurous learning, fearless questioning",
        skillDevelopment = listOf("Passionate teaching", "Bold public speaking", "Cultural courage", "Fearless idea-sharing", "Adventure navigation"),
        mentalStrengths = listOf("Big-picture passionate thinking", "Instinctive philosophy", "Fearless questioning", "Bold vision"),

        healthFocus = listOf("Hip/thigh health from adventures", "Liver health", "Travel-related health", "Restlessness affecting body"),
        wellnessActivities = listOf(
            "Adventurous physical activities", "Passionate hiking", "International sports",
            "Bold outdoor pursuits", "Travel fitness", "Philosophical movement practices", "Horseback riding"
        ),
        stressManagement = "Travel, adventure, passionate learning, bold exploration, philosophical study, independent time",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Passionate travel", "Bold adventure sports", "Philosophy study",
            "Cultural exploration", "Independent learning", "Publishing/blogging",
            "Spiritual seeking", "International connections", "Fearless questioning"
        ),
        creativeOutlets = listOf("Travel writing", "Passionate philosophy expression", "Adventure photography", "Bold cultural art"),
        leisureActivities = listOf("Adventurous travel", "Passionate reading", "Bold exploration", "Independent journeys"),

        lifeThemes = listOf("Passionate exploration", "Bold beliefs", "Fearless adventure", "Independent truth-seeking"),
        soulPurpose = "To explore the world with passion and share bold truths fearlessly",
        karmaLessons = listOf("Patience with different beliefs", "Gentle teaching", "Sustainable adventure", "Open-minded passion"),
        spiritualGifts = listOf("Adventurous spirit", "Passionate faith", "Fearless seeking", "Bold truth expression"),

        homeStyle = "Globally inspired passionate decor, allows adventurous energy, independent space, cultural bold touches",
        familyRole = "Adventurous family member, passionate teacher, bold belief-sharer, independent explorer",
        domesticNeeds = listOf("Space for travel prep", "Cultural passionate items", "Independent study area", "Adventure planning room"),

        socialStyle = "Passionate about diverse cultures, bold social explorer, emotionally honest about beliefs",
        communicationStrengths = listOf("Passionate teaching", "Bold idea-sharing", "Fearless belief expression", "Adventurous storytelling"),
        networkingApproach = "International passionate networking, bold idea exchange, adventurous connections",
        friendshipStyle = "Adventurous friendships, passionate belief-sharing, culturally curious, fearless exploration together"
    )

    private fun aries10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 10,

        strengths = listOf("Passionate career drive", "Emotionally bold public presence", "Independent professional", "Fearless leadership", "Quick career moves"),
        challenges = listOf("Career impulsivity", "Public emotional reactions", "Conflicts with authority", "Burnout from career passion", "Impatient with career growth"),
        motivations = listOf("Passionate public success", "Emotional career fulfillment", "Independent professional achievement", "Being first in field"),
        talents = listOf("Fearless career moves", "Passionate leadership", "Instinctive professional decisions", "Bold public presence"),
        coreTraits = listOf("Emotionally invested in career", "Passionate professional", "Bold leader", "Independent achiever", "Publicly courageous"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Emotions through career and public life, passionate professional presence, bold leadership identity",

        careerFields = listOf(
            "CEO/passionate executive", "Crisis leadership", "Emergency services chief",
            "Bold entrepreneur", "Passionate public speaker", "Independent business owner",
            "Athletic director", "Fearless politician", "Military leadership", "Pioneering professional"
        ),
        businessIdeas = listOf(
            "Passionate startup (first in field)",
            "Bold leadership consulting",
            "Crisis management company",
            "Independent coaching empire",
            "Fearless public speaking business",
            "Passionate career coaching",
            "Emergency response services",
            "Pioneering professional practice"
        ),
        workStyle = "Emotionally driven career passion, independent professional, bold with career moves, fast-paced leadership",
        idealWorkEnvironment = "Leadership role, public visibility, allows independence, crisis-ready, passionate culture, pioneering",
        leadershipStyle = "Passionate emotional leadership, fearless public presence, independent but inspiring, bold decisions",

        loveStyle = "Career often priority, needs partner who respects professional passion, emotionally invested in work-life balance",
        romanticNeeds = listOf("Respect for career passion", "Independent partner", "Support for bold moves", "Understanding of work devotion", "Shared ambition"),
        idealPartnerTraits = listOf("Career-supportive", "Independent", "Ambitious", "Emotionally mature", "Respects leadership", "Patient"),
        relationshipChallenges = listOf("Career consuming emotional energy", "Public life affecting privacy", "Workaholism", "Impatient with home needs"),
        dealbreakers = listOf("Career sabotage", "Jealousy of success", "Lack of ambition", "Demanding too much time", "Not respecting work passion"),

        moneyApproach = "Earns through passionate leadership and public work, bold career investments, impulsive professional spending",
        incomeStreams = listOf(
            "Executive passionate salary", "Business ownership income", "Leadership fees",
            "Public speaking income", "Consulting fees", "Board positions", "Crisis management pay"
        ),
        spendingTendencies = "Impulsive career-image spending, passionate professional development, emotional status purchases",
        wealthBuildingTips = listOf(
            "Leverage passionate leadership",
            "Build personal professional brand",
            "Start bold business ventures",
            "Invest career earnings wisely",
            "Negotiate aggressively but smartly"
        ),

        learningStyle = "Passionate professional development, bold executive education, independent leadership learning",
        educationApproach = "Emotionally invested in career-advancing education, passionate about leadership topics",
        skillDevelopment = listOf("Passionate executive presence", "Fearless public speaking", "Bold decision-making", "Crisis leadership", "Independent management"),
        mentalStrengths = listOf("Quick professional instincts", "Passionate career focus", "Bold strategic thinking", "Crisis clarity"),

        healthFocus = listOf("Knee health (10th house)", "Career stress affecting body", "Burnout prevention CRITICAL", "Skin issues from stress", "Bone health"),
        wellnessActivities = listOf(
            "Executive passionate fitness", "Leadership wellness retreats", "Competitive professional sports",
            "Bold physical challenges", "Career-break adventures", "Stress-release workouts", "Independent exercise"
        ),
        stressManagement = "CRITICAL - Work-life boundaries, passionate hobbies outside work, physical activity, emotional processing, vacation",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Teeth", "Joints"),

        hobbySuggestions = listOf(
            "Passionate non-work hobbies (important)", "Leadership development", "Public speaking practice",
            "Professional networking", "Bold adventures", "Career-break travel", "Independent pursuits",
            "Industry pioneering projects"
        ),
        creativeOutlets = listOf("Passionate industry innovation", "Public thought leadership", "Bold professional writing", "Career storytelling"),
        leisureActivities = listOf("Professional passionate events", "Career-related adventures", "Leadership retreats", "Independent relaxation (needed)"),

        lifeThemes = listOf("Passionate professional achievement", "Bold public leadership", "Independent career", "Emotional legacy"),
        soulPurpose = "To lead with passion and emotional courage in public life, pioneer in chosen field",
        karmaLessons = listOf("Work-life balance", "Patience with career growth", "Gentle leadership", "Emotional control publicly", "Rest"),
        spiritualGifts = listOf("Passionate leadership spirit", "Public emotional courage", "Professional instincts", "Fearless ambition"),

        homeStyle = "Professional passionate retreat, allows career work, bold status touches, independent space, career-supportive",
        familyRole = "Passionate provider, emotionally invested in family success, bold family leader, independent achiever",
        domesticNeeds = listOf("Home office space", "Professional image support", "Independent work area", "Emotional rest space"),

        socialStyle = "Passionate professional networking, bold public presence, emotionally honest in career circles",
        communicationStrengths = listOf("Passionate executive communication", "Bold public speaking", "Fearless leadership voice", "Emotional authority"),
        networkingApproach = "Passionate professional connections, bold industry networking, independent but collaborative",
        friendshipStyle = "Professional passionate friendships, respects fellow achievers, emotionally honest, independent"
    )

    private fun aries11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 11,

        strengths = listOf("Passionate friendships", "Bold about goals", "Independent in groups", "Emotionally honest socially", "Fearless community building"),
        challenges = listOf("Impulsive friendships", "Arguments in groups", "Too independent for teamwork", "Emotional reactions in community"),
        motivations = listOf("Passionate community impact", "Bold goal achievement", "Independent social change", "Exciting friendships"),
        talents = listOf("Passionate group leadership", "Fearless social advocacy", "Instinctive friend-making", "Bold vision-sharing"),
        coreTraits = listOf("Emotionally invested in friendships", "Passionate about causes", "Bold in groups", "Independent community member"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotions through friendships and causes, passionate about goals, bold community presence",

        careerFields = listOf(
            "Passionate community organizing", "Bold social activism", "Group fitness coaching",
            "Fearless networking facilitation", "Independent team leadership", "Passionate cause advocacy",
            "Social movement leadership", "Bold nonprofit work", "Community crisis response"
        ),
        businessIdeas = listOf(
            "Passionate community platform",
            "Bold social change organization",
            "Independent networking group",
            "Fearless activism business",
            "Passionate friend-matching service",
            "Group adventure company",
            "Bold cause-based business",
            "Community fitness ventures"
        ),
        workStyle = "Passionate team player (when aligned), independent in groups, bold with shared goals",
        idealWorkEnvironment = "Collaborative but allows independence, passionate mission, bold team, community-focused",
        leadershipStyle = "Leads groups with passion and emotional courage, inspires collective bold action",

        loveStyle = "Needs partner who's also passionate friend, values shared social circles and causes",
        romanticNeeds = listOf("Friendship foundation", "Shared passionate causes", "Independent social lives", "Bold shared goals", "Exciting friend group"),
        idealPartnerTraits = listOf("Great friend first", "Passionate about causes", "Socially independent", "Bold vision", "Community-minded"),
        relationshipChallenges = listOf("Too much time with friends", "Impulsive social plans", "Arguments about causes", "Independence needs"),
        dealbreakers = listOf("Isolating behavior", "No causes/passions", "Boring friend group", "Passive about goals", "Jealousy of friendships"),

        moneyApproach = "Earns through passionate community work, crowdfunding, bold group ventures, impulsive friend investments",
        incomeStreams = listOf(
            "Community-based income", "Passionate networking fees", "Group coaching income",
            "Crowdfunding for causes", "Social business ventures", "Activism compensation"
        ),
        spendingTendencies = "Impulsive spending on friends, passionate cause donations, emotional group purchases",
        wealthBuildingTips = listOf(
            "Monetize passionate community skills",
            "Build network-based income",
            "Careful with friend business ventures",
            "Channel activism into income",
            "Set boundaries on cause spending"
        ),

        learningStyle = "Passionate group learning, bold idea-sharing, independent study with passionate peers",
        educationApproach = "Emotionally invested in future-building education, passionate about social topics",
        skillDevelopment = listOf("Passionate networking", "Bold community organizing", "Fearless public advocacy", "Group leadership", "Independent teamwork"),
        mentalStrengths = listOf("Quick social instincts", "Passionate goal focus", "Bold vision creation", "Instinctive friend-reading"),

        healthFocus = listOf("Ankle/calf health", "Circulatory system", "Varicose veins", "Social stress affecting body"),
        wellnessActivities = listOf(
            "Group passionate fitness", "Team sports", "Community workouts",
            "Social athletic events", "Bold group challenges", "Friend adventure activities", "Competitive team activities"
        ),
        stressManagement = "Time with passionate friends, group activities, independent social time, cause work, physical movement",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "Passionate group hobbies", "Social activism", "Friend adventures",
            "Community sports", "Bold networking events", "Cause volunteering",
            "Group learning", "Independent social pursuits", "Team competitions"
        ),
        creativeOutlets = listOf("Community passionate art", "Group creative projects", "Social change art", "Bold collaborative creativity"),
        leisureActivities = listOf("Friend group activities", "Passionate cause events", "Social adventures", "Independent group time"),

        lifeThemes = listOf("Passionate community", "Bold friendships", "Fearless goal pursuit", "Independent social change"),
        soulPurpose = "To create passionate community and fearlessly pursue bold collective goals",
        karmaLessons = listOf("Patience with groups", "Gentle activism", "Balancing independence and teamwork", "Listening to friends"),
        spiritualGifts = listOf("Community passion", "Friendship courage", "Social instincts", "Bold vision"),

        homeStyle = "Welcoming to passionate friends, bold group-friendly space, allows social independence, community-oriented",
        familyRole = "Passionate social connector, bold community builder, independent friend-bringer, emotionally honest",
        domesticNeeds = listOf("Space for friends", "Independent social area", "Group-friendly environment", "Passionate atmosphere"),

        socialStyle = "Passionate group member, bold social presence, emotionally honest with friends, independent networker",
        communicationStrengths = listOf("Passionate friend communication", "Bold group speaking", "Fearless cause advocacy", "Honest social expression"),
        networkingApproach = "Passionate bold networking, independent connections, fearless community building",
        friendshipStyle = "PASSIONATE intense friendships, emotionally honest, independent loyalty, bold friend advocacy"
    )

    private fun aries12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aries",
        houseNumber = 12,

        strengths = listOf("Hidden emotional courage", "Passionate spirituality", "Fearless unconscious processing", "Bold inner work", "Independent healing"),
        challenges = listOf("Repressed anger", "Hidden emotional reactivity", "Unconscious aggression", "Secret fears", "Isolated emotions"),
        motivations = listOf("Inner emotional courage", "Passionate spiritual seeking", "Unconscious independence", "Hidden boldness"),
        talents = listOf("Deep emotional courage", "Passionate meditation", "Fearless shadow work", "Instinctive healing"),
        coreTraits = listOf("Hidden passion", "Unconscious warrior", "Secretly bold", "Spiritually courageous", "Privately intense"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions hidden but intense, passionate inner life, bold unconscious drives, fearless spiritually",

        careerFields = listOf(
            "Passionate spiritual counseling", "Hospital/hospice emotional work", "Prison/retreat bold therapy",
            "Behind-scenes crisis management", "Unconscious trauma therapy", "Fearless addiction counseling",
            "Spiritual warrior teaching", "Isolated passionate research", "Hidden service work"
        ),
        businessIdeas = listOf(
            "Passionate retreat center",
            "Bold shadow work coaching",
            "Unconscious healing services",
            "Spiritual courage workshops",
            "Hidden emotional healing practice",
            "Fearless addiction recovery",
            "Solitary passionate creation",
            "Behind-scenes crisis support"
        ),
        workStyle = "Works best alone or behind scenes, passionate hidden service, emotionally independent work",
        idealWorkEnvironment = "Solitary, allows emotional independence, spiritual/healing focus, hidden passionate impact",
        leadershipStyle = "Leads quietly with passionate example, fearless behind-scenes courage",

        loveStyle = "Hidden passionate depths, secretly intense, needs alone time, fearless vulnerability in private",
        romanticNeeds = listOf("Understanding of solitude needs", "Respect for hidden emotions", "Spiritual connection", "Private passion", "Emotional independence"),
        idealPartnerTraits = listOf("Spiritually aware", "Respects alone time", "Emotionally deep", "Patient with hidden feelings", "Independent"),
        relationshipChallenges = listOf("Hidden resentments", "Repressed anger surfacing", "Too much isolation", "Unconscious patterns", "Fear of vulnerability"),
        dealbreakers = listOf("Invading privacy", "Spiritual closed-mindedness", "Demanding constant togetherness", "Shaming emotions", "Superficiality"),

        moneyApproach = "Hidden passionate earning, behind-scenes income, impulsive secret spending, spiritual money views",
        incomeStreams = listOf(
            "Healing work income", "Retreat facilitation", "Behind-scenes passionate consulting",
            "Spiritual coaching fees", "Hidden creative work", "Isolated service income"
        ),
        spendingTendencies = "Secret impulsive purchases, passionate spiritual spending, hidden emotional shopping",
        wealthBuildingTips = listOf(
            "Monetize hidden passionate talents",
            "Build solitary income streams",
            "Address unconscious money patterns",
            "Spiritual but practical finances",
            "Behind-scenes valuable skills"
        ),

        learningStyle = "Solitary passionate learning, unconscious absorption, spiritual studies, hidden deep education",
        educationApproach = "Emotionally invested in spiritual/psychological topics, passionate private study",
        skillDevelopment = listOf("Shadow work mastery", "Passionate meditation", "Unconscious pattern recognition", "Fearless inner exploration", "Spiritual courage"),
        mentalStrengths = listOf("Deep unconscious instincts", "Passionate spiritual focus", "Hidden emotional intelligence", "Fearless inner vision"),

        healthFocus = listOf("Feet health", "Lymphatic system", "Immune system affected by repressed emotions", "Hidden health issues", "Psychosomatic conditions from anger"),
        wellnessActivities = listOf(
            "Solitary passionate exercise", "Yoga/meditation", "Swimming", "Spiritual movement",
            "Hidden emotional release work", "Private intense workouts", "Healing modalities", "Barefoot activities"
        ),
        stressManagement = "CRITICAL - Alone time, passionate meditation, shadow work, emotional release in private, spiritual practices, therapy",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Pineal gland"),

        hobbySuggestions = listOf(
            "Passionate meditation", "Solitary spiritual pursuits", "Hidden creative projects",
            "Shadow work practice", "Private emotional journaling", "Retreat participation",
            "Alone time adventures", "Unconscious exploration", "Spiritual warrior training"
        ),
        creativeOutlets = listOf("Private passionate art", "Spiritual expression", "Hidden emotional creativity", "Unconscious channeling"),
        leisureActivities = listOf("Solitary retreats", "Passionate meditation", "Spiritual seeking", "Private emotional time", "Hidden healing"),

        lifeThemes = listOf("Hidden courage", "Spiritual passion", "Unconscious warrior", "Fearless healing"),
        soulPurpose = "To heal unconscious anger and become spiritual warrior through fearless inner work",
        karmaLessons = listOf("Releasing repressed anger safely", "Balancing solitude and connection", "Conscious emotion expression", "Gentleness with self", "Healthy boundaries"),
        spiritualGifts = listOf("Spiritual courage", "Unconscious healing power", "Passionate compassion", "Fearless inner vision"),

        homeStyle = "Private passionate sanctuary, allows solitude, spiritual atmosphere, hidden emotional safety, independent retreat",
        familyRole = "Quietly passionate family member, hidden helper, private emotional processor, spiritual guide behind-scenes",
        domesticNeeds = listOf("Solitary space", "Spiritual environment", "Hidden emotional safety", "Independent retreat area", "Privacy"),

        socialStyle = "Privately passionate, selectively social, hidden depths, spiritually connected but independent",
        communicationStrengths = listOf("Deep emotional honesty (in private)", "Passionate spiritual discussion", "Fearless vulnerability (with trusted)"),
        networkingApproach = "Behind-scenes passionate connections, spiritual networking, independent but compassionate",
        friendshipStyle = "Few deep passionate friendships, hidden loyalty, spiritually connected, private emotional sharing"
    )
}
