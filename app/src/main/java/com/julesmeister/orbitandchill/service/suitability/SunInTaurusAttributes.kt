package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Sun in Taurus Placement Attributes
 *
 * Element: Earth (practical, grounded, material)
 * Quality: Fixed (stable, persistent, determined)
 * Energy: Passive/Receptive (steady, patient, absorbing)
 * Ruler: Venus (beauty, pleasure, values, sensuality)
 *
 * Core Themes:
 * - Stability and security seeking
 * - Sensual pleasure and comfort
 * - Material world mastery
 * - Patient, methodical approach
 * - Natural beauty appreciation
 * - Loyalty and dependability
 * - Resource building
 * - Quality over quantity
 *
 * Expression: Identity through stability, sensuality, material security,
 *            patient building, and appreciation of beauty and comfort
 */
object SunInTaurusAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> taurus1stHouse()
            2 -> taurus2ndHouse()
            3 -> taurus3rdHouse()
            4 -> taurus4thHouse()
            5 -> taurus5thHouse()
            6 -> taurus6thHouse()
            7 -> taurus7thHouse()
            8 -> taurus8thHouse()
            9 -> taurus9thHouse()
            10 -> taurus10thHouse()
            11 -> taurus11thHouse()
            12 -> taurus12thHouse()
            else -> null
        }
    }

    private fun taurus1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 1,

        strengths = listOf("Dependability", "Patience", "Sensual presence", "Stability", "Natural magnetism", "Resourcefulness"),
        challenges = listOf("Stubbornness", "Resistance to change", "Materialism", "Possessiveness", "Slow to start"),
        motivations = listOf("Security", "Comfort", "Beauty", "Stability", "Material success", "Sensual pleasure"),
        talents = listOf("Building lasting value", "Aesthetic sense", "Financial acumen", "Patience", "Loyalty"),
        coreTraits = listOf("Steady", "Sensual", "Practical", "Loyal", "Patient", "Grounded"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Calm, steady, sensual presence with natural magnetism and earthy charm",

        careerFields = listOf(
            "Banking/Finance", "Real estate", "Agriculture", "Culinary arts",
            "Beauty industry", "Interior design", "Luxury goods", "Investment management",
            "Architecture", "Landscaping", "Art dealing", "Fashion"
        ),
        businessIdeas = listOf(
            "Luxury product line",
            "Real estate investment company",
            "Gourmet food business",
            "High-end interior design",
            "Beauty/spa services",
            "Sustainable farming venture",
            "Art gallery or antiques",
            "Financial planning services"
        ),
        workStyle = "Methodical, patient, values quality and stability over speed",
        idealWorkEnvironment = "Beautiful, comfortable, stable with good compensation and benefits",
        leadershipStyle = "Calm, steady, leads by example through patience and reliability",

        loveStyle = "Loyal, sensual, shows love through physical affection and providing comfort",
        romanticNeeds = listOf("Physical affection", "Stability", "Loyalty", "Sensual connection", "Quality time"),
        idealPartnerTraits = listOf("Loyal", "Sensual", "Stable", "Appreciates beauty", "Financially responsible"),
        relationshipChallenges = listOf("Possessiveness", "Stubbornness", "Resistance to change", "Jealousy"),
        dealbreakers = listOf("Disloyalty", "Financial irresponsibility", "Instability", "Lack of physical affection"),

        moneyApproach = "Conservative, builds wealth slowly and steadily, values tangible assets",
        incomeStreams = listOf(
            "Stable salary", "Real estate income", "Investments",
            "Luxury goods sales", "Financial services", "Agriculture"
        ),
        spendingTendencies = "Invests in quality, comfort, beauty, and lasting value",
        wealthBuildingTips = listOf(
            "Invest in real estate and tangible assets",
            "Build passive income streams",
            "Focus on quality investments",
            "Leverage aesthetic sense for profit"
        ),

        learningStyle = "Hands-on, practical, learns through experience and repetition",
        educationApproach = "Prefers practical subjects with tangible applications",
        skillDevelopment = listOf("Financial literacy", "Aesthetic development", "Patience cultivation", "Resource management"),
        mentalStrengths = listOf("Practical thinking", "Long-term planning", "Value assessment", "Patience"),

        healthFocus = listOf("Throat", "Neck", "Thyroid", "Voice", "Metabolism"),
        wellnessActivities = listOf(
            "Yoga", "Nature walks", "Gardening", "Massage",
            "Swimming", "Tai chi", "Cooking healthy meals"
        ),
        stressManagement = "Physical comfort, nature time, good food, sensual pleasures",
        bodyAreas = listOf("Throat", "Neck", "Thyroid", "Lower jaw"),

        hobbySuggestions = listOf(
            "Gardening", "Cooking", "Art collecting", "Wine tasting",
            "Interior decorating", "Nature photography", "Ceramics", "Woodworking"
        ),
        creativeOutlets = listOf("Pottery", "Sculpture", "Cooking", "Interior design", "Gardening", "Music"),
        leisureActivities = listOf("Dining out", "Nature outings", "Art galleries", "Spa days", "Shopping"),

        lifeThemes = listOf("Stability", "Sensuality", "Material security", "Beauty", "Loyalty"),
        soulPurpose = "To create stability, appreciate beauty, and build lasting material security",
        karmaLessons = listOf("Flexibility", "Non-attachment", "Sharing resources", "Accepting change"),
        spiritualGifts = listOf("Grounding energy", "Manifestation power", "Connection to earth", "Patience"),

        homeStyle = "Comfortable, beautiful, filled with quality items and natural elements",
        familyRole = "The provider, stable foundation, creates comfort and security",
        domesticNeeds = listOf("Comfort", "Beauty", "Quality furnishings", "Good food", "Nature access"),

        socialStyle = "Warm but selective, values quality friendships over quantity",
        communicationStrengths = listOf("Calm voice", "Practical advice", "Loyalty", "Reliability"),
        networkingApproach = "Slow to connect but builds lasting, valuable relationships",
        friendshipStyle = "Loyal, dependable, shows care through practical support and presence"
    )

    private fun taurus2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 2,

        strengths = listOf("Wealth building mastery", "Financial stability", "Resource management", "Value creation", "Asset accumulation"),
        challenges = listOf("Over-attachment to possessions", "Materialism", "Hoarding tendencies", "Resistance to financial risk"),
        motivations = listOf("Financial security", "Building wealth", "Asset ownership", "Material comfort", "Financial independence"),
        talents = listOf("Money management", "Investment savvy", "Value assessment", "Resource building", "Financial patience"),
        coreTraits = listOf("Financially focused", "Security-oriented", "Resource builder", "Value-conscious", "Materially ambitious"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through financial stability, resource building, and material security (Taurus's domicile)",

        careerFields = listOf(
            "Investment banking", "Financial planning", "Real estate investing",
            "Wealth management", "Treasury management", "Asset management",
            "Luxury goods sales", "Valuation services", "Financial consulting"
        ),
        businessIdeas = listOf(
            "Investment firm",
            "Real estate portfolio",
            "Luxury resale business",
            "Financial advisory services",
            "Asset management company",
            "High-end product line",
            "Wealth coaching",
            "Property development"
        ),
        workStyle = "Financially motivated, builds career assets steadily, values compensation",
        idealWorkEnvironment = "High compensation, excellent benefits, financial growth potential",
        leadershipStyle = "Leads through financial wisdom and resource management excellence",

        loveStyle = "Shows love through gifts, providing security, and material generosity",
        romanticNeeds = listOf("Financial stability", "Material comfort", "Security", "Quality lifestyle", "Generosity"),
        idealPartnerTraits = listOf("Financially responsible", "Values quality", "Appreciates generosity", "Stable", "Success-oriented"),
        relationshipChallenges = listOf("Prioritizing money over connection", "Possessiveness", "Materialism in love"),
        dealbreakers = listOf("Financial irresponsibility", "Wastefulness", "Lack of ambition", "Poor values"),

        moneyApproach = "Natural wealth builder, conservative but effective, builds substantial assets",
        incomeStreams = listOf(
            "High salary", "Investment returns", "Real estate income",
            "Asset appreciation", "Dividend income", "Rental properties"
        ),
        spendingTendencies = "Invests in appreciating assets, quality possessions, and financial instruments",
        wealthBuildingTips = listOf(
            "This is your natural strength - trust your instincts",
            "Build diversified tangible asset portfolio",
            "Invest in real estate early and often",
            "Focus on wealth preservation and steady growth"
        ),

        learningStyle = "Financial education focus, learns value of investments and assets",
        educationApproach = "Finance, business, economics - practical money-focused education",
        skillDevelopment = listOf("Investment analysis", "Real estate expertise", "Financial planning", "Asset valuation"),
        mentalStrengths = listOf("Financial intelligence", "Value calculation", "Long-term thinking", "Risk assessment"),

        healthFocus = listOf("Throat health from financial stress", "Neck tension from security concerns"),
        wellnessActivities = listOf(
            "Yoga for release", "Massage for tension", "Nature walks for grounding",
            "Luxury spa treatments", "Stress-relief through comfort"
        ),
        stressManagement = "Financial planning, building savings, ensuring security, comfort activities",
        bodyAreas = listOf("Throat", "Neck", "Thyroid", "Voice"),

        hobbySuggestions = listOf(
            "Collecting valuable items", "Antique shopping", "Wine collecting",
            "Art investment", "Property viewing", "Financial podcasts", "Auction attending"
        ),
        creativeOutlets = listOf("Creating valuable products", "Restoration projects", "Investment portfolio as art"),
        leisureActivities = listOf("Shopping for quality", "Property tours", "Financial planning", "Luxury experiences"),

        lifeThemes = listOf("Wealth building", "Financial security", "Material mastery", "Value creation", "Asset accumulation"),
        soulPurpose = "To master material security and build lasting wealth and value",
        karmaLessons = listOf("Non-attachment to possessions", "Generosity", "Money isn't everything", "Spiritual values"),
        spiritualGifts = listOf("Manifestation mastery", "Abundance consciousness", "Earth magic", "Material wisdom"),

        homeStyle = "Filled with valuable possessions, quality furnishings, investment pieces",
        familyRole = "The financial provider, wealth builder, ensures material security",
        domesticNeeds = listOf("Financial security", "Quality possessions", "Valuable collections", "Comfort"),

        socialStyle = "Networks with successful people, values high-quality connections",
        communicationStrengths = listOf("Financial wisdom", "Value discussion", "Practical advice", "Resource sharing"),
        networkingApproach = "Builds relationships with financially successful people",
        friendshipStyle = "Generous with resources, values friends who appreciate quality"
    )

    private fun taurus3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 3,

        strengths = listOf("Practical communication", "Steady learning", "Reliable sibling/neighbor", "Grounded thinking", "Patient teacher"),
        challenges = listOf("Mental stubbornness", "Slow to learn new ideas", "Resistance to different viewpoints", "Fixed thinking"),
        motivations = listOf("Practical knowledge", "Comfortable local environment", "Stable relationships", "Tangible learning"),
        talents = listOf("Practical teaching", "Grounded communication", "Loyalty to siblings", "Sensible thinking"),
        coreTraits = listOf("Practical thinker", "Steady communicator", "Patient learner", "Fixed mindset", "Reliable"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through practical communication, steady learning, and grounded local connections",

        careerFields = listOf(
            "Practical writing", "Financial journalism", "Real estate sales",
            "Local business ownership", "Teaching practical skills", "Vocational training",
            "Agricultural communication", "Food writing", "Craft instruction"
        ),
        businessIdeas = listOf(
            "Local business blog",
            "Practical skills workshop",
            "Neighborhood real estate",
            "Food or craft blog",
            "Local tour guide service",
            "Practical education platform",
            "Community newsletter",
            "Skills teaching business"
        ),
        workStyle = "Methodical communicator, patient with details, values practical results",
        idealWorkEnvironment = "Comfortable local setting, stable routine, practical focus",
        leadershipStyle = "Leads through patient instruction and practical guidance",

        loveStyle = "Communicates love through practical gestures and consistent contact",
        romanticNeeds = listOf("Regular communication", "Practical support", "Nearby partner preferred", "Stable connection"),
        idealPartnerTraits = listOf("Good communicator", "Practical", "Patient", "Reliable", "Grounded"),
        relationshipChallenges = listOf("Stubbornness in discussions", "Resistance to partner's ideas", "Fixed opinions"),
        dealbreakers = listOf("Poor communication", "Flakiness", "Impracticality", "Intellectual arrogance"),

        moneyApproach = "Earns through communication, local business, practical teaching",
        incomeStreams = listOf(
            "Writing/blogging", "Teaching practical skills", "Local business",
            "Sales commissions", "Workshops", "Consulting"
        ),
        spendingTendencies = "Spends on books, courses, vehicles, local luxuries, communication devices",
        wealthBuildingTips = listOf(
            "Monetize practical knowledge",
            "Build local business network",
            "Invest in communication skills",
            "Create educational content"
        ),

        learningStyle = "Slow but thorough, hands-on practical learning, needs tangible results",
        educationApproach = "Vocational training, practical skills, prefers applied over theoretical",
        skillDevelopment = listOf("Practical communication", "Teaching skills", "Writing", "Sales", "Networking"),
        mentalStrengths = listOf("Practical thinking", "Patience with details", "Common sense", "Reliability"),

        healthFocus = listOf("Throat health", "Vocal strain from speaking", "Neck tension", "Nervous system"),
        wellnessActivities = listOf(
            "Walking in neighborhood", "Gentle yoga", "Nature talks with friends",
            "Journaling", "Voice care", "Neck exercises"
        ),
        stressManagement = "Talking with trusted friends, journaling, short nature breaks, comfort activities",
        bodyAreas = listOf("Throat", "Neck", "Shoulders", "Hands", "Lungs (3rd house)"),

        hobbySuggestions = listOf(
            "Writing", "Local exploring", "Gardening with siblings", "Cooking classes",
            "Craft workshops", "Book clubs", "Neighborhood walks", "Blogging"
        ),
        creativeOutlets = listOf("Practical writing", "Food blogging", "Craft instruction", "Local photography"),
        leisureActivities = listOf("Reading", "Local cafes", "Neighborhood events", "Sibling time", "Short trips"),

        lifeThemes = listOf("Practical communication", "Steady learning", "Local connections", "Grounded thinking"),
        soulPurpose = "To communicate practical wisdom and build stable local connections",
        karmaLessons = listOf("Mental flexibility", "Openness to new ideas", "Quick thinking", "Adaptability"),
        spiritualGifts = listOf("Grounding wisdom", "Practical teaching", "Reliable guidance", "Patient mentoring"),

        homeStyle = "Located in comfortable neighborhood, good communication setup, cozy study area",
        familyRole = "The practical sibling, reliable communicator, patient teacher in family",
        domesticNeeds = listOf("Good local area", "Comfortable workspace", "Quality communication tools"),

        socialStyle = "Prefers local, familiar social circles, values longtime neighbors and siblings",
        communicationStrengths = listOf("Practical advice", "Patient listening", "Reliable information", "Grounded perspective"),
        networkingApproach = "Builds local network slowly but surely, values familiar connections",
        friendshipStyle = "Loyal to local friends, enjoys regular nearby meetups, practical support"
    )

    private fun taurus4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 4,

        strengths = listOf("Home stability", "Family loyalty", "Property building", "Emotional groundedness", "Domestic comfort", "Real estate savvy"),
        challenges = listOf("Overly attached to home", "Resistance to moving", "Stubbornness with family", "Material focus in home"),
        motivations = listOf("Home ownership", "Family security", "Property investment", "Creating sanctuary", "Roots and stability"),
        talents = listOf("Home building", "Interior design", "Family provision", "Property management", "Creating comfort"),
        coreTraits = listOf("Home-centered", "Family provider", "Security-focused", "Property-oriented", "Domestic"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through home ownership, family stability, and creating beautiful domestic sanctuary",

        careerFields = listOf(
            "Real estate", "Interior design", "Property management",
            "Home staging", "Architecture", "Family business",
            "Hospitality", "Home products", "Property development", "Agriculture"
        ),
        businessIdeas = listOf(
            "Real estate investing",
            "Home staging business",
            "Interior design services",
            "Property management",
            "Home products line",
            "Boutique hotel",
            "Family farm or vineyard",
            "Renovation company"
        ),
        workStyle = "May work from home, values stability, builds career like building home",
        idealWorkEnvironment = "Home office or comfortable, stable workplace with family feel",
        leadershipStyle = "Nurturing but practical leader, provides stability and security",

        loveStyle = "Creates comfortable home, provides security, nests with partner",
        romanticNeeds = listOf("Home together", "Domestic comfort", "Family building", "Property ownership", "Stability"),
        idealPartnerTraits = listOf("Family-oriented", "Home-loving", "Stable", "Domestic", "Good provider"),
        relationshipChallenges = listOf("Over-focus on home vs romance", "Stubbornness about domestic matters", "Possessive of space"),
        dealbreakers = listOf("Home instability", "Resistance to settling down", "Poor domestic habits", "Disloyalty to family"),

        moneyApproach = "Invests heavily in real estate and home, builds family wealth",
        incomeStreams = listOf(
            "Real estate income", "Property appreciation", "Home-based business",
            "Family business", "Rental properties", "Agricultural income"
        ),
        spendingTendencies = "Invests in home, property, family security, quality furnishings",
        wealthBuildingTips = listOf(
            "Real estate is your wealth vehicle",
            "Buy property early and often",
            "Build passive rental income",
            "Invest in home improvements that appreciate"
        ),

        learningStyle = "Learns about home, family, property, roots - emotional learning needs comfort",
        educationApproach = "May study from home, family influence on education, practical home-related subjects",
        skillDevelopment = listOf("Real estate knowledge", "Interior design", "Property management", "Home skills", "Family dynamics"),
        mentalStrengths = listOf("Practical home intelligence", "Property assessment", "Family wisdom", "Emotional stability"),

        healthFocus = listOf("Emotional eating", "Comfort-seeking affecting health", "Digestive issues", "Breast health"),
        wellnessActivities = listOf(
            "Home yoga practice", "Gardening", "Home cooking",
            "Family walks", "Domestic activities as exercise", "Swimming"
        ),
        stressManagement = "Home comfort, family time, nesting, cooking, property improvement",
        bodyAreas = listOf("Chest", "Breasts", "Stomach (4th house)", "Throat (Taurus)"),

        hobbySuggestions = listOf(
            "Home decorating", "Gardening", "Cooking", "Property tours",
            "Family history", "Real estate browsing", "Renovation projects", "Hosting"
        ),
        creativeOutlets = listOf("Interior design", "Home crafts", "Gardening", "Cooking", "Property beautification"),
        leisureActivities = listOf("Home time", "Family gatherings", "Property viewing", "Nesting", "Domestic projects"),

        lifeThemes = listOf("Home ownership", "Family security", "Property building", "Domestic sanctuary", "Roots"),
        soulPurpose = "To create stable, beautiful home and family foundation",
        karmaLessons = listOf("Non-attachment to property", "Flexibility about location", "Emotional expression", "Letting family grow"),
        spiritualGifts = listOf("Grounding home energy", "Family stability", "Domestic wisdom", "Nurturing through provision"),

        homeStyle = "Beautiful, comfortable, high-quality furnishings, garden, investment property",
        familyRole = "The foundation, provider, creates material security and beautiful home",
        domesticNeeds = listOf("Ownership not renting", "Quality furnishings", "Garden space", "Beautiful surroundings", "Stability"),

        socialStyle = "Entertains at home, prefers familiar comfortable social settings",
        communicationStrengths = listOf("Practical family advice", "Real estate knowledge", "Domestic wisdom", "Loyalty"),
        networkingApproach = "Builds network through family, home-related activities, property circles",
        friendshipStyle = "Invites friends home, creates comfortable gathering space, loyal to old friends"
    )

    private fun taurus5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 5,

        strengths = listOf("Sensual creativity", "Patient with children", "Loyal romance", "Artistic talent", "Pleasure appreciation", "Steady joy"),
        challenges = listOf("Possessive in romance", "Resistance to playful spontaneity", "Materialistic pleasures", "Jealousy"),
        motivations = listOf("Sensual pleasure", "Creative expression", "Romantic stability", "Beautiful experiences", "Quality fun"),
        talents = listOf("Art creation", "Music", "Cooking", "Romance", "Entertaining", "Craftsmanship"),
        coreTraits = listOf("Sensually creative", "Romantic", "Pleasure-loving", "Artistic", "Loyal lover", "Patient parent"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through sensual creativity, loyal romance, and appreciation of beauty and pleasure",

        careerFields = listOf(
            "Arts", "Music", "Entertainment", "Fashion design",
            "Culinary arts", "Jewelry design", "Perfumery", "Beauty industry",
            "Children's products", "Luxury goods", "Creative direction", "Craftsmanship"
        ),
        businessIdeas = listOf(
            "Art studio or gallery",
            "Music production",
            "Gourmet food products",
            "Jewelry line",
            "Children's luxury goods",
            "Beauty product line",
            "Event planning (weddings)",
            "Craft workshop business"
        ),
        workStyle = "Creative yet practical, values quality output, steady artistic production",
        idealWorkEnvironment = "Beautiful, creative space with sensory pleasure and artistic freedom",
        leadershipStyle = "Leads creative teams with patience, appreciation, and quality focus",

        loveStyle = "Loyal, sensual, romantic, shows love through physical affection and gifts",
        romanticNeeds = listOf("Physical intimacy", "Loyalty", "Sensual connection", "Quality romance", "Stability in love"),
        idealPartnerTraits = listOf("Loyal", "Sensual", "Romantic", "Appreciates beauty", "Stable", "Affectionate"),
        relationshipChallenges = listOf("Possessiveness", "Jealousy", "Stubbornness in romance", "Over-attachment"),
        dealbreakers = listOf("Disloyalty", "Lack of affection", "Instability", "Flakiness", "Non-sensual"),

        moneyApproach = "Earns through creative work, art, entertainment, children, pleasure industries",
        incomeStreams = listOf(
            "Art sales", "Music royalties", "Entertainment",
            "Creative services", "Children's products", "Luxury goods", "Performances"
        ),
        spendingTendencies = "Spends on art supplies, romantic experiences, children, pleasure, quality entertainment",
        wealthBuildingTips = listOf(
            "Monetize artistic talents",
            "Build residual income from creative work",
            "Invest in beauty and luxury sectors",
            "Create quality products that last"
        ),

        learningStyle = "Learns through hands-on creative practice and sensory experience",
        educationApproach = "Arts education, creative fields, learns through pleasure and interest",
        skillDevelopment = listOf("Artistic techniques", "Music", "Craftsmanship", "Design", "Sensory refinement"),
        mentalStrengths = listOf("Aesthetic intelligence", "Creative patience", "Sensory awareness", "Artistic vision"),

        healthFocus = listOf("Throat and voice", "Indulgence in pleasures affecting health", "Neck tension"),
        wellnessActivities = listOf(
            "Dance", "Sensual yoga", "Swimming", "Nature walks",
            "Tai chi", "Singing", "Gentle sports", "Massage"
        ),
        stressManagement = "Creative expression, sensual pleasures, romance, art, music, good food",
        bodyAreas = listOf("Heart (5th house)", "Back", "Throat (Taurus)"),

        hobbySuggestions = listOf(
            "Painting", "Music", "Cooking", "Gardening", "Pottery",
            "Jewelry making", "Wine tasting", "Romance", "Theater", "Crafts"
        ),
        creativeOutlets = listOf("Visual arts", "Music", "Culinary arts", "Crafts", "Design", "Gardening", "Performance"),
        leisureActivities = listOf("Art galleries", "Concerts", "Fine dining", "Romance", "Creative projects", "Nature"),

        lifeThemes = listOf("Sensual creativity", "Loyal romance", "Artistic expression", "Pleasure", "Beauty creation"),
        soulPurpose = "To create beauty, experience sensual pleasure, and express through art",
        karmaLessons = listOf("Non-possessiveness in love", "Spontaneity", "Non-attachment to creations", "Sharing joy"),
        spiritualGifts = listOf("Creative manifestation", "Beauty channeling", "Sensual spirituality", "Artistic wisdom"),

        homeStyle = "Filled with art, music, beautiful objects, creative space, romantic atmosphere",
        familyRole = "The creative one, patient parent, romantic partner, pleasure provider",
        domesticNeeds = listOf("Creative studio space", "Beautiful surroundings", "Quality art supplies", "Romantic setting"),

        socialStyle = "Entertains with style, appreciates quality social experiences, loyal to romantic partner",
        communicationStrengths = listOf("Artistic expression", "Romantic communication", "Aesthetic discussion", "Patient with children"),
        networkingApproach = "Networks through arts community, creative circles, entertainment industry",
        friendshipStyle = "Loyal, creates beautiful experiences with friends, appreciates quality time"
    )

    private fun taurus6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 6,

        strengths = listOf("Steady work ethic", "Reliable employee", "Health consciousness", "Service quality", "Patient with routine", "Practical skills"),
        challenges = listOf("Stubbornness at work", "Resistance to new methods", "Overwork for security", "Comfort eating"),
        motivations = listOf("Job security", "Comfortable routine", "Health stability", "Quality service", "Financial reliability"),
        talents = listOf("Steady work production", "Practical service", "Health management", "Routine mastery", "Craftsmanship"),
        coreTraits = listOf("Hardworking", "Reliable", "Health-focused", "Service-oriented", "Methodical", "Practical"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through steady work, reliable service, and maintaining health and routines",

        careerFields = listOf(
            "Healthcare", "Nutrition", "Agriculture", "Banking",
            "Accounting", "Administration", "Quality control", "Massage therapy",
            "Veterinary", "Hospitality", "Food service", "Skilled trades"
        ),
        businessIdeas = listOf(
            "Health food business",
            "Wellness services",
            "Nutrition consulting",
            "Organic products",
            "Bookkeeping services",
            "Personal care services",
            "Pet care business",
            "Routine service company"
        ),
        workStyle = "Methodical, reliable, values stability and routine, patient with details",
        idealWorkEnvironment = "Stable, comfortable, good benefits, healthy workplace, steady routine",
        leadershipStyle = "Leads through example, reliability, and practical service excellence",

        loveStyle = "Shows love through service, cooking, health support, practical care",
        romanticNeeds = listOf("Practical support", "Health compatibility", "Shared routines", "Service exchange", "Stability"),
        idealPartnerTraits = listOf("Healthy", "Reliable", "Service-oriented", "Practical", "Good routines"),
        relationshipChallenges = listOf("Over-focus on service vs romance", "Critical of health habits", "Stubbornness about routines"),
        dealbreakers = listOf("Poor health habits", "Unreliability", "Laziness", "Disorganization", "Instability"),

        moneyApproach = "Earns through steady work, reliable service, health-related fields",
        incomeStreams = listOf(
            "Stable employment", "Health services", "Routine services",
            "Skilled trade work", "Agricultural income", "Food services"
        ),
        spendingTendencies = "Spends on health, food quality, work tools, comfortable routine items",
        wealthBuildingTips = listOf(
            "Build wealth through steady employment",
            "Invest in health-related businesses",
            "Side business in practical services",
            "Save consistently from reliable income"
        ),

        learningStyle = "Practical skill learning, health education, learns through routine practice",
        educationApproach = "Vocational training, health sciences, practical certifications, skill mastery",
        skillDevelopment = listOf("Job skills", "Health knowledge", "Practical techniques", "Routine optimization", "Service excellence"),
        mentalStrengths = listOf("Practical intelligence", "Detail focus", "Routine mastery", "Health awareness"),

        healthFocus = listOf("This is major focus - throat, neck, digestion, metabolism, weight management"),
        wellnessActivities = listOf(
            "Yoga", "Walking", "Gardening", "Meal prep",
            "Massage", "Nature exercise", "Steady workouts", "Stretching"
        ),
        stressManagement = "Routine maintenance, healthy eating, nature time, massage, comfortable environment",
        bodyAreas = listOf("Intestines (6th house)", "Digestion", "Throat", "Neck", "Metabolism"),

        hobbySuggestions = listOf(
            "Cooking", "Gardening", "Health research", "Meal planning",
            "Yoga", "Walking", "Crafts", "Pet care", "Organization"
        ),
        creativeOutlets = listOf("Cooking", "Gardening", "Crafts", "Practical arts", "Health content creation"),
        leisureActivities = listOf("Meal preparation", "Nature walks", "Health activities", "Routine hobbies", "Pet time"),

        lifeThemes = listOf("Steady work", "Health maintenance", "Reliable service", "Routine mastery", "Practical care"),
        soulPurpose = "To serve reliably, maintain health, and master practical routines",
        karmaLessons = listOf("Work-life balance", "Flexibility", "Self-care not just service", "Avoiding perfectionism"),
        spiritualGifts = listOf("Healing through service", "Grounding routines", "Body wisdom", "Practical devotion"),

        homeStyle = "Organized, healthy environment, comfortable routine spaces, quality kitchen",
        familyRole = "The reliable one, health maintainer, service provider, steady worker",
        domesticNeeds = listOf("Organized spaces", "Healthy kitchen", "Routine support", "Comfortable work area"),

        socialStyle = "Socializes around routines, health activities, work connections",
        communicationStrengths = listOf("Practical advice", "Health guidance", "Reliable information", "Service-focused"),
        networkingApproach = "Networks through work, health communities, service circles",
        friendshipStyle = "Shows friendship through practical help, service, and reliable presence"
    )

    private fun taurus7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 7,

        strengths = listOf("Partnership loyalty", "Relationship stability", "Committed partnerships", "Reliable partner", "Business savvy", "Long-term relationships"),
        challenges = listOf("Possessiveness", "Stubbornness with partner", "Materialism in relationships", "Resistance to compromise"),
        motivations = listOf("Stable partnership", "Committed relationship", "Business success", "Material security through union", "Loyal companionship"),
        talents = listOf("Long-term commitment", "Partnership building", "Business partnerships", "Relationship stability", "Practical collaboration"),
        coreTraits = listOf("Partnership-focused", "Loyal", "Committed", "Stable partner", "Practical in relationships"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through stable partnerships, loyal relationships, and committed unions",

        careerFields = listOf(
            "Partnership law", "Marriage counseling", "Business consulting",
            "Real estate partnerships", "Financial advising", "Contract law",
            "Mediation", "Luxury sales", "Wealth management", "Partnership consulting"
        ),
        businessIdeas = listOf(
            "Business partnership ventures",
            "Marriage/relationship services",
            "Luxury products for couples",
            "Partnership consulting",
            "Real estate partnership",
            "Financial planning for couples",
            "Wedding planning",
            "Relationship coaching"
        ),
        workStyle = "Works well in partnerships, values stable business relationships, reliable collaborator",
        idealWorkEnvironment = "Partnership or close collaboration, stable clients, long-term contracts",
        leadershipStyle = "Leads through stable partnerships, reliable collaboration, practical diplomacy",

        loveStyle = "Seeks committed, stable, long-term relationship, loyal partner, provides security",
        romanticNeeds = listOf("Commitment", "Loyalty", "Physical affection", "Material stability", "Long-term security"),
        idealPartnerTraits = listOf("Loyal", "Stable", "Sensual", "Financially responsible", "Committed", "Reliable"),
        relationshipChallenges = listOf("Possessiveness", "Stubbornness", "Materialistic expectations", "Resistance to change"),
        dealbreakers = listOf("Disloyalty", "Instability", "Financial irresponsibility", "Lack of commitment", "Flightiness"),

        moneyApproach = "Earns through partnerships, marriage, business collaboration, joint ventures",
        incomeStreams = listOf(
            "Business partnerships", "Partnership law", "Joint ventures",
            "Marriage assets", "Collaboration income", "Consulting"
        ),
        spendingTendencies = "Spends on partnership, relationship quality, joint assets, couple's luxuries",
        wealthBuildingTips = listOf(
            "Build wealth through partnerships",
            "Choose financially stable partner",
            "Joint investment ventures",
            "Leverage partnership for resources"
        ),

        learningStyle = "Learns through partnerships, relationship experience, collaborative study",
        educationApproach = "Partnership studies, relationship courses, business collaboration, practical learning with others",
        skillDevelopment = listOf("Partnership skills", "Collaboration", "Relationship stability", "Negotiation", "Commitment"),
        mentalStrengths = listOf("Partnership intelligence", "Stable thinking in relationships", "Practical collaboration", "Loyalty"),

        healthFocus = listOf("Kidneys (7th house)", "Lower back", "Throat (Taurus)", "Partnership stress"),
        wellnessActivities = listOf(
            "Couples yoga", "Partner workouts", "Dancing with partner",
            "Couples massage", "Walking together", "Shared wellness activities"
        ),
        stressManagement = "Partner time, relationship security, physical affection, stable connection",
        bodyAreas = listOf("Kidneys", "Lower back", "Skin", "Throat"),

        hobbySuggestions = listOf(
            "Couples activities", "Partner dancing", "Cooking together",
            "Relationship growth", "Partner art classes", "Joint investments", "Couple's travel"
        ),
        creativeOutlets = listOf("Collaborative art", "Couples projects", "Partnership creative ventures", "Joint creation"),
        leisureActivities = listOf("Quality time with partner", "Couples dining", "Shared hobbies", "Romantic getaways"),

        lifeThemes = listOf("Partnership loyalty", "Relationship stability", "Committed union", "Collaborative success"),
        soulPurpose = "To create stable, loyal, long-lasting partnerships and committed relationships",
        karmaLessons = listOf("Independence within relationship", "Flexibility with partner", "Non-possessiveness", "Compromise"),
        spiritualGifts = listOf("Partnership devotion", "Loyalty magic", "Relationship stability", "Commitment power"),

        homeStyle = "Shared with partner, comfortable couple's space, quality furnishings for two",
        familyRole = "The committed partner, stable spouse, loyal companion, partnership foundation",
        domesticNeeds = listOf("Partner presence", "Couple's comfort", "Shared luxury", "Relationship sanctuary"),

        socialStyle = "Socializes as couple, partnership-focused, loyal to partner's friends",
        communicationStrengths = listOf("Partnership communication", "Loyalty", "Practical relationship advice", "Stability"),
        networkingApproach = "Networks as partnership, values couple connections, business partnerships",
        friendshipStyle = "Loyal friend, often socializes with partner, values long-term friendships"
    )

    private fun taurus8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 8,

        strengths = listOf("Financial transformation mastery", "Resource management", "Steady through crisis", "Inheritance building", "Sexual loyalty", "Deep resource power"),
        challenges = listOf("Possessiveness over shared resources", "Resistance to financial transformation", "Stubborn about change", "Material attachment"),
        motivations = listOf("Shared wealth", "Financial security through others", "Inheritance", "Resource control", "Deep material power"),
        talents = listOf("Managing shared finances", "Investment savvy", "Inheritance wisdom", "Crisis stability", "Deep resource building"),
        coreTraits = listOf("Financially deep", "Resource powerful", "Transformation resistant", "Materially intense", "Loyal in depth"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through managing shared resources, financial transformation, and deep material security",

        careerFields = listOf(
            "Investment banking", "Estate planning", "Inheritance law",
            "Tax accounting", "Insurance", "Financial investigation", "Debt management",
            "Mortgages", "Venture capital", "Mergers & acquisitions", "Psychology of money"
        ),
        businessIdeas = listOf(
            "Estate planning services",
            "Inheritance consulting",
            "Tax preparation",
            "Investment management",
            "Debt consolidation",
            "Insurance brokerage",
            "Financial transformation coaching",
            "Merger consulting"
        ),
        workStyle = "Deep focus on finances, manages crisis well, patient with complex money matters",
        idealWorkEnvironment = "Behind-the-scenes finance, managing depth resources, crisis management",
        leadershipStyle = "Leads through financial crisis with stability and practical resource management",

        loveStyle = "Deeply loyal, sexually possessive, intense physical connection, shares resources",
        romanticNeeds = listOf("Deep intimacy", "Sexual loyalty", "Shared finances", "Material security", "Intense commitment"),
        idealPartnerTraits = listOf("Financially responsible", "Sexually loyal", "Deep", "Trustworthy with resources", "Committed"),
        relationshipChallenges = listOf("Possessiveness", "Jealousy", "Control over shared money", "Stubbornness in transformation"),
        dealbreakers = listOf("Financial betrayal", "Sexual disloyalty", "Wasteful spending", "Financial secrecy", "Resource hiding"),

        moneyApproach = "Gains through others' resources, inheritance, investments, shared finances, partner's money",
        incomeStreams = listOf(
            "Inheritance", "Investment returns", "Partner's income",
            "Shared business profits", "Insurance payouts", "Estate income", "Tax refunds"
        ),
        spendingTendencies = "Careful with shared money, invests in long-term security, manages joint finances conservatively",
        wealthBuildingTips = listOf(
            "Master shared finance management",
            "Invest inheritance wisely",
            "Partner with financially stable people",
            "Build estate for future generations"
        ),

        learningStyle = "Deep learning about finances, psychology, transformation - but resistant to change",
        educationApproach = "Finance, psychology, occult, depth subjects, practical transformation studies",
        skillDevelopment = listOf("Financial depth", "Crisis management", "Estate planning", "Psychology", "Resource transformation"),
        mentalStrengths = listOf("Deep financial intelligence", "Crisis stability", "Resource psychology", "Practical depth"),

        healthFocus = listOf("Reproductive health", "Throat (Taurus)", "Elimination", "Sexual health", "Metabolic transformation"),
        wellnessActivities = listOf(
            "Yoga", "Tantric practices", "Deep massage", "Nature grounding",
            "Swimming", "Kundalini work", "Physical therapy", "Healing touch"
        ),
        stressManagement = "Financial security, physical intimacy, nature grounding, resource control, stability",
        bodyAreas = listOf("Reproductive organs (8th house)", "Elimination system", "Throat", "Neck"),

        hobbySuggestions = listOf(
            "Financial research", "Psychology study", "Genealogy", "Estate planning",
            "Investment learning", "Deep gardening", "Occult studies", "Treasure hunting"
        ),
        creativeOutlets = listOf("Depth work", "Transformation art", "Psychology of creation", "Resource art"),
        leisureActivities = listOf("Financial planning", "Deep reading", "Intimate time", "Inheritance research"),

        lifeThemes = listOf("Shared resources", "Financial transformation", "Inheritance", "Deep material power", "Crisis stability"),
        soulPurpose = "To master shared resources, navigate financial transformation, and build lasting material legacy",
        karmaLessons = listOf("Non-attachment to inheritance", "Sharing power", "Embracing change", "Releasing control"),
        spiritualGifts = listOf("Financial alchemy", "Resource transformation", "Inheritance wisdom", "Material depth"),

        homeStyle = "Financed through others or inheritance, quality investment property, resource sanctuary",
        familyRole = "The inheritance manager, financial depth keeper, estate builder",
        domesticNeeds = listOf("Financial security", "Privacy", "Quality from shared resources", "Safe vault/storage"),

        socialStyle = "Private about finances, selective with whom to share resources, loyal in depth",
        communicationStrengths = listOf("Financial depth", "Practical transformation advice", "Resource wisdom", "Crisis calm"),
        networkingApproach = "Networks with financially powerful people, selective sharing, protective of resources",
        friendshipStyle = "Deeply loyal, shares resources carefully, long-term trust building"
    )

    private fun taurus9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 9,

        strengths = listOf("Practical philosophy", "Grounded spirituality", "Travel for pleasure", "Earthy wisdom", "Stable beliefs", "Sensual learning"),
        challenges = listOf("Resistance to new beliefs", "Stubborn philosophy", "Materialism in spirituality", "Fixed worldview"),
        motivations = listOf("Comfortable beliefs", "Practical wisdom", "Pleasure travel", "Material philosophy", "Grounded truth"),
        talents = listOf("Practical teaching", "Earthy wisdom", "Travel planning", "Grounded philosophy", "Nature spirituality"),
        coreTraits = listOf("Practical believer", "Grounded seeker", "Comfort traveler", "Stable philosophy", "Sensual learner"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through practical philosophy, grounded spirituality, and sensual learning experiences",

        careerFields = listOf(
            "Philosophy teaching", "Practical theology", "Travel industry",
            "Cultural agriculture", "Culinary tourism", "Nature education",
            "Sustainability consulting", "Environmental ethics", "Food anthropology"
        ),
        businessIdeas = listOf(
            "Luxury travel company",
            "Culinary tours",
            "Nature retreat center",
            "Practical philosophy courses",
            "Sustainable tourism",
            "Agricultural education",
            "Food & culture blog",
            "Eco-tourism business"
        ),
        workStyle = "Values practical knowledge, patient learner, prefers tangible results from education",
        idealWorkEnvironment = "Educational but practical, opportunity for comfortable travel, grounded culture work",
        leadershipStyle = "Teaches through practical wisdom, patient mentor, grounded spiritual guide",

        loveStyle = "Seeks partner with shared values, enjoys travel together, stable beliefs",
        romanticNeeds = listOf("Shared philosophy", "Travel compatibility", "Similar values", "Grounded spirituality", "Cultural appreciation"),
        idealPartnerTraits = listOf("Educated", "Well-traveled", "Practical wisdom", "Stable beliefs", "Cultural appreciation"),
        relationshipChallenges = listOf("Stubbornness about beliefs", "Resistance to partner's philosophy", "Fixed worldview"),
        dealbreakers = listOf("Incompatible values", "Impractical spirituality", "Constant travel instability", "Conflicting philosophy"),

        moneyApproach = "Earns through teaching, travel, philosophy, international business, education",
        incomeStreams = listOf(
            "Teaching", "Travel business", "Publishing", "International trade",
            "Educational services", "Cultural consulting", "Tourism"
        ),
        spendingTendencies = "Spends on travel, education, books, cultural experiences, comfortable learning",
        wealthBuildingTips = listOf(
            "Build business around travel or education",
            "Teach practical philosophy",
            "International business opportunities",
            "Cultural expertise monetization"
        ),

        learningStyle = "Learns through experience, practical application, travel, hands-on cultural immersion",
        educationApproach = "Higher education in practical fields, study abroad, experiential learning, cultural studies",
        skillDevelopment = listOf("Practical wisdom", "Cultural intelligence", "Teaching", "Philosophy", "Language through immersion"),
        mentalStrengths = listOf("Practical wisdom", "Grounded philosophy", "Cultural understanding", "Common sense ethics"),

        healthFocus = listOf("Hips and thighs (9th house)", "Throat (Taurus)", "Travel-related health", "Liver"),
        wellnessActivities = listOf(
            "Walking in nature", "Yoga", "Travel fitness", "Cultural movement practices",
            "Hiking", "Exploration walks", "Outdoor education"
        ),
        stressManagement = "Travel, nature time, learning new practical things, comfortable exploration",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Throat"),

        hobbySuggestions = listOf(
            "Travel", "Philosophy reading", "Cultural cooking", "Nature study",
            "Language learning", "Religious art", "Hiking", "Educational tours"
        ),
        creativeOutlets = listOf("Travel writing", "Cultural art", "Philosophy blogging", "Nature photography", "Food & culture"),
        leisureActivities = listOf("Comfortable travel", "Educational trips", "Cultural dining", "Nature retreats", "Learning"),

        lifeThemes = listOf("Practical wisdom", "Grounded spirituality", "Travel for pleasure", "Cultural appreciation", "Earthy philosophy"),
        soulPurpose = "To seek practical truth, teach grounded wisdom, and experience cultural beauty",
        karmaLessons = listOf("Openness to new beliefs", "Flexibility in philosophy", "Non-materialistic spirituality", "Abstract thinking"),
        spiritualGifts = listOf("Earth wisdom", "Practical spirituality", "Nature religion", "Grounded truth"),

        homeStyle = "Filled with travel treasures, cultural artifacts, books, comfortable learning spaces",
        familyRole = "The wise teacher, cultural bridge, grounded philosopher, travel planner",
        domesticNeeds = listOf("Library space", "Cultural decor", "Comfortable study area", "Travel memorabilia display"),

        socialStyle = "Shares wisdom, appreciates diverse cultures, enjoys educational social activities",
        communicationStrengths = listOf("Practical wisdom", "Cultural knowledge", "Patient teaching", "Grounded philosophy"),
        networkingApproach = "Networks through education, travel, cultural circles, philosophical communities",
        friendshipStyle = "Values friends with similar philosophy, enjoys cultural experiences together, shares wisdom"
    )

    private fun taurus10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 10,

        strengths = listOf("Career stability", "Professional reliability", "Reputation building", "Financial career success", "Patient ambition", "Quality work"),
        challenges = listOf("Resistance to career change", "Stubbornness with authority", "Slow career progress", "Materialistic ambition"),
        motivations = listOf("Professional security", "Material success", "Stable reputation", "Financial achievement", "Quality career"),
        talents = listOf("Building professional reputation", "Financial career mastery", "Patient career building", "Quality production"),
        coreTraits = listOf("Career-focused", "Professionally stable", "Reputation builder", "Ambitious for security", "Quality leader"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through stable career, financial professional success, and building quality reputation",

        careerFields = listOf(
            "Finance executive", "Real estate mogul", "Banking CEO",
            "Agricultural business", "Luxury brand executive", "Investment firm",
            "Art dealing", "Property development", "Restaurant empire", "Retail executive"
        ),
        businessIdeas = listOf(
            "Real estate empire",
            "Luxury brand",
            "Financial services firm",
            "High-end restaurant chain",
            "Property development company",
            "Investment firm",
            "Agricultural business",
            "Quality products company"
        ),
        workStyle = "Patient career builder, values stability and compensation, quality-focused professional",
        idealWorkEnvironment = "High-level stable position, excellent compensation, quality company, prestigious",
        leadershipStyle = "Calm, steady executive, leads through reliability and practical results",

        loveStyle = "Career important, seeks partner who respects ambition, provides stability",
        romanticNeeds = listOf("Understanding of career focus", "Status compatibility", "Material stability", "Respect for work"),
        idealPartnerTraits = listOf("Successful", "Stable", "Respects career", "Status-conscious", "Financially secure"),
        relationshipChallenges = listOf("Career over romance", "Workaholism", "Status focus", "Materialism"),
        dealbreakers = listOf("Career sabotage", "Financial irresponsibility", "Lack of ambition", "Instability"),

        moneyApproach = "Earns substantial income through career, builds wealth through professional success",
        incomeStreams = listOf(
            "Executive salary", "Business ownership", "Professional fees",
            "Real estate income", "Investment returns", "Board compensation"
        ),
        spendingTendencies = "Invests in professional image, quality items, status symbols, career advancement",
        wealthBuildingTips = listOf(
            "Build career in finance or real estate",
            "Patient professional advancement pays off",
            "Leverage reputation for income",
            "Invest career earnings in tangible assets"
        ),

        learningStyle = "Executive education, professional development, learns what advances career",
        educationApproach = "MBA, professional certifications, practical career-focused education",
        skillDevelopment = listOf("Executive presence", "Financial leadership", "Professional reputation", "Quality management"),
        mentalStrengths = listOf("Practical career intelligence", "Financial strategy", "Reputation awareness", "Patient planning"),

        healthFocus = listOf("Knees (10th house)", "Bones", "Throat (Taurus)", "Career stress"),
        wellnessActivities = listOf(
            "Executive fitness", "Yoga", "Massage", "Nature escapes",
            "Quality gym", "Professional wellness coaching", "Stress management"
        ),
        stressManagement = "Career success, financial security, quality leisure, comfortable environment, nature time",
        bodyAreas = listOf("Knees", "Bones", "Skin", "Throat"),

        hobbySuggestions = listOf(
            "Golf", "Fine dining", "Art collecting", "Real estate browsing",
            "Investment research", "Networking events", "Luxury travel", "Professional associations"
        ),
        creativeOutlets = listOf("Professional creativity", "Business building as art", "Quality product creation"),
        leisureActivities = listOf("Status activities", "Professional networking", "Luxury experiences", "Career advancement events"),

        lifeThemes = listOf("Career stability", "Professional success", "Reputation building", "Material achievement", "Quality leadership"),
        soulPurpose = "To build lasting professional success, stable reputation, and material career achievement",
        karmaLessons = listOf("Work-life balance", "Non-attachment to status", "Flexibility in career", "Values beyond money"),
        spiritualGifts = listOf("Manifestation through career", "Professional stability", "Reputation magic", "Material mastery"),

        homeStyle = "Status address, quality furnishings, professional entertaining space, executive comfort",
        familyRole = "The provider, successful professional, stable foundation, career role model",
        domesticNeeds = listOf("Status location", "Quality everything", "Professional home office", "Comfortable luxury"),

        socialStyle = "Professional networking, status-conscious socializing, quality connections",
        communicationStrengths = listOf("Professional communication", "Financial authority", "Reputation management", "Quality standards"),
        networkingApproach = "Networks with successful professionals, builds valuable career connections",
        friendshipStyle = "Befriends successful people, loyal to professional network, quality friendships"
    )

    private fun taurus11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 11,

        strengths = listOf("Loyal friendship", "Stable community", "Practical group goals", "Reliable friend", "Material group success", "Lasting networks"),
        challenges = listOf("Stubborn about group opinions", "Resistance to community change", "Materialism in friendships", "Fixed social circles"),
        motivations = listOf("Stable friendships", "Material group goals", "Comfortable community", "Lasting social success", "Security through friends"),
        talents = listOf("Building lasting friendships", "Practical community work", "Stable group projects", "Network loyalty"),
        coreTraits = listOf("Loyal friend", "Community builder", "Practical idealist", "Stable networker", "Group provider"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through loyal friendships, stable community, and practical group goals",

        careerFields = listOf(
            "Community development", "Social enterprises", "Group financial planning",
            "Cooperative businesses", "Community banking", "Nonprofit finance",
            "Alumni relations", "Membership organizations", "Community real estate"
        ),
        businessIdeas = listOf(
            "Cooperative business",
            "Community investment group",
            "Social club or society",
            "Group buying cooperative",
            "Community garden business",
            "Alumni network services",
            "Crowdfunding platform",
            "Community real estate"
        ),
        workStyle = "Works well in stable teams, values group loyalty, practical collaborator",
        idealWorkEnvironment = "Team-based, stable community, practical group goals, loyal coworkers",
        leadershipStyle = "Leads groups through patience, practical goals, and reliable presence",

        loveStyle = "Seeks partner who fits friend group, values social stability, loyalty",
        romanticNeeds = listOf("Friendship foundation", "Social compatibility", "Group acceptance", "Stable social life"),
        idealPartnerTraits = listOf("Good with friends", "Socially stable", "Loyal", "Group-oriented", "Practical"),
        relationshipChallenges = listOf("Friends over romance", "Social stubbornness", "Fixed social expectations"),
        dealbreakers = listOf("Disloyalty to friends", "Social instability", "Rejection of friend group", "Flaky socializing"),

        moneyApproach = "Earns through networks, group ventures, community business, crowdfunding",
        incomeStreams = listOf(
            "Group business ventures", "Community enterprises", "Network marketing",
            "Crowdfunding", "Cooperative income", "Social enterprises", "Membership fees"
        ),
        spendingTendencies = "Spends on friends, group activities, community causes, social comfort",
        wealthBuildingTips = listOf(
            "Build wealth through network",
            "Group investment opportunities",
            "Community business ventures",
            "Leverage loyal friendships"
        ),

        learningStyle = "Learns in stable groups, practical community education, peer learning",
        educationApproach = "Group study, community college, practical workshops, learning with friends",
        skillDevelopment = listOf("Network building", "Group facilitation", "Community organizing", "Practical collaboration"),
        mentalStrengths = listOf("Practical group intelligence", "Loyalty thinking", "Community wisdom", "Network awareness"),

        healthFocus = listOf("Ankles (11th house)", "Circulation", "Throat (Taurus)", "Social stress"),
        wellnessActivities = listOf(
            "Group yoga", "Walking clubs", "Community gardens",
            "Team sports", "Group hiking", "Social fitness", "Friend activities"
        ),
        stressManagement = "Friend time, community involvement, group activities, social stability",
        bodyAreas = listOf("Ankles", "Calves", "Circulatory system", "Throat"),

        hobbySuggestions = listOf(
            "Friend gatherings", "Community volunteering", "Group cooking", "Social clubs",
            "Cooperative projects", "Alumni events", "Network building", "Group travel"
        ),
        creativeOutlets = listOf("Community art", "Group projects", "Social enterprises", "Collaborative creation"),
        leisureActivities = listOf("Friend dinners", "Group outings", "Community events", "Social gatherings", "Club meetings"),

        lifeThemes = listOf("Loyal friendship", "Community stability", "Practical idealism", "Group provision", "Social security"),
        soulPurpose = "To build lasting friendships, stable community, and practical group success",
        karmaLessons = listOf("Social flexibility", "Accepting diverse friends", "Releasing fixed groups", "Individual identity"),
        spiritualGifts = listOf("Friendship loyalty", "Community grounding", "Group stability", "Social manifestation"),

        homeStyle = "Open to friends, comfortable gathering space, community-minded, quality entertaining",
        familyRole = "The social connector, loyal friend, community builder, group organizer",
        domesticNeeds = listOf("Space for gatherings", "Comfortable hospitality", "Friend welcome", "Quality entertainment areas"),

        socialStyle = "Loyal to longtime friends, prefers stable social circle, quality friendships",
        communicationStrengths = listOf("Loyalty", "Practical group advice", "Community wisdom", "Reliable friendship"),
        networkingApproach = "Builds lasting network slowly, values quality connections, loyal to groups",
        friendshipStyle = "Extremely loyal, longtime friends, prefers stable social circle, shows care through provision"
    )

    private fun taurus12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Taurus",
        houseNumber = 12,

        strengths = listOf("Grounded spirituality", "Material intuition", "Healing through nature", "Hidden resources", "Practical compassion", "Subconscious stability"),
        challenges = listOf("Hidden materialism", "Secret possessiveness", "Unconscious stubbornness", "Comfort escapism", "Hidden resistance to change"),
        motivations = listOf("Spiritual security", "Hidden wealth", "Private comfort", "Subconscious peace", "Mystical grounding"),
        talents = listOf("Intuitive finances", "Grounding healing", "Nature spirituality", "Material meditation", "Hidden resource finding"),
        coreTraits = listOf("Privately stable", "Spiritually grounded", "Hidden strength", "Intuitively practical", "Mystically earthy"),

        energyType = EnergyType.PASSIVE,
        expressionStyle = "Identity through grounded spirituality, hidden resources, and subconscious material wisdom",

        careerFields = listOf(
            "Spiritual counseling", "Art therapy", "Music healing", "Hospice care",
            "Retreat management", "Meditation teaching", "Nature therapy", "Energy healing",
            "Charitable finance", "Hospital administration", "Prison gardening", "Spiritual massage"
        ),
        businessIdeas = listOf(
            "Spiritual retreat center",
            "Nature healing sanctuary",
            "Art therapy practice",
            "Meditation studio",
            "Healing garden business",
            "Charitable foundation",
            "Holistic spa",
            "Spiritual products"
        ),
        workStyle = "Behind-the-scenes stability, private work, healing through practical service",
        idealWorkEnvironment = "Private, peaceful, healing spaces, comfortable solitude, spiritual work",
        leadershipStyle = "Leads through quiet strength, grounded spirituality, practical compassion",

        loveStyle = "Private affection, seeks spiritual connection, secret romantic, needs alone time",
        romanticNeeds = listOf("Spiritual connection", "Privacy", "Emotional security", "Peaceful relationship", "Hidden depths"),
        idealPartnerTraits = listOf("Spiritually grounded", "Respects privacy", "Peaceful", "Intuitive", "Compassionate"),
        relationshipChallenges = listOf("Hidden possessiveness", "Secret stubbornness", "Need for solitude", "Escapist tendencies"),
        dealbreakers = listOf("Spiritual incompatibility", "Drama", "Invasion of privacy", "Lack of depth", "Instability"),

        moneyApproach = "Hidden wealth, intuitive finances, earns through spiritual work, inheritance, behind-the-scenes",
        incomeStreams = listOf(
            "Healing work", "Spiritual services", "Retreat income",
            "Charitable work compensation", "Hidden assets", "Passive income", "Inheritance"
        ),
        spendingTendencies = "Spends on spiritual development, privacy, comfort, healing, charitable giving",
        wealthBuildingTips = listOf(
            "Trust material intuition",
            "Build passive income streams",
            "Healing work can be profitable",
            "Hidden resources will emerge"
        ),

        learningStyle = "Intuitive learning, studies spirituality, learns through solitude and nature",
        educationApproach = "Spiritual studies, healing arts, psychology, art, music, private learning",
        skillDevelopment = listOf("Spiritual practices", "Healing arts", "Intuition", "Meditation", "Grounding techniques"),
        mentalStrengths = listOf("Material intuition", "Subconscious wisdom", "Practical spirituality", "Grounded mysticism"),

        healthFocus = listOf("Feet (12th house)", "Lymphatic system", "Throat (Taurus)", "Psychosomatic issues", "Comfort addictions"),
        wellnessActivities = listOf(
            "Meditation", "Yoga", "Nature walks", "Grounding practices",
            "Massage", "Energy healing", "Foot reflexology", "Spiritual bathing"
        ),
        stressManagement = "Solitude, nature time, spiritual practices, comfort, grounding, privacy",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Throat"),

        hobbySuggestions = listOf(
            "Meditation", "Spiritual study", "Nature solitude", "Gardening alone",
            "Art therapy", "Music meditation", "Barefoot walking", "Contemplation", "Spiritual reading"
        ),
        creativeOutlets = listOf("Spiritual art", "Meditative music", "Nature photography", "Intuitive creation", "Healing crafts"),
        leisureActivities = listOf("Solitude in nature", "Spiritual retreats", "Private time", "Meditation", "Healing activities"),

        lifeThemes = listOf("Grounded spirituality", "Hidden resources", "Practical mysticism", "Healing service", "Subconscious stability"),
        soulPurpose = "To ground spiritual energy, heal through nature, and manifest material intuition",
        karmaLessons = listOf("Releasing material attachment", "Surrendering control", "Trusting universe", "Spiritual non-materialism"),
        spiritualGifts = listOf("Earth magic", "Grounding power", "Material intuition", "Nature mysticism", "Healing presence"),

        homeStyle = "Private sanctuary, spiritual space, nature elements, comfortable solitude, healing environment",
        familyRole = "The private one, spiritual foundation, quiet strength, hidden provider",
        domesticNeeds = listOf("Privacy", "Peaceful environment", "Nature access", "Meditation space", "Comfortable solitude"),

        socialStyle = "Private, selective, prefers solitude or small spiritual circles",
        communicationStrengths = listOf("Spiritual wisdom", "Grounded guidance", "Quiet strength", "Practical compassion"),
        networkingApproach = "Spiritual communities, healing circles, private connections, intuitive networking",
        friendshipStyle = "Few close spiritual friends, values depth over quantity, private loyalty"
    )
}
