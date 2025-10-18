package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Virgo Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Virgo: Mutable Earth - Analytical, practical, perfectionist, service-oriented, detailed
 *
 * Moon in Virgo = Emotional need for order, analytical processing of feelings, service through care
 */
object MoonInVirgoAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> virgo1stHouse()
            2 -> virgo2ndHouse()
            3 -> virgo3rdHouse()
            4 -> virgo4thHouse()
            5 -> virgo5thHouse()
            6 -> virgo6thHouse()
            7 -> virgo7thHouse()
            8 -> virgo8thHouse()
            9 -> virgo9thHouse()
            10 -> virgo10thHouse()
            11 -> virgo11thHouse()
            12 -> virgo12thHouse()
            else -> null
        }
    }

    private fun virgo1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 1,

        strengths = listOf("Analytical emotional intelligence", "Practical self-care", "Detail-oriented", "Service-minded", "Health-conscious"),
        challenges = listOf("Self-criticism", "Emotional perfectionism", "Worry and anxiety", "Over-analyzing feelings"),
        motivations = listOf("Self-improvement", "Being useful", "Emotional efficiency", "Health and wellness"),
        talents = listOf("Problem-solving emotions", "Practical nurturing", "Health awareness", "Analytical intelligence"),
        coreTraits = listOf("Helpful", "Analytical", "Modest", "Detail-focused", "Service-oriented"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions expressed through service and practical help, analytical about feelings, modest presentation",

        // CAREER & BUSINESS
        careerFields = listOf(
            "Healthcare", "Nutrition", "Wellness coaching", "Quality control",
            "Editing", "Analysis", "Administrative work", "Holistic health",
            "Veterinary services", "Research", "Personal organizing", "Health writing"
        ),
        businessIdeas = listOf(
            "Health and wellness coaching",
            "Nutritional consulting",
            "Professional organizing service",
            "Quality assurance consulting",
            "Holistic health practice",
            "Meal prep service",
            "Health content creation",
            "Detailed analysis services"
        ),
        workStyle = "Detail-oriented, needs organized environment, helpful to others, practical approach",
        idealWorkEnvironment = "Clean, organized, health-conscious, allows for improvement, service-focused",
        leadershipStyle = "Leads by example through service and practical solutions, humble authority",

        // LOVE & RELATIONSHIPS
        loveStyle = "Shows love through acts of service, practical help, wants to improve partner's life",
        romanticNeeds = listOf("Appreciation for service", "Cleanliness", "Health-conscious partner", "Emotional stability", "Practical support"),
        idealPartnerTraits = listOf("Clean", "Health-aware", "Appreciative", "Stable", "Detail-oriented", "Improvement-minded"),
        relationshipChallenges = listOf("Being overly critical", "Perfectionism in love", "Worry about partner", "Difficulty relaxing"),
        dealbreakers = listOf("Sloppiness", "Unhealthy lifestyle", "Taking service for granted", "Chaos", "Lack of self-care"),

        // MONEY & FINANCES
        moneyApproach = "Practical and detailed with finances, earns through service, careful budgeting",
        incomeStreams = listOf(
            "Service work income", "Health-related earnings", "Consulting fees",
            "Quality work pay", "Analysis income", "Helping professions"
        ),
        spendingTendencies = "Careful spending, invests in health and quality items, practical purchases",
        wealthBuildingTips = listOf(
            "Monetize service skills",
            "Build health-based income",
            "Create systems for saving",
            "Invest in quality over quantity"
        ),

        // LEARNING & GROWTH
        learningStyle = "Detail-focused learner, practical application, needs organized information, skill-building",
        educationApproach = "Thorough student, practical subjects, health and wellness focus, skill mastery",
        skillDevelopment = listOf("Analytical skills", "Health knowledge", "Organization mastery", "Service excellence", "Quality focus"),
        mentalStrengths = listOf("Critical thinking", "Detail awareness", "Practical analysis", "Problem-solving"),

        // HEALTH & WELLNESS
        healthFocus = listOf("Digestive system CRITICAL", "Intestinal health", "Anxiety management", "Nervous stomach", "Food sensitivities"),
        wellnessActivities = listOf(
            "Yoga", "Walking", "Pilates", "Clean eating", "Meal prep",
            "Hiking", "Gentle exercise", "Wellness routines", "Mind-body practices"
        ),
        stressManagement = "Routines, organization, service to others, clean environment, healthy habits, nature walks",
        bodyAreas = listOf("Intestines", "Digestive system", "Pancreas", "Solar plexus"),

        // HOBBIES & INTERESTS
        hobbySuggestions = listOf(
            "Gardening", "Meal planning", "Organizing", "Health research",
            "Crafting", "Volunteering", "Nature walks", "Wellness practices"
        ),
        creativeOutlets = listOf("Detailed crafts", "Health blogging", "Organizing content", "Practical writing"),
        leisureActivities = listOf("Nature time", "Clean and organize", "Health activities", "Skill-building"),

        // LIFE PATH & PURPOSE
        lifeThemes = listOf("Service", "Self-improvement", "Health and wellness", "Practical care"),
        soulPurpose = "To serve others through practical help and promote health and wellness",
        karmaLessons = listOf("Self-acceptance", "Letting go of perfectionism", "Receiving help", "Relaxing standards"),
        spiritualGifts = listOf("Healing through service", "Practical wisdom", "Health intuition", "Discernment"),

        // HOME & FAMILY
        homeStyle = "Clean, organized, minimalist, health-focused, functional, efficient",
        familyRole = "The helper, health advocate, organizer, practical supporter",
        domesticNeeds = listOf("Cleanliness", "Organization", "Healthy environment", "Functional spaces", "Natural elements"),

        // SOCIAL & COMMUNICATION
        socialStyle = "Helpful, modest, observant, selective about socializing",
        communicationStrengths = listOf("Precise language", "Constructive feedback", "Detail communication", "Practical advice"),
        networkingApproach = "Service-based connections, helpful networking, practical relationships",
        friendshipStyle = "Shows friendship through help and service, loyal, practical support"
    )

    private fun virgo2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 2,

        strengths = listOf("Detailed financial planning", "Practical earning", "Quality value focus", "Analytical budgeting"),
        challenges = listOf("Worry about money", "Perfectionism with finances", "Over-analyzing purchases", "Difficulty spending"),
        motivations = listOf("Financial security through service", "Practical wealth", "Quality possessions", "Organized finances"),
        talents = listOf("Budget analysis", "Quality assessment", "Practical earning", "Detail financial management"),
        coreTraits = listOf("Financially careful", "Quality-focused", "Practical earner", "Organized with money"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions tied to financial order and practical security, analytical about money",

        careerFields = listOf(
            "Financial analysis", "Accounting", "Quality control", "Auditing",
            "Nutritionist", "Health product sales", "Service-based income",
            "Consulting", "Budget planning", "Resource management"
        ),
        businessIdeas = listOf(
            "Financial planning service",
            "Budget consulting",
            "Quality product business",
            "Health product sales",
            "Organizing services",
            "Analysis consulting",
            "Meal prep business",
            "Efficiency coaching"
        ),
        workStyle = "Earns through detailed service, practical value creation, quality work",
        idealWorkEnvironment = "Organized earning environment, quality-focused, practical income sources",
        leadershipStyle = "Leads through practical financial wisdom and detailed value creation",

        loveStyle = "Values practical financial partnership, shows love through financial help, quality over luxury",
        romanticNeeds = listOf("Financial responsibility", "Practical values", "Quality time", "Shared health values", "Organized finances"),
        idealPartnerTraits = listOf("Financially responsible", "Quality-minded", "Practical", "Health-conscious", "Detail-oriented"),
        relationshipChallenges = listOf("Worrying about shared finances", "Being critical of partner's spending", "Difficulty with spontaneous purchases"),
        dealbreakers = listOf("Financial irresponsibility", "Wastefulness", "Poor quality choices", "Disorganized finances"),

        moneyApproach = "Careful, detailed budgeting, earns through service, invests in quality and health",
        incomeStreams = listOf(
            "Service-based income", "Health-related earnings", "Quality work pay",
            "Consulting fees", "Analytical work", "Detail-oriented jobs"
        ),
        spendingTendencies = "Careful spending on quality items, health products, practical necessities, organized purchases",
        wealthBuildingTips = listOf(
            "Create detailed financial systems",
            "Invest in health and quality",
            "Build service-based income",
            "Use analytical skills for wealth",
            "Track every expense for awareness"
        ),

        learningStyle = "Learns about money through detailed analysis, practical financial education",
        educationApproach = "Values education that improves earning and financial skills",
        skillDevelopment = listOf("Financial analysis", "Quality assessment", "Budget mastery", "Value discernment"),
        mentalStrengths = listOf("Detail financial awareness", "Practical value analysis", "Quality recognition"),

        healthFocus = listOf("Digestive issues from money worry", "Throat tension", "Stress eating patterns", "Food relationship"),
        wellnessActivities = listOf(
            "Meal planning for health and budget", "Walking for financial stress",
            "Yoga for money anxiety", "Cooking quality meals", "Mindful eating"
        ),
        stressManagement = "Organizing finances, creating budgets, healthy eating, service work for security",
        bodyAreas = listOf("Throat", "Neck", "Thyroid", "Digestive system"),

        hobbySuggestions = listOf(
            "Financial planning hobbies", "Quality collecting", "Coupon organizing",
            "Meal prep", "Health investing", "Budget tracking", "Value hunting"
        ),
        creativeOutlets = listOf("Financial blogging", "Budget templates", "Quality product reviews", "Money organization"),
        leisureActivities = listOf("Researching quality purchases", "Organizing possessions", "Health shopping", "Financial planning"),

        lifeThemes = listOf("Practical wealth", "Quality value", "Financial organization", "Service earnings"),
        soulPurpose = "To create financial security through practical service and quality value",
        karmaLessons = listOf("Enjoying money", "Not worrying excessively", "Spending on self", "Abundance mindset"),
        spiritualGifts = listOf("Financial discernment", "Quality intuition", "Practical value wisdom"),

        homeStyle = "Quality possessions, organized belongings, health-focused purchases, practical investments",
        familyRole = "Financial organizer, practical provider, quality-focused, budget keeper",
        domesticNeeds = listOf("Financial organization systems", "Quality items", "Health products", "Practical resources"),

        socialStyle = "Shares financial tips, values quality in social settings, practical about money socially",
        communicationStrengths = listOf("Clear financial communication", "Practical money advice", "Quality discussion"),
        networkingApproach = "Networks for practical value, service-based connections, quality relationships",
        friendshipStyle = "Helps friends financially, shares practical tips, quality time over expensive outings"
    )

    private fun virgo3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 3,

        strengths = listOf("Precise communication", "Analytical thinking", "Detail-focused learning", "Practical writing", "Helpful teaching"),
        challenges = listOf("Overly critical in speech", "Worry communication", "Over-editing", "Perfectionist learning"),
        motivations = listOf("Clear communication", "Practical learning", "Helpful information sharing", "Detailed understanding"),
        talents = listOf("Editing", "Analytical writing", "Practical teaching", "Detail communication", "Research"),
        coreTraits = listOf("Precise speaker", "Analytical learner", "Detail-focused", "Helpful communicator"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions expressed through precise, helpful communication, analytical mental processing",

        careerFields = listOf(
            "Editing", "Technical writing", "Teaching", "Research",
            "Health writing", "Analysis", "Proofreading", "Documentation",
            "Instructional design", "Quality communication", "Detail journalism"
        ),
        businessIdeas = listOf(
            "Editing service",
            "Technical writing business",
            "Practical teaching courses",
            "Health content creation",
            "Research consulting",
            "Proofreading service",
            "Detail-focused blogging",
            "Educational content"
        ),
        workStyle = "Precise communication, analytical writing, detail-focused messaging, helpful teaching",
        idealWorkEnvironment = "Organized communication space, quality information focus, practical learning environment",
        leadershipStyle = "Leads through clear, precise communication and practical teaching",

        loveStyle = "Needs clear communication, shows love through helpful advice, wants practical conversations",
        romanticNeeds = listOf("Precise communication", "Intellectual compatibility", "Practical talks", "Helpful exchange", "Learning together"),
        idealPartnerTraits = listOf("Clear communicator", "Intelligent", "Practical", "Detail-aware", "Helpful", "Good listener"),
        relationshipChallenges = listOf("Being overly critical in communication", "Nitpicking words", "Worry conversations", "Over-analyzing talks"),
        dealbreakers = listOf("Poor communication", "Sloppiness in speech", "Ignoring details", "Unhelpful criticism"),

        moneyApproach = "Earns through precise communication and detailed work, practical teaching income",
        incomeStreams = listOf(
            "Writing income", "Editing fees", "Teaching pay",
            "Research earnings", "Analysis work", "Communication consulting"
        ),
        spendingTendencies = "Careful spending on books, courses, quality communication tools, practical learning",
        wealthBuildingTips = listOf(
            "Monetize editing skills",
            "Create quality content",
            "Build teaching income",
            "Offer detail services"
        ),

        learningStyle = "Analytical learner, detail-focused study, practical application, organized notes, thorough understanding",
        educationApproach = "Diligent student, practical subjects, health and skill focus, mastery-oriented",
        skillDevelopment = listOf("Precise writing", "Analytical thinking", "Detail awareness", "Practical teaching", "Research skills"),
        mentalStrengths = listOf("Critical analysis", "Detail retention", "Practical intelligence", "Logical thinking"),

        healthFocus = listOf("Nervous system from overthinking", "Respiratory anxiety", "Shoulder tension", "Worry-related issues"),
        wellnessActivities = listOf(
            "Walking while problem-solving", "Gentle yoga", "Breathing exercises",
            "Organized exercise routines", "Nature walks", "Mindful movement"
        ),
        stressManagement = "Journaling details, organizing thoughts, practical problem-solving, helpful conversations, walking",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Detailed writing", "Research projects", "Editing hobbies",
            "Practical learning", "Organized study", "Health reading", "Skill mastery"
        ),
        creativeOutlets = listOf("Precise writing", "Analytical blogging", "Educational content", "Detailed journalism"),
        leisureActivities = listOf("Reading quality books", "Organized learning", "Helpful conversations", "Practical study"),

        lifeThemes = listOf("Precise communication", "Practical learning", "Helpful teaching", "Detail awareness"),
        soulPurpose = "To communicate clearly and help others learn through practical, detailed information",
        karmaLessons = listOf("Not over-criticizing", "Accepting imperfect communication", "Letting go of editing everything", "Kind speech"),
        spiritualGifts = listOf("Discerning communication", "Teaching gift", "Analytical wisdom", "Practical intelligence"),

        homeStyle = "Organized books and learning materials, quiet study space, practical communication setup",
        familyRole = "Family editor, helpful communicator, practical teacher, detail keeper",
        domesticNeeds = listOf("Organized study space", "Quality reading materials", "Quiet work area", "Practical learning tools"),

        socialStyle = "Helpful local communicator, practical neighbor, detail-aware socially, selective about small talk",
        communicationStrengths = listOf("Precision", "Clarity", "Practical advice", "Helpful feedback", "Analytical expression"),
        networkingApproach = "Practical local connections, helpful relationships, detail-focused networking",
        friendshipStyle = "Helpful friend, precise communicator, practical support, detail-aware connections"
    )

    private fun virgo4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 4,

        strengths = listOf("Organized home", "Practical nurturing", "Clean environment", "Detail family care", "Health-focused domestic"),
        challenges = listOf("Perfectionism at home", "Worrying about family", "Critical of home", "Over-organizing"),
        motivations = listOf("Perfect home environment", "Family health", "Domestic order", "Practical security"),
        talents = listOf("Home organization", "Practical caregiving", "Creating healthy environment", "Detail home management"),
        coreTraits = listOf("Domestically organized", "Health-conscious at home", "Practical nurturer", "Detail home-focused"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through home organization and family service, needs clean orderly private space",

        careerFields = listOf(
            "Home organization", "Interior health design", "Home health services",
            "Family nutrition", "Domestic consulting", "Home care",
            "Property management", "Home-based health business", "Family therapy (practical)"
        ),
        businessIdeas = listOf(
            "Professional organizing service",
            "Healthy home consulting",
            "Meal prep delivery",
            "Home cleaning service",
            "Family health coaching",
            "Domestic efficiency consulting",
            "Home wellness products",
            "Organization systems business"
        ),
        workStyle = "Works well from organized home, practical domestic work, detail home-based tasks",
        idealWorkEnvironment = "Clean home office, organized workspace, health-focused environment, practical setup",
        leadershipStyle = "Leads family through practical organization and healthy home management",

        loveStyle = "Shows love through home care, needs organized domestic life, practical family nurturing",
        romanticNeeds = listOf("Clean home together", "Organized domestic life", "Health-conscious family", "Practical home management", "Shared cleanliness"),
        idealPartnerTraits = listOf("Clean", "Organized", "Health-aware", "Practical", "Family-oriented", "Detail-conscious"),
        relationshipChallenges = listOf("Being critical of home habits", "Perfectionism domestically", "Worry about family health", "Over-organizing"),
        dealbreakers = listOf("Messiness at home", "Unhealthy family lifestyle", "Domestic chaos", "Disorganization"),

        moneyApproach = "Earns from home-based service, invests in home health and quality, practical domestic finances",
        incomeStreams = listOf(
            "Home-based service income", "Organizing fees", "Health home business",
            "Domestic consulting", "Family services", "Home office work"
        ),
        spendingTendencies = "Careful spending on home organization, quality domestic items, health home products",
        wealthBuildingTips = listOf(
            "Build home-based income",
            "Invest in quality home",
            "Create organized financial systems",
            "Monetize home skills"
        ),

        learningStyle = "Learns best at home, organized study environment, practical family learning",
        educationApproach = "Home-based education interest, family health learning, practical domestic skills",
        skillDevelopment = listOf("Home organization", "Practical caregiving", "Health home management", "Detail domestic skills"),
        mentalStrengths = listOf("Domestic analysis", "Practical family problem-solving", "Health awareness"),

        healthFocus = listOf("Stomach issues from family worry", "Digestive stress", "Emotional eating at home", "Family health anxiety"),
        wellnessActivities = listOf(
            "Home yoga practice", "Organized meal prep", "Family walks",
            "Home exercise routine", "Gardening", "Cooking healthy meals"
        ),
        stressManagement = "Organizing home, cleaning for calm, healthy cooking, family service, creating routines",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Home organizing", "Gardening", "Healthy cooking",
            "Family health projects", "Domestic crafts", "Home improvement", "Meal planning"
        ),
        creativeOutlets = listOf("Home organization content", "Healthy recipes", "Domestic blogging", "Family health writing"),
        leisureActivities = listOf("Organizing spaces", "Home projects", "Family health activities", "Gardening"),

        lifeThemes = listOf("Domestic perfection", "Family health", "Home organization", "Practical nurturing"),
        soulPurpose = "To create healthy, organized home and nurture family through practical service",
        karmaLessons = listOf("Home acceptance", "Not over-criticizing family", "Letting go of domestic perfection", "Receiving care"),
        spiritualGifts = listOf("Practical nurturing wisdom", "Home healing", "Family health intuition"),

        homeStyle = "Immaculately organized, clean minimalist, health-focused, functional efficient, natural elements",
        familyRole = "Family organizer, health advocate, practical caregiver, home manager",
        domesticNeeds = listOf("Deep cleanliness", "Perfect organization", "Health environment", "Practical functional spaces", "Order and routine"),

        socialStyle = "Private but welcoming to select clean guests, practical family socializing",
        communicationStrengths = listOf("Clear family communication", "Practical domestic advice", "Health advocacy"),
        networkingApproach = "Family-based connections, home service networks, practical domestic relationships",
        friendshipStyle = "Welcomes organized friends home, shows care through domestic service"
    )

    private fun virgo5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 5,

        strengths = listOf("Practical creativity", "Detail crafts", "Helpful with children", "Organized fun", "Quality creative work"),
        challenges = listOf("Perfectionism in creativity", "Critical of creative work", "Difficulty relaxing", "Worry about children"),
        motivations = listOf("Perfect creative expression", "Helping children", "Practical joy", "Skilled hobbies"),
        talents = listOf("Detailed crafts", "Practical teaching children", "Organized creativity", "Quality artistic work"),
        coreTraits = listOf("Practically creative", "Detail-focused artist", "Helpful with children", "Organized in play"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through practical creativity and service to children, detail-focused joy",

        careerFields = listOf(
            "Children's health education", "Practical arts teaching", "Craft instruction",
            "Pediatric care", "Youth wellness", "Detail creative work",
            "Children's nutrition", "Educational toy design", "Quality crafts"
        ),
        businessIdeas = listOf(
            "Children's health coaching",
            "Craft instruction business",
            "Practical art courses",
            "Youth wellness programs",
            "Educational services",
            "Quality craft sales",
            "Children's organization",
            "Detail creative workshops"
        ),
        workStyle = "Needs organized creative space, practical projects, detail-focused work, helpful to creative process",
        idealWorkEnvironment = "Clean creative space, quality materials, practical creativity focus, organized fun",
        leadershipStyle = "Leads creatively through practical example and detail excellence",

        loveStyle = "Practical romance, shows love through helpful acts, wants organized dating, quality time",
        romanticNeeds = listOf("Practical romance", "Clean dating environments", "Quality time", "Helpful partnership", "Organized fun"),
        idealPartnerTraits = listOf("Clean", "Practical", "Quality-focused", "Helpful", "Detail-aware", "Health-conscious"),
        relationshipChallenges = listOf("Being critical in romance", "Perfectionism in dating", "Difficulty spontaneous fun", "Worry about relationship"),
        dealbreakers = listOf("Messiness", "Impractical romance", "Chaos in dating", "Unhealthy lifestyle", "Sloppiness"),

        moneyApproach = "Earns through practical creativity, careful with speculative ventures, detail creative income",
        incomeStreams = listOf(
            "Craft sales", "Teaching children", "Practical creative work",
            "Quality art sales", "Educational services", "Detail creative fees"
        ),
        spendingTendencies = "Careful spending on quality craft supplies, children's health, practical creative materials",
        wealthBuildingTips = listOf(
            "Monetize practical crafts",
            "Quality over quantity in creative work",
            "Build teaching income",
            "Careful with creative speculation"
        ),

        learningStyle = "Learns creative skills through practice, detail-focused mastery, organized creative education",
        educationApproach = "Practical creative learning, children's education interest, skill development focus",
        skillDevelopment = listOf("Detail crafts", "Practical creativity", "Teaching skills", "Quality artistic work"),
        mentalStrengths = listOf("Creative analysis", "Detail artistic awareness", "Practical creative problem-solving"),

        healthFocus = listOf("Heart health from perfectionism", "Back issues from detail work", "Creative stress"),
        wellnessActivities = listOf(
            "Yoga for creativity", "Walking for creative ideas", "Organized exercise",
            "Practical movement", "Gardening", "Gentle creative activities"
        ),
        stressManagement = "Organized hobbies, detail crafts, helping children, practical creativity, quality time",
        bodyAreas = listOf("Heart", "Back", "Spine"),

        hobbySuggestions = listOf(
            "Detail crafts", "Gardening", "Organized hobbies",
            "Practical arts", "Quality creative projects", "Children's activities", "Skill-based fun"
        ),
        creativeOutlets = listOf("Precise crafts", "Practical art", "Detail creative work", "Quality handmade items"),
        leisureActivities = listOf("Organized fun", "Quality hobbies", "Practical play", "Detail creative time"),

        lifeThemes = listOf("Practical creativity", "Service to children", "Detail artistic work", "Organized joy"),
        soulPurpose = "To create practical beauty and help children through organized creative service",
        karmaLessons = listOf("Imperfect creativity acceptance", "Spontaneous play", "Letting go of creative criticism", "Joyful not perfect"),
        spiritualGifts = listOf("Practical creative wisdom", "Healing through crafts", "Service through art"),

        homeStyle = "Organized creative space, quality craft materials, clean play areas, practical fun environment",
        familyRole = "Practical fun organizer, helpful with children, detail creative family member",
        domesticNeeds = listOf("Organized craft space", "Quality creative materials", "Clean play areas", "Practical fun setup"),

        socialStyle = "Organized social fun, practical play, quality creative social activities",
        communicationStrengths = listOf("Clear creative instruction", "Practical fun communication", "Helpful creative feedback"),
        networkingApproach = "Creative service connections, practical artistic networks, quality relationships",
        friendshipStyle = "Shows friendship through creative help, organized fun activities, quality time"
    )

    private fun virgo6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 6,

        strengths = listOf("Exceptional work ethic", "Health expertise", "Perfect organization", "Detail service", "Efficient routines"),
        challenges = listOf("Workaholism", "Health anxiety", "Perfectionism at work", "Over-criticism", "Burnout from over-serving"),
        motivations = listOf("Perfect health", "Efficient service", "Work excellence", "Routine mastery"),
        talents = listOf("Health analysis", "Work organization", "Detail service", "Routine optimization", "Practical helping"),
        coreTraits = listOf("Service-oriented", "Health-obsessed", "Detail worker", "Routine-focused", "Analytically helpful"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through work and health, needs perfect routines, serves others meticulously",

        careerFields = listOf(
            "Healthcare", "Nutrition", "Wellness coaching", "Medical analysis",
            "Health writing", "Quality control", "Service industries", "Holistic health",
            "Veterinary care", "Administrative excellence", "Health research", "Efficiency consulting"
        ),
        businessIdeas = listOf(
            "Nutrition consulting practice",
            "Wellness coaching business",
            "Health content platform",
            "Meal planning service",
            "Quality health products",
            "Efficiency optimization consulting",
            "Holistic health practice",
            "Detail service business"
        ),
        workStyle = "Perfectionistic worker, detail-focused service, health-conscious work, organized efficiency",
        idealWorkEnvironment = "Clean organized workspace, health-focused culture, quality standards, service-oriented, detailed systems",
        leadershipStyle = "Leads through work example, health advocacy, organized efficiency, practical service",

        loveStyle = "Shows love through health care and service, needs organized partner, practical daily love",
        romanticNeeds = listOf("Healthy lifestyle together", "Organized routines", "Practical daily support", "Clean habits", "Work-life appreciation"),
        idealPartnerTraits = listOf("Health-conscious", "Organized", "Hard-working", "Appreciates service", "Detail-aware", "Clean"),
        relationshipChallenges = listOf("Work consuming relationship", "Critical of health habits", "Perfectionism in daily life", "Worry about partner's health"),
        dealbreakers = listOf("Unhealthy lifestyle", "Laziness", "Messiness", "Taking service for granted", "Disorganization"),

        moneyApproach = "Earns through service and health work, careful budgeting, practical spending on health",
        incomeStreams = listOf(
            "Health service income", "Quality work pay", "Wellness coaching fees",
            "Detailed service earnings", "Efficiency consulting", "Health writing income"
        ),
        spendingTendencies = "Careful spending on health products, quality work items, wellness services, practical necessities",
        wealthBuildingTips = listOf(
            "Build health expertise income",
            "Create service systems for passive income",
            "Invest in health and wellness",
            "Monetize organizational skills",
            "Quality service premium pricing"
        ),

        learningStyle = "Detail skill mastery, practical health education, organized learning, work-focused study",
        educationApproach = "Thorough health education, service training, skill certification, practical mastery",
        skillDevelopment = listOf("Health expertise", "Service excellence", "Work efficiency", "Detail mastery", "Organizational skills"),
        mentalStrengths = listOf("Analytical health understanding", "Practical problem-solving", "Detail awareness", "Efficiency thinking"),

        healthFocus = listOf("Digestive system CRITICAL", "Intestinal health essential", "Anxiety and worry", "Nervous stomach", "Overwork burnout", "Food sensitivities"),
        wellnessActivities = listOf(
            "Daily yoga practice", "Organized meal prep", "Walking routines",
            "Clean eating", "Scheduled exercise", "Wellness tracking", "Nature therapy", "Mindful movement"
        ),
        stressManagement = "CRITICAL - Organized routines, service to others, healthy habits, nature time, work breaks, perfect systems",
        bodyAreas = listOf("Intestines", "Digestive system", "Pancreas", "Solar plexus", "Colon"),

        hobbySuggestions = listOf(
            "Health research", "Meal planning", "Organizing everything",
            "Wellness practices", "Service volunteering", "Gardening", "Quality crafts", "Routine optimization"
        ),
        creativeOutlets = listOf("Health blogging", "Wellness content", "Organization systems", "Service excellence documentation"),
        leisureActivities = listOf("Health activities", "Organizing time", "Wellness practices", "Quality self-care", "Service projects"),

        lifeThemes = listOf("Health perfection", "Service excellence", "Work mastery", "Routine optimization"),
        soulPurpose = "To achieve health mastery and serve others through detailed, practical care",
        karmaLessons = listOf("Work-life balance", "Accepting imperfect health", "Receiving service", "Letting go of health anxiety", "Rest is productive"),
        spiritualGifts = listOf("Healing mastery", "Service wisdom", "Health intuition", "Practical discernment"),

        homeStyle = "Perfectly organized, immaculately clean, health-focused, efficient systems, minimalist functional",
        familyRole = "Family health advocate, work example, service provider, routine keeper, organizer",
        domesticNeeds = listOf("Perfect organization", "Health environment", "Work space", "Efficient systems", "Clean sanctuary"),

        socialStyle = "Service-oriented socially, health-conscious connections, practical helper, detail-aware",
        communicationStrengths = listOf("Health communication", "Service articulation", "Practical advice", "Detail feedback", "Work excellence"),
        networkingApproach = "Service-based professional networks, health connections, quality relationships, practical bonds",
        friendshipStyle = "Shows friendship through service and health help, practical support, detail care"
    )

    private fun virgo7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 7,

        strengths = listOf("Practical partnership", "Detail-oriented collaboration", "Service to partner", "Analytical relating", "Health-conscious relationships"),
        challenges = listOf("Critical of partner", "Perfectionism in relationships", "Worry about partnership", "Over-analyzing commitment"),
        motivations = listOf("Perfect partnership", "Practical commitment", "Helpful relating", "Organized collaboration"),
        talents = listOf("Practical partnering", "Detail relationship care", "Analytical compatibility", "Service in commitment"),
        coreTraits = listOf("Practically partnered", "Detail-focused in relationships", "Service-oriented commitment", "Analytically relating"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through practical partnership service, needs organized committed relationships",

        careerFields = listOf(
            "Relationship counseling (practical)", "Mediation", "Partnership consulting",
            "Health partnerships", "Service collaboration", "Detail contract work",
            "Quality partnerships", "Practical legal work", "Analytical consulting"
        ),
        businessIdeas = listOf(
            "Practical relationship coaching",
            "Partnership efficiency consulting",
            "Health couple coaching",
            "Detail mediation services",
            "Quality partnership business",
            "Organized collaboration consulting",
            "Practical couples wellness",
            "Service partnership platform"
        ),
        workStyle = "Works best in practical partnerships, detail collaboration, service-based teamwork",
        idealWorkEnvironment = "Organized partnerships, health-conscious collaboration, quality focus, practical teamwork",
        leadershipStyle = "Leads partnerships through practical service and detail organization",

        loveStyle = "Shows love through practical service, needs organized partner, detail-focused commitment, helpful daily",
        romanticNeeds = listOf("Practical partnership", "Clean organized life together", "Health-conscious commitment", "Daily service appreciation", "Detail care", "Helpful collaboration"),
        idealPartnerTraits = listOf("Organized", "Clean", "Health-aware", "Appreciates service", "Practical", "Detail-oriented", "Hard-working", "Improvement-minded"),
        relationshipChallenges = listOf("Being overly critical of partner", "Perfectionism in relationship", "Worry about partnership health", "Difficulty accepting partner's flaws"),
        dealbreakers = listOf("Messiness", "Unhealthy lifestyle", "Laziness", "Taking service for granted", "Chaos", "Impractical behavior"),

        moneyApproach = "Earns through practical partnerships, careful with joint finances, detail budget collaboration",
        incomeStreams = listOf(
            "Partnership business income", "Collaboration fees", "Joint service work",
            "Relationship consulting", "Health partnership earnings", "Quality teamwork pay"
        ),
        spendingTendencies = "Careful joint spending, quality purchases together, health investments as couple, organized finances",
        wealthBuildingTips = listOf(
            "Build practical partnership income",
            "Detailed financial systems together",
            "Quality collaboration ventures",
            "Service-based couple business"
        ),

        learningStyle = "Learns through practical partnership, detail study with others, organized collaborative education",
        educationApproach = "Partnership-focused learning, practical relationship studies, health couple education",
        skillDevelopment = listOf("Practical relating", "Detail partnership", "Service collaboration", "Analytical commitment"),
        mentalStrengths = listOf("Partnership analysis", "Practical relationship understanding", "Detail compatibility awareness"),

        healthFocus = listOf("Lower back health", "Kidney health affected by partnership stress", "Digestive issues from relationship worry"),
        wellnessActivities = listOf(
            "Couple yoga practice", "Organized partner workouts", "Meal planning together",
            "Health walks as couple", "Service wellness together", "Practical partner activities"
        ),
        stressManagement = "Serving partner, organizing together, health activities as couple, practical problem-solving",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder"),

        hobbySuggestions = listOf(
            "Couple health projects", "Organized partner hobbies", "Service activities together",
            "Practical relationship learning", "Detail projects as team", "Quality time routines"
        ),
        creativeOutlets = listOf("Partnership blogging", "Relationship organization content", "Couple health writing"),
        leisureActivities = listOf("Organized couple time", "Health activities together", "Practical partnership fun", "Service dates"),

        lifeThemes = listOf("Practical partnership", "Service commitment", "Detail collaboration", "Health relationships"),
        soulPurpose = "To create practical, healthy partnerships through detailed service and organized commitment",
        karmaLessons = listOf("Accepting partner imperfections", "Not being critical", "Letting go of relationship perfectionism", "Receiving service"),
        spiritualGifts = listOf("Partnership wisdom", "Service commitment", "Practical relating discernment"),

        homeStyle = "Organized couple space, clean shared home, health-focused together, practical partnership environment",
        familyRole = "Practical partner, service-oriented spouse, detail collaborator, health advocate in relationship",
        domesticNeeds = listOf("Organized shared spaces", "Clean couple environment", "Health-focused home", "Practical partnership setup"),

        socialStyle = "Practical couple socially, service-oriented partnerships publicly, organized relationship presence",
        communicationStrengths = listOf("Clear partnership communication", "Practical relationship talk", "Detail feedback", "Service articulation"),
        networkingApproach = "Partnership-based connections, practical collaboration networks, service relationships",
        friendshipStyle = "Needs partners who become friends, practical one-on-one bonds, service-oriented relating"
    )

    private fun virgo8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 8,

        strengths = listOf("Analytical depth", "Practical transformation", "Detail research", "Health psychology", "Organized intensity"),
        challenges = listOf("Worry about death/intimacy", "Over-analyzing transformation", "Critical of deep emotions", "Health anxiety extreme"),
        motivations = listOf("Understanding psychology practically", "Health transformation", "Detail research", "Organized healing"),
        talents = listOf("Psychological analysis", "Practical healing", "Detail research", "Health transformation"),
        coreTraits = listOf("Analytically deep", "Practically transformative", "Detail-focused on psychology", "Health-conscious intensely"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotions processed through analytical depth, practical transformation focus, detailed psychological work",

        careerFields = listOf(
            "Psychology (analytical)", "Health research", "Crisis analysis",
            "Therapeutic nutrition", "Trauma analysis", "Death doula (practical)",
            "Financial analysis", "Medical research", "Practical transformation coaching"
        ),
        businessIdeas = listOf(
            "Practical psychology practice",
            "Health transformation coaching",
            "Detail research consulting",
            "Analytical healing services",
            "Crisis health support",
            "Transformation nutrition",
            "Organized depth work",
            "Practical therapy business"
        ),
        workStyle = "Detail-focused deep work, analytical transformation, practical psychological service",
        idealWorkEnvironment = "Organized research space, health-focused depth work, practical transformation culture",
        leadershipStyle = "Leads through practical transformation and detailed psychological service",

        loveStyle = "Practical intimacy, analytical about deep connection, health-focused sexuality, detail emotional bond",
        romanticNeeds = listOf("Practical intimacy", "Health-conscious sexuality", "Analytical emotional depth", "Organized transformation together", "Clean intimate space"),
        idealPartnerTraits = listOf("Psychologically aware", "Health-conscious", "Practical depth", "Detail-oriented", "Transformation-minded", "Organized"),
        relationshipChallenges = listOf("Over-analyzing intimacy", "Worry about deep connection", "Critical of psychological patterns", "Health anxiety affecting intimacy"),
        dealbreakers = listOf("Unhealthy deep patterns", "Chaotic transformation", "Psychological sloppiness", "Avoiding health in depth work"),

        moneyApproach = "Analytical about shared resources, practical investment research, detail financial transformation",
        incomeStreams = listOf(
            "Psychology income", "Research fees", "Health transformation coaching",
            "Analytical consulting", "Crisis work pay", "Practical depth services"
        ),
        spendingTendencies = "Careful spending on health transformation, psychological resources, research materials, practical healing",
        wealthBuildingTips = listOf(
            "Build health psychology expertise",
            "Detail research income",
            "Practical transformation services",
            "Analytical investment approach"
        ),

        learningStyle = "Analytical depth learning, practical psychological study, detail transformation education",
        educationApproach = "Health psychology focus, research training, practical depth studies, analytical mastery",
        skillDevelopment = listOf("Psychological analysis", "Health transformation", "Detail research", "Practical healing"),
        mentalStrengths = listOf("Analytical depth understanding", "Practical psychological awareness", "Detail pattern recognition"),

        healthFocus = listOf("Reproductive health anxiety", "Digestive issues from depth work", "Elimination system", "Psychological health connection"),
        wellnessActivities = listOf(
            "Transformative yoga", "Organized deep practices", "Health psychology work",
            "Practical healing routines", "Analytical wellness", "Detail body awareness"
        ),
        stressManagement = "Analytical journaling, practical transformation work, health psychology, organized depth processing",
        bodyAreas = listOf("Reproductive organs", "Colon", "Elimination system", "Digestive depth"),

        hobbySuggestions = listOf(
            "Psychology research", "Health transformation study", "Detail analysis projects",
            "Practical depth work", "Organized healing practices", "Analytical reading"
        ),
        creativeOutlets = listOf("Psychological writing", "Health transformation blogging", "Analytical depth content"),
        leisureActivities = listOf("Research reading", "Practical psychology study", "Health transformation learning"),

        lifeThemes = listOf("Practical transformation", "Analytical depth", "Health psychology", "Detail healing"),
        soulPurpose = "To transform through practical psychological analysis and health-focused depth work",
        karmaLessons = listOf("Not over-analyzing transformation", "Accepting messy healing", "Letting go of health anxiety", "Trusting depth process"),
        spiritualGifts = listOf("Healing analytical wisdom", "Practical transformation power", "Health psychology intuition"),

        homeStyle = "Privately organized, health-focused sanctuary, practical transformation space, detail depth environment",
        familyRole = "Family psychological analyst, health transformation guide, practical depth worker",
        domesticNeeds = listOf("Private organized space", "Health transformation area", "Research resources", "Practical healing environment"),

        socialStyle = "Selectively deep socially, practical psychological connections, health-focused intimate circles",
        communicationStrengths = listOf("Analytical depth communication", "Practical transformation talk", "Health psychology articulation"),
        networkingApproach = "Research-based connections, practical psychological networks, health transformation relationships",
        friendshipStyle = "Few deep analytical friendships, practical psychological bonds, health-focused intimate connections"
    )

    private fun virgo9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 9,

        strengths = listOf("Practical philosophy", "Detail learning", "Analytical teaching", "Health education", "Organized travel"),
        challenges = listOf("Critical of beliefs", "Over-analyzing philosophy", "Worry about travel", "Perfectionism in education"),
        motivations = listOf("Practical wisdom", "Detail education", "Health philosophy", "Organized exploration"),
        talents = listOf("Practical teaching", "Analytical learning", "Detail research", "Health education"),
        coreTraits = listOf("Practically philosophical", "Detail-focused learner", "Analytically teaching", "Health-conscious explorer"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through practical learning and teaching, analytical about beliefs, detail-focused wisdom",

        careerFields = listOf(
            "Practical teaching", "Health education", "Analytical research",
            "Detail publishing", "Practical philosophy", "Educational analysis",
            "Health writing", "Organized education", "Quality instruction"
        ),
        businessIdeas = listOf(
            "Practical education courses",
            "Health teaching business",
            "Detail learning platform",
            "Analytical publishing",
            "Organized travel planning",
            "Quality education services",
            "Health philosophy content",
            "Practical wisdom coaching"
        ),
        workStyle = "Detail-focused teaching, practical education work, analytical learning approach",
        idealWorkEnvironment = "Organized educational setting, health-focused learning, practical teaching culture",
        leadershipStyle = "Leads through practical teaching and detailed educational service",

        loveStyle = "Needs practical philosophical partner, shared learning, health-conscious exploration together",
        romanticNeeds = listOf("Shared practical learning", "Health-conscious travel", "Detail educational life", "Organized exploration", "Quality time learning"),
        idealPartnerTraits = listOf("Practical learner", "Health-aware", "Detail-oriented", "Education-minded", "Organized", "Quality-focused"),
        relationshipChallenges = listOf("Being critical of partner's beliefs", "Over-analyzing philosophy together", "Worry about travel"),
        dealbreakers = listOf("Impractical beliefs", "Unhealthy lifestyle", "Anti-education", "Chaotic travel", "Closed-minded"),

        moneyApproach = "Earns through practical teaching, careful with travel spending, detail education income",
        incomeStreams = listOf(
            "Teaching income", "Educational consulting", "Health writing fees",
            "Practical courses", "Analytical research", "Publishing royalties"
        ),
        spendingTendencies = "Careful spending on quality education, health travel, practical courses, organized learning",
        wealthBuildingTips = listOf(
            "Build practical teaching income",
            "Create detail educational content",
            "Health education expertise",
            "Quality learning products"
        ),

        learningStyle = "Practical philosophical study, detail-focused higher education, analytical learning, organized exploration",
        educationApproach = "Thorough student, practical subjects, health and wellness education, skill mastery focus",
        skillDevelopment = listOf("Practical teaching", "Detail research", "Analytical philosophy", "Health education"),
        mentalStrengths = listOf("Practical philosophical thinking", "Detail educational awareness", "Analytical wisdom"),

        healthFocus = listOf("Hip/thigh health", "Liver health", "Travel-related health anxiety", "Digestive issues from exploration"),
        wellnessActivities = listOf(
            "Organized hiking", "Practical yoga", "Health-conscious travel fitness",
            "Walking education", "Detail movement practices", "Quality outdoor activities"
        ),
        stressManagement = "Practical learning, organized travel planning, health education, detail study, teaching service",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Practical philosophy study", "Health education", "Organized travel planning",
            "Detail research", "Quality learning", "Teaching hobbies", "Analytical reading"
        ),
        creativeOutlets = listOf("Educational writing", "Practical philosophy blogging", "Health teaching content"),
        leisureActivities = listOf("Quality reading", "Organized learning", "Practical educational activities", "Health exploration"),

        lifeThemes = listOf("Practical wisdom", "Detail education", "Health philosophy", "Organized learning"),
        soulPurpose = "To teach practical wisdom and educate others through detailed, health-conscious service",
        karmaLessons = listOf("Accepting imperfect beliefs", "Not over-criticizing philosophy", "Spontaneous exploration", "Faith beyond analysis"),
        spiritualGifts = listOf("Practical teaching wisdom", "Educational service gift", "Health philosophy understanding"),

        homeStyle = "Organized educational library, practical philosophy resources, health-focused cultural items, quality learning space",
        familyRole = "Family teacher, practical wisdom sharer, health educator, detail researcher",
        domesticNeeds = listOf("Organized study space", "Quality educational resources", "Health learning materials", "Practical library"),

        socialStyle = "Practically philosophical socially, teaching connections, health-focused cultural exchange",
        communicationStrengths = listOf("Practical teaching ability", "Detail educational communication", "Health philosophy articulation"),
        networkingApproach = "Educational service networks, practical learning connections, health-focused relationships",
        friendshipStyle = "Teaching friendships, practical wisdom sharing, detail learning together, health-conscious exploration"
    )

    private fun virgo10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 10,

        strengths = listOf("Professional excellence", "Detail career mastery", "Service leadership", "Health-focused reputation", "Organized achievement"),
        challenges = listOf("Work perfectionism", "Career anxiety", "Public criticism", "Burnout from career service", "Over-analyzing professional image"),
        motivations = listOf("Career perfection", "Professional service", "Public health advocacy", "Detail excellence"),
        talents = listOf("Professional organization", "Detail leadership", "Service excellence", "Career health focus"),
        coreTraits = listOf("Professionally perfectionistic", "Detail-focused achiever", "Service leader", "Health-conscious publicly"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through career service and professional perfection, public health advocacy, detail excellence",

        careerFields = listOf(
            "Healthcare leadership", "Quality control executive", "Health administration",
            "Service industry leadership", "Efficiency consulting", "Health organization management",
            "Professional organizing", "Wellness director", "Detail-focused CEO", "Health communication"
        ),
        businessIdeas = listOf(
            "Health consulting firm",
            "Professional organizing company",
            "Quality assurance business",
            "Wellness organization",
            "Efficiency optimization consulting",
            "Health leadership coaching",
            "Service excellence training",
            "Detail professional services"
        ),
        workStyle = "Perfectionistic professional, detail-focused leadership, service-oriented career, health-conscious work",
        idealWorkEnvironment = "Organized leadership role, health-focused industry, quality excellence culture, service-oriented, detail systems",
        leadershipStyle = "Leads through service excellence, practical organization, health advocacy, detail perfection",

        loveStyle = "Career-focused but service-oriented, needs supportive partner understanding work perfection, practical professional partnership",
        romanticNeeds = listOf("Career support", "Understanding of work perfectionism", "Health-conscious partnership", "Organized life together", "Service appreciation"),
        idealPartnerTraits = listOf("Career-supportive", "Understanding", "Health-aware", "Organized", "Appreciates service", "Practical"),
        relationshipChallenges = listOf("Work consuming relationship", "Career perfectionism stress", "Burnout affecting partnership", "Critical when stressed"),
        dealbreakers = listOf("Career sabotage", "Unhealthy lifestyle", "Chaos", "Lack of understanding work demands", "No appreciation for service"),

        moneyApproach = "Earns through professional service excellence, careful career finances, detail salary negotiation",
        incomeStreams = listOf(
            "Professional service salary", "Leadership fees", "Health consulting income",
            "Quality excellence pay", "Efficiency consulting", "Executive compensation"
        ),
        spendingTendencies = "Careful spending on professional image, quality career items, health professional development",
        wealthBuildingTips = listOf(
            "Build service excellence reputation",
            "Detail professional brand",
            "Health expertise premium",
            "Quality leadership value",
            "Organized career growth"
        ),

        learningStyle = "Professional development focus, detail career education, service excellence training, health leadership learning",
        educationApproach = "Career-focused education, professional certifications, health leadership training, excellence mastery",
        skillDevelopment = listOf("Professional excellence", "Detail leadership", "Service mastery", "Health expertise", "Organization skills"),
        mentalStrengths = listOf("Professional analytical thinking", "Detail career awareness", "Service excellence understanding"),

        healthFocus = listOf("Career burnout prevention CRITICAL", "Knee health", "Work stress digestive issues", "Professional anxiety"),
        wellnessActivities = listOf(
            "Scheduled executive wellness", "Organized work breaks", "Professional yoga",
            "Career stress management", "Health leadership practices", "Quality self-care routines"
        ),
        stressManagement = "CRITICAL - Work-life boundaries, organized self-care, professional wellness, service to self, health routines",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Teeth", "Digestive system from stress"),

        hobbySuggestions = listOf(
            "Professional development (balance needed)", "Health advocacy", "Quality hobbies",
            "Organized non-work activities", "Service volunteering", "Excellence pursuits"
        ),
        creativeOutlets = listOf("Professional writing", "Health leadership content", "Career excellence blogging"),
        leisureActivities = listOf("Organized relaxation", "Health professional events", "Quality non-work time", "Service activities"),

        lifeThemes = listOf("Professional service excellence", "Career health focus", "Detail leadership", "Public organization"),
        soulPurpose = "To lead through professional service excellence and advocate for health in public sphere",
        karmaLessons = listOf("Work-life balance", "Career imperfection acceptance", "Receiving service", "Professional boundaries", "Rest is success"),
        spiritualGifts = listOf("Service leadership wisdom", "Health advocacy power", "Professional excellence gift"),

        homeStyle = "Professional home office perfection, organized career space, health-focused executive environment",
        familyRole = "Professional provider, service example, health advocate, career role model, organized achiever",
        domesticNeeds = listOf("Perfect home office", "Health professional space", "Organized career area", "Quality work environment"),

        socialStyle = "Professional service networking, health-focused public presence, detail excellence reputation",
        communicationStrengths = listOf("Professional excellence communication", "Service leadership articulation", "Health advocacy", "Detail career expression"),
        networkingApproach = "Service-based professional networks, health industry connections, quality leadership relationships",
        friendshipStyle = "Professional service friendships, health-focused career peers, excellence-oriented connections"
    )

    private fun virgo11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 11,

        strengths = listOf("Helpful friendships", "Organized community", "Detail goal planning", "Service networking", "Health-conscious groups"),
        challenges = listOf("Critical of friends", "Perfectionism in groups", "Worry about community", "Over-analyzing friendships"),
        motivations = listOf("Practical community service", "Organized goals", "Health-focused friendships", "Detail networking"),
        talents = listOf("Community organizing", "Practical goal setting", "Service networking", "Detail group work"),
        coreTraits = listOf("Helpful friend", "Organized community member", "Detail-focused networker", "Service-oriented socially"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Emotions through community service and helpful friendships, organized social goals",

        careerFields = listOf(
            "Community health organizing", "Service networking", "Group wellness coordination",
            "Social service analysis", "Community organization", "Health advocacy",
            "Detail nonprofit work", "Practical community building", "Quality group facilitation"
        ),
        businessIdeas = listOf(
            "Community health platform",
            "Service networking business",
            "Organized group coaching",
            "Health community building",
            "Practical social service",
            "Detail community consulting",
            "Quality friendship services",
            "Organized activism"
        ),
        workStyle = "Service-oriented teamwork, organized group collaboration, health-focused community work",
        idealWorkEnvironment = "Organized teams, health-conscious community, practical group goals, service culture",
        leadershipStyle = "Leads groups through practical service and organized community building",

        loveStyle = "Needs friendship foundation, practical social life together, health-conscious community sharing",
        romanticNeeds = listOf("Friend first", "Shared service goals", "Health-conscious socializing", "Organized community life", "Practical friendship"),
        idealPartnerTraits = listOf("Good friend", "Service-oriented", "Health-aware", "Organized", "Community-minded", "Practical"),
        relationshipChallenges = listOf("Being critical of partner's friends", "Perfectionism in social life", "Worry about community"),
        dealbreakers = listOf("Unhelpful to community", "Unhealthy social lifestyle", "Chaotic friendships", "Selfish social behavior"),

        moneyApproach = "Earns through community service, careful group finances, detail network income",
        incomeStreams = listOf(
            "Community service income", "Group organizing fees", "Health networking pay",
            "Social service consulting", "Practical community work", "Detail group facilitation"
        ),
        spendingTendencies = "Careful spending on community causes, health group activities, practical social investments",
        wealthBuildingTips = listOf(
            "Build community service income",
            "Network practically for opportunities",
            "Health community expertise",
            "Organized group ventures"
        ),

        learningStyle = "Practical group learning, organized study circles, detail community education, service learning",
        educationApproach = "Community education focus, practical group study, health social learning",
        skillDevelopment = listOf("Community organizing", "Practical networking", "Service group work", "Detail facilitation"),
        mentalStrengths = listOf("Group analysis", "Practical community understanding", "Detail social awareness"),

        healthFocus = listOf("Ankle/calf health", "Circulatory system", "Social anxiety", "Community stress affecting digestion"),
        wellnessActivities = listOf(
            "Group yoga classes", "Community walks", "Health social activities",
            "Organized team fitness", "Service wellness projects", "Practical group exercise"
        ),
        stressManagement = "Community service, organized social activities, health group work, practical friendship time",
        bodyAreas = listOf("Ankles", "Calves", "Circulatory system", "Shins"),

        hobbySuggestions = listOf(
            "Community service volunteering", "Health group activities", "Organized social clubs",
            "Practical networking", "Detail community projects", "Quality friendship time"
        ),
        creativeOutlets = listOf("Community organizing content", "Health group blogging", "Service social media"),
        leisureActivities = listOf("Organized social time", "Health community activities", "Practical group fun", "Service projects"),

        lifeThemes = listOf("Community service", "Practical friendships", "Organized goals", "Health networking"),
        soulPurpose = "To serve community through organized practical help and build health-conscious friendships",
        karmaLessons = listOf("Accepting imperfect friends", "Not over-criticizing community", "Spontaneous social fun", "Receiving friendship"),
        spiritualGifts = listOf("Community service wisdom", "Friendship helping gift", "Social organization power"),

        homeStyle = "Organized for social gatherings, health-conscious group space, practical friendship environment",
        familyRole = "Community connector, service friend-bringer, organized social coordinator, health advocate",
        domesticNeeds = listOf("Organized social space", "Health group areas", "Practical gathering setup", "Quality friend environment"),

        socialStyle = "Helpful socially, organized networker, health-conscious community member, practical friend",
        communicationStrengths = listOf("Community organizing communication", "Practical friendship expression", "Service articulation", "Group detail coordination"),
        networkingApproach = "Service-based networking, practical community connections, health-focused relationships, organized social building",
        friendshipStyle = "Helpful loyal friend, shows care through practical service, health-conscious, detail-aware, quality friendships"
    )

    private fun virgo12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Virgo",
        houseNumber = 12,

        strengths = listOf("Practical spirituality", "Healing service", "Detail inner work", "Health psychology", "Organized solitude"),
        challenges = listOf("Hidden health anxiety", "Secret perfectionism", "Unconscious criticism", "Worry about everything", "Burnout from hidden service"),
        motivations = listOf("Spiritual healing", "Hidden service", "Inner perfection", "Unconscious health"),
        talents = listOf("Healing quietly", "Practical meditation", "Detail spiritual work", "Service behind scenes"),
        coreTraits = listOf("Secretly perfectionistic", "Spiritually practical", "Hidden helper", "Unconsciously analytical"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotions processed through hidden service and spiritual healing, unconscious perfectionism",

        careerFields = listOf(
            "Hospital/hospice work", "Behind-scenes healthcare", "Spiritual healing",
            "Retreat organization", "Hidden service work", "Health meditation teaching",
            "Practical therapy", "Solitary research", "Healing arts"
        ),
        businessIdeas = listOf(
            "Healing retreat center",
            "Spiritual health coaching",
            "Behind-scenes health services",
            "Meditation organization business",
            "Practical healing practice",
            "Solitary health research",
            "Hidden service platform",
            "Spiritual wellness consulting"
        ),
        workStyle = "Works best in solitude or behind scenes, practical spiritual service, detail healing work",
        idealWorkEnvironment = "Quiet organized space, healing-focused, behind-scenes service, spiritual health culture",
        leadershipStyle = "Leads quietly through practical healing service and organized spiritual support",

        loveStyle = "Hidden service to partner, needs solitude for health, practical spiritual connection, quiet devotion",
        romanticNeeds = listOf("Understanding of solitude needs", "Spiritual health connection", "Quiet service appreciation", "Organized alone time", "Practical meditation together"),
        idealPartnerTraits = listOf("Spiritually aware", "Health-conscious", "Respects solitude", "Practical", "Understanding", "Patient with hidden anxiety"),
        relationshipChallenges = listOf("Hidden worry about relationship", "Secret criticism", "Unconscious perfectionism", "Health anxiety affecting intimacy"),
        dealbreakers = listOf("Spiritual closed-mindedness", "Unhealthy lifestyle", "No alone time respect", "Chaos", "Invading privacy"),

        moneyApproach = "Hidden income sources, behind-scenes earnings, practical spiritual work income, careful unconscious patterns",
        incomeStreams = listOf(
            "Healing service income", "Behind-scenes work pay", "Spiritual health fees",
            "Retreat facilitation", "Solitary research earnings", "Practical therapy income"
        ),
        spendingTendencies = "Careful spending on spiritual health, healing resources, quality meditation tools, practical wellness",
        wealthBuildingTips = listOf(
            "Build healing service income",
            "Behind-scenes health expertise",
            "Practical spiritual work",
            "Understand unconscious money patterns"
        ),

        learningStyle = "Solitary study, practical spiritual learning, detail inner work education, organized meditation training",
        educationApproach = "Spiritual health studies, healing training, practical meditation education, behind-scenes mastery",
        skillDevelopment = listOf("Healing service", "Practical spirituality", "Detail inner work", "Organized meditation"),
        mentalStrengths = listOf("Intuitive health analysis", "Practical spiritual understanding", "Detail unconscious awareness"),

        healthFocus = listOf("Feet health", "Lymphatic system", "Immune system", "Hidden digestive issues", "Unconscious health anxiety CRITICAL", "Psychosomatic conditions"),
        wellnessActivities = listOf(
            "Solitary yoga practice", "Organized meditation", "Gentle walking",
            "Swimming", "Practical spiritual practices", "Healing routines", "Quiet movement", "Detail self-care"
        ),
        stressManagement = "CRITICAL - Solitude, organized meditation, practical spiritual practices, healing service, alone time, detailed self-care routines",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Pineal gland"),

        hobbySuggestions = listOf(
            "Spiritual health practices", "Solitary service", "Organized meditation",
            "Healing studies", "Behind-scenes volunteering", "Practical inner work", "Detail spiritual reading"
        ),
        creativeOutlets = listOf("Healing writing", "Spiritual health content", "Behind-scenes service documentation"),
        leisureActivities = listOf("Quiet spiritual time", "Organized solitude", "Practical meditation", "Healing practices"),

        lifeThemes = listOf("Hidden service", "Spiritual health", "Practical healing", "Organized solitude"),
        soulPurpose = "To heal others through practical spiritual service and organized behind-scenes care",
        karmaLessons = listOf("Letting go of unconscious perfectionism", "Accepting imperfect healing", "Not worrying about everything", "Receiving spiritual care", "Rest as spiritual"),
        spiritualGifts = listOf("Practical healing power", "Spiritual health wisdom", "Service compassion", "Detail inner vision"),

        homeStyle = "Organized spiritual sanctuary, clean healing space, practical meditation area, quiet solitude",
        familyRole = "Hidden family healer, behind-scenes helper, spiritual health guide, quiet service provider",
        domesticNeeds = listOf("Perfect solitude space", "Organized meditation area", "Health spiritual environment", "Quiet healing sanctuary", "Practical alone space"),

        socialStyle = "Selectively social, serves quietly, practical spiritual connections, health-focused intimate circles",
        communicationStrengths = listOf("Healing communication", "Practical spiritual articulation", "Service expression", "Detail compassion"),
        networkingApproach = "Behind-scenes service networks, spiritual health connections, practical healing relationships",
        friendshipStyle = "Few deep friendships, serves quietly, practical spiritual bonds, health-focused healing connections"
    )
}
