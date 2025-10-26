package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Libra Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Libra: Cardinal Air - Harmonious, diplomatic, relationship-focused, aesthetic, balanced
 *
 * Moon in Libra = Needs harmony and partnership for emotional security, refined aesthetics
 */
object MoonInLibraAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> libra1stHouse()
            2 -> libra2ndHouse()
            3 -> libra3rdHouse()
            4 -> libra4thHouse()
            5 -> libra5thHouse()
            6 -> libra6thHouse()
            7 -> libra7thHouse()
            8 -> libra8thHouse()
            9 -> libra9thHouse()
            10 -> libra10thHouse()
            11 -> libra11thHouse()
            12 -> libra12thHouse()
            else -> null
        }
    }

    private fun libra1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 1,

        strengths = listOf("Diplomatic nature", "Emotional balance", "Social charm", "Aesthetic sensitivity", "Fair-mindedness"),
        challenges = listOf("Indecisiveness", "People-pleasing", "Avoiding conflict", "Emotional dependency on others"),
        motivations = listOf("Harmony", "Partnership", "Beauty", "Fairness"),
        talents = listOf("Reading social dynamics", "Creating peace", "Aesthetic judgment", "Emotional diplomacy"),
        coreTraits = listOf("Charming", "Balanced", "Relationship-oriented", "Aesthetically aware", "Diplomatic"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Identity centered on harmony, relationships, and aesthetic refinement",

        careerFields = listOf("Mediation", "Counseling", "Fashion", "Interior design", "Diplomacy", "HR consulting"),
        businessIdeas = listOf("Relationship coaching", "Event styling", "Aesthetic consulting", "Conflict resolution services", "Beauty curation", "Partnership facilitation"),
        workStyle = "Collaborative, needs harmonious environment, excels in partnerships",
        idealWorkEnvironment = "Beautiful, balanced, socially pleasant with collaborative teamwork",
        leadershipStyle = "Leads through diplomacy, consensus-building, and creating harmony",

        loveStyle = "Romantic, partnership-focused, needs emotional balance and harmony",
        romanticNeeds = listOf("Harmony", "Romance", "Aesthetic connection", "Partnership equality"),
        idealPartnerTraits = listOf("Diplomatic", "Aesthetically aware", "Balanced", "Romantic"),
        relationshipChallenges = listOf("Indecisiveness", "Avoiding necessary conflict", "Over-compromising"),
        dealbreakers = listOf("Rudeness", "Lack of romance", "Constant conflict", "Poor aesthetics")
    )

    private fun libra2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 2,

        strengths = listOf("Balanced finances", "Aesthetic value judgment", "Partnership resources", "Fair money practices", "Beauty investments"),
        challenges = listOf("Overspending on beauty", "Financial indecision", "Dependency on partner's money", "Impulse aesthetic purchases"),
        motivations = listOf("Financial harmony", "Beautiful possessions", "Shared resources", "Balanced income"),
        talents = listOf("Aesthetic investments", "Fair negotiations", "Partnership finances", "Beauty product curation"),
        coreTraits = listOf("Values beauty", "Financially diplomatic", "Partnership-oriented resources", "Aesthetic collector"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Emotional security through beauty, balance, and partnership resources",

        careerFields = listOf("Luxury sales", "Art dealing", "Financial mediation", "Beauty product consulting", "Partnership finance", "Aesthetic appraisal"),
        businessIdeas = listOf("Luxury curation service", "Beauty subscription box", "Art investment consulting", "Couples financial planning", "Aesthetic product line", "Fair trade boutique"),
        workStyle = "Values beautiful work environment, collaborative earning, balanced approach",
        idealWorkEnvironment = "Aesthetically pleasing, financially fair, partnership-based income",
        leadershipStyle = "Leads through fair resource distribution and aesthetic vision",

        loveStyle = "Shows love through gifts, sharing resources, creating beauty together",
        romanticNeeds = listOf("Shared finances", "Gift exchanges", "Beautiful experiences", "Financial partnership"),
        idealPartnerTraits = listOf("Financially balanced", "Generous", "Appreciates beauty", "Fair with money"),
        relationshipChallenges = listOf("Financial codependency", "Overspending to please", "Money indecision"),
        dealbreakers = listOf("Financial unfairness", "Stinginess", "No appreciation for beauty", "Selfish with resources")
    )

    private fun libra3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 3,

        strengths = listOf("Diplomatic communication", "Harmonious thinking", "Social learning", "Balanced perspective", "Aesthetic writing"),
        challenges = listOf("Indecisive thinking", "Avoiding difficult conversations", "Overthinking to please", "Analysis paralysis"),
        motivations = listOf("Harmonious dialogue", "Fair communication", "Beautiful expression", "Social connection"),
        talents = listOf("Diplomatic speech", "Aesthetic writing", "Social mediation", "Balanced perspective"),
        coreTraits = listOf("Polite communicator", "Fair-minded", "Socially aware", "Aesthetically expressive"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Emotional security through harmonious communication and social connections",

        careerFields = listOf("Writing", "Public relations", "Teaching diplomacy", "Social media management", "Aesthetic blogging", "Mediation"),
        businessIdeas = listOf("Communication coaching", "Aesthetic copywriting", "Social etiquette consulting", "Relationship newsletter", "Beautiful content creation", "Diplomatic training"),
        workStyle = "Collaborative communication, needs harmonious dialogue, balanced expression",
        idealWorkEnvironment = "Socially pleasant, beautiful workspace, collaborative communication",
        leadershipStyle = "Leads through diplomatic dialogue and balanced perspective",

        loveStyle = "Expresses love through beautiful words, balanced conversation, romantic texts",
        romanticNeeds = listOf("Good conversation", "Romantic communication", "Mental harmony", "Aesthetic expression"),
        idealPartnerTraits = listOf("Well-spoken", "Diplomatic", "Intellectually balanced", "Aesthetically expressive"),
        relationshipChallenges = listOf("Avoiding hard talks", "Saying what partner wants to hear", "Overthinking"),
        dealbreakers = listOf("Harsh communication", "Rudeness", "Closed-mindedness", "Ugly speech")
    )

    private fun libra4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 4,

        strengths = listOf("Harmonious home", "Aesthetic domestic space", "Family diplomacy", "Balanced nurturing", "Beautiful roots"),
        challenges = listOf("Avoiding family conflict", "Codependent home life", "Indecisive about home", "Over-decorating"),
        motivations = listOf("Beautiful home", "Family harmony", "Domestic peace", "Aesthetic roots"),
        talents = listOf("Home decoration", "Family mediation", "Creating harmony", "Domestic aesthetics"),
        coreTraits = listOf("Home decorator", "Family peacemaker", "Aesthetically rooted", "Harmonious nurturer"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Emotional security through beautiful, harmonious home and balanced family",

        careerFields = listOf("Interior design", "Home staging", "Family counseling", "Real estate aesthetics", "Domestic mediation", "Home decor"),
        businessIdeas = listOf("Home styling service", "Family harmony coaching", "Aesthetic home products", "Domestic mediation", "Beautiful nursery design", "Home peace consulting"),
        workStyle = "Works from beautiful home, needs harmonious base, domestic balance",
        idealWorkEnvironment = "Home-based if aesthetically pleasing, peaceful, balanced domestic life",
        leadershipStyle = "Leads family through harmony, creates beautiful domestic foundation",

        loveStyle = "Nurturing through beauty, creating harmonious home together, domestic romance",
        romanticNeeds = listOf("Beautiful shared home", "Domestic harmony", "Aesthetic living space", "Home partnership"),
        idealPartnerTraits = listOf("Home-loving", "Aesthetically aware", "Family-oriented", "Harmonious"),
        relationshipChallenges = listOf("Home codependency", "Avoiding family issues", "Domestic indecision"),
        dealbreakers = listOf("Messy living", "Domestic conflict", "No appreciation for home beauty", "Family disharmony")
    )

    private fun libra5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 5,

        strengths = listOf("Romantic creativity", "Aesthetic arts", "Harmonious self-expression", "Balanced play", "Beautiful children"),
        challenges = listOf("Indecisive creativity", "Romantic codependency", "Seeking validation through romance", "Over-romanticizing"),
        motivations = listOf("Romantic expression", "Artistic beauty", "Creative harmony", "Aesthetic pleasure"),
        talents = listOf("Romantic arts", "Beautiful creativity", "Harmonious play", "Aesthetic self-expression"),
        coreTraits = listOf("Romantic", "Artistically balanced", "Aesthetically playful", "Harmonious creator"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Emotional security through romance, aesthetic creativity, and harmonious pleasure",

        careerFields = listOf("Romantic arts", "Fashion design", "Wedding planning", "Aesthetic entertainment", "Children's beauty products", "Creative mediation"),
        businessIdeas = listOf("Wedding styling", "Romantic art", "Beauty content creation", "Aesthetic play products", "Romance coaching", "Creative partnership consulting"),
        workStyle = "Creative collaboration, needs aesthetic environment, romantic approach to work",
        idealWorkEnvironment = "Beautiful, creative, romantically inspiring, harmonious artistic space",
        leadershipStyle = "Leads through aesthetic vision and romantic inspiration",

        loveStyle = "Highly romantic, expresses love through beauty, creative romance, aesthetic dates",
        romanticNeeds = listOf("Romance", "Aesthetic dates", "Creative expression together", "Beautiful experiences"),
        idealPartnerTraits = listOf("Romantic", "Aesthetically creative", "Playful", "Artistically inclined"),
        relationshipChallenges = listOf("Romantic codependency", "Unrealistic romance expectations", "Over-idealization"),
        dealbreakers = listOf("No romance", "Lack of creativity", "Ugly aesthetics", "Anti-art attitude")
    )

    private fun libra6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 6,

        strengths = listOf("Balanced work habits", "Harmonious service", "Aesthetic health routines", "Collaborative work", "Beautiful wellness"),
        challenges = listOf("Work indecision", "Over-accommodating coworkers", "Health procrastination", "Routine imbalance"),
        motivations = listOf("Work harmony", "Beautiful routines", "Balanced health", "Aesthetic service"),
        talents = listOf("Workplace diplomacy", "Aesthetic wellness", "Harmonious service", "Balanced routines"),
        coreTraits = listOf("Diplomatic worker", "Aesthetically healthy", "Harmonious servant", "Balanced routines"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Emotional security through harmonious work, balanced health, aesthetic routines",

        careerFields = listOf("HR", "Workplace mediation", "Aesthetic wellness", "Beauty health services", "Collaborative work", "Service design"),
        businessIdeas = listOf("Workplace harmony consulting", "Aesthetic wellness coaching", "Beautiful routine planning", "Health mediation", "Beauty service business", "Work-life balance coaching"),
        workStyle = "Collaborative, needs harmonious colleagues, balanced workload, aesthetic workspace",
        idealWorkEnvironment = "Beautiful, balanced, collaborative, harmonious team dynamics",
        leadershipStyle = "Leads through workplace harmony and balanced service approach",

        loveStyle = "Shows love through acts of service, helping partner balance life, wellness together",
        romanticNeeds = listOf("Daily harmony", "Shared routines", "Wellness together", "Balanced partnership"),
        idealPartnerTraits = listOf("Health-conscious", "Balanced", "Service-oriented", "Harmonious daily life"),
        relationshipChallenges = listOf("Over-serving partner", "Losing self in routines", "Health codependency"),
        dealbreakers = listOf("Messy habits", "Work imbalance", "Unhealthy lifestyle", "No daily harmony")
    )

    private fun libra7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 7,

        strengths = listOf("Partnership excellence", "Relationship harmony", "Diplomatic contracts", "Balanced unions", "Aesthetic partnerships"),
        challenges = listOf("Emotional dependency on partner", "Identity loss in relationships", "Indecisive partnerships", "Avoiding solo life"),
        motivations = listOf("Perfect partnership", "Relationship harmony", "Balanced marriage", "Aesthetic union"),
        talents = listOf("Partnership building", "Relationship balance", "Diplomatic contracts", "Harmonious unions"),
        coreTraits = listOf("Partnership-focused", "Relationship-dependent", "Diplomatically married", "Harmoniously partnered"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Emotional security REQUIRES partnership, feels incomplete alone, thrives in balance",

        careerFields = listOf("Marriage counseling", "Partnership law", "Relationship coaching", "Wedding industry", "Couples therapy", "Diplomatic partnerships"),
        businessIdeas = listOf("Relationship coaching business", "Wedding planning", "Partnership consulting", "Couples workshops", "Marriage retreats", "Diplomatic mediation"),
        workStyle = "MUST work with partners, collaborative, needs relationship-based work",
        idealWorkEnvironment = "Partnership-based, collaborative, beautiful, relationship-focused business",
        leadershipStyle = "Co-leadership model, leads through partnership and balanced collaboration",

        loveStyle = "HIGHLY partnership-focused, romantic, needs constant companionship, emotionally dependent",
        romanticNeeds = listOf("Constant partnership", "Romantic balance", "Harmonious union", "Beautiful relationship"),
        idealPartnerTraits = listOf("Committed", "Harmonious", "Romantic", "Partnership-focused", "Balanced"),
        relationshipChallenges = listOf("Emotional dependency", "Identity loss", "Fear of being alone", "Over-compromising"),
        dealbreakers = listOf("Commitment-phobia", "Independence obsession", "Lack of romance", "Relationship imbalance")
    )

    private fun libra8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 8,

        strengths = listOf("Balanced transformation", "Aesthetic intimacy", "Fair shared resources", "Harmonious depth", "Beautiful rebirth"),
        challenges = listOf("Avoiding deep conflict", "Codependent intimacy", "Financial dependency on others", "Fear of transformation"),
        motivations = listOf("Harmonious transformation", "Shared resource balance", "Aesthetic depth", "Intimate partnership"),
        talents = listOf("Balanced psychology", "Fair inheritance handling", "Aesthetic transformation", "Harmonious intimacy"),
        coreTraits = listOf("Diplomatically deep", "Aesthetically intimate", "Balanced transformer", "Harmonious sharer"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotional security through balanced intimacy, shared resources, harmonious transformation",

        careerFields = listOf("Couples therapy", "Financial mediation", "Psychology", "Aesthetic transformation coaching", "Inheritance consulting", "Intimacy coaching"),
        businessIdeas = listOf("Intimacy coaching", "Shared resource consulting", "Transformation retreats", "Psychology practice", "Aesthetic healing", "Depth relationship coaching"),
        workStyle = "Deep partnerships, shared resources, collaborative transformation work",
        idealWorkEnvironment = "Intimate settings, shared resources, transformative yet harmonious",
        leadershipStyle = "Leads through deep partnership and balanced transformation",

        loveStyle = "Deep yet balanced intimacy, shares everything, emotionally and financially intertwined",
        romanticNeeds = listOf("Deep intimacy", "Shared resources", "Emotional depth", "Balanced transformation"),
        idealPartnerTraits = listOf("Emotionally deep", "Financially sharing", "Transformative", "Balanced intimacy"),
        relationshipChallenges = listOf("Codependent intimacy", "Financial dependency", "Avoiding necessary endings"),
        dealbreakers = listOf("Emotional shallowness", "Financial selfishness", "Refusing transformation", "Imbalanced sharing")
    )

    private fun libra9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 9,

        strengths = listOf("Philosophical balance", "Aesthetic expansion", "Harmonious beliefs", "Diplomatic learning", "Beautiful travel"),
        challenges = listOf("Indecisive beliefs", "Over-accommodating philosophies", "Avoiding strong stances", "Romantic idealization of travel"),
        motivations = listOf("Harmonious philosophy", "Aesthetic exploration", "Balanced beliefs", "Beautiful expansion"),
        talents = listOf("Diplomatic teaching", "Aesthetic travel", "Balanced philosophy", "Harmonious expansion"),
        coreTraits = listOf("Philosophically balanced", "Aesthetically expansive", "Harmoniously educated", "Diplomatically wise"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Emotional security through harmonious beliefs, beautiful travel, balanced philosophy",

        careerFields = listOf("Philosophy teaching", "Travel aesthetics", "Diplomatic education", "Cultural mediation", "Aesthetic publishing", "International relations"),
        businessIdeas = listOf("Aesthetic travel planning", "Philosophy coaching", "Cultural harmony consulting", "Beautiful education", "Diplomatic training", "International aesthetic business"),
        workStyle = "Collaborative learning, harmonious teaching, balanced exploration",
        idealWorkEnvironment = "Culturally diverse, aesthetically inspiring, philosophically balanced, beautiful",
        leadershipStyle = "Leads through balanced philosophy and aesthetic vision",

        loveStyle = "Romantic idealist, loves exploring beauty together, philosophical partnership",
        romanticNeeds = listOf("Shared beliefs", "Beautiful travel", "Philosophical harmony", "Aesthetic exploration"),
        idealPartnerTraits = listOf("Well-educated", "Culturally aware", "Philosophically balanced", "Travel-loving"),
        relationshipChallenges = listOf("Idealizing partner", "Avoiding belief conflicts", "Over-romanticizing expansion"),
        dealbreakers = listOf("Closed-mindedness", "No culture appreciation", "Refusal to explore", "Ugly worldview")
    )

    private fun libra10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 10,

        strengths = listOf("Diplomatic reputation", "Aesthetic career", "Harmonious leadership", "Balanced authority", "Beautiful public image"),
        challenges = listOf("Career indecision", "People-pleasing professionally", "Avoiding necessary professional conflict", "Image obsession"),
        motivations = listOf("Harmonious career", "Beautiful reputation", "Balanced success", "Aesthetic achievement"),
        talents = listOf("Diplomatic leadership", "Aesthetic branding", "Harmonious authority", "Balanced career"),
        coreTraits = listOf("Professionally diplomatic", "Aesthetically reputable", "Harmoniously successful", "Balanced leader"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Emotional security through harmonious career, beautiful public image, balanced success",

        careerFields = listOf("Public relations", "Aesthetic leadership", "Diplomatic careers", "Fashion industry", "Beauty executive", "Mediation authority"),
        businessIdeas = listOf("Branding agency", "Aesthetic consulting", "Diplomatic coaching", "Public image consulting", "Beautiful product line", "Harmony training business"),
        workStyle = "Collaborative leadership, needs harmonious team, aesthetic career path",
        idealWorkEnvironment = "Beautiful office, balanced authority, harmonious professional relationships",
        leadershipStyle = "Leads through diplomacy, consensus, aesthetic vision, and balanced approach",

        loveStyle = "Professional partnership, power couple dynamic, balanced career and love",
        romanticNeeds = listOf("Career support", "Public harmony", "Professional balance", "Aesthetic partnership"),
        idealPartnerTraits = listOf("Career-minded", "Publicly presentable", "Supportive", "Aesthetically successful"),
        relationshipChallenges = listOf("Career vs relationship balance", "Image obsession", "Professional codependency"),
        dealbreakers = listOf("Career sabotage", "Poor public image", "Professional imbalance", "Lack of ambition")
    )

    private fun libra11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 11,

        strengths = listOf("Harmonious friendships", "Aesthetic social causes", "Balanced groups", "Diplomatic networks", "Beautiful aspirations"),
        challenges = listOf("Over-accommodating friends", "Indecisive about goals", "Seeking validation from groups", "Aesthetic group pressure"),
        motivations = listOf("Harmonious friendships", "Beautiful future", "Balanced social causes", "Aesthetic aspirations"),
        talents = listOf("Social diplomacy", "Group harmony", "Aesthetic networking", "Balanced community building"),
        coreTraits = listOf("Socially harmonious", "Aesthetically aspirational", "Diplomatically friendly", "Balanced networker"),

        energyType = EnergyType.BALANCED,
        expressionStyle = "Emotional security through harmonious friendships, beautiful aspirations, balanced groups",

        careerFields = listOf("Social coordination", "Community mediation", "Aesthetic social causes", "Networking", "Group facilitation", "Friendship coaching"),
        businessIdeas = listOf("Social harmony events", "Aesthetic networking groups", "Friendship coaching", "Community building", "Beautiful social platforms", "Group mediation services"),
        workStyle = "Collaborative teams, harmonious networks, balanced group work",
        idealWorkEnvironment = "Socially pleasant, aesthetically inspiring, friendly, collaborative community",
        leadershipStyle = "Leads groups through harmony, diplomacy, and aesthetic vision",

        loveStyle = "Friends-to-lovers, romantic friendship, partnership within social circles",
        romanticNeeds = listOf("Social harmony", "Shared friend groups", "Beautiful aspirations together", "Balanced social life"),
        idealPartnerTraits = listOf("Socially harmonious", "Good with friends", "Aesthetically aware", "Group-oriented"),
        relationshipChallenges = listOf("Friend approval-seeking", "Social codependency", "Group vs couple balance"),
        dealbreakers = listOf("Social rudeness", "Friend conflicts", "No social awareness", "Ugly aspirations")
    )

    private fun libra12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Libra",
        houseNumber = 12,

        strengths = listOf("Spiritual balance", "Aesthetic healing", "Harmonious subconscious", "Diplomatic compassion", "Beautiful spirituality"),
        challenges = listOf("Hidden codependency", "Avoiding solo spiritual work", "Indecisive about spirituality", "Escapism through beauty"),
        motivations = listOf("Spiritual harmony", "Aesthetic transcendence", "Balanced healing", "Beautiful surrender"),
        talents = listOf("Spiritual diplomacy", "Aesthetic healing", "Harmonious compassion", "Balanced meditation"),
        coreTraits = listOf("Spiritually balanced", "Aesthetically healing", "Harmoniously compassionate", "Diplomatically spiritual"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through spiritual harmony, aesthetic healing, balanced transcendence",

        careerFields = listOf("Spiritual counseling", "Aesthetic healing", "Art therapy", "Meditation teaching", "Beautiful retreats", "Compassionate mediation"),
        businessIdeas = listOf("Spiritual retreat center", "Aesthetic healing practice", "Art therapy business", "Beautiful meditation spaces", "Harmony healing", "Compassionate coaching"),
        workStyle = "Behind-the-scenes harmony, aesthetic service, balanced spiritual work",
        idealWorkEnvironment = "Peaceful, beautiful, spiritually harmonious, compassionate setting",
        leadershipStyle = "Leads through spiritual diplomacy and aesthetic healing vision",

        loveStyle = "Spiritual partnership, aesthetic soul connection, compassionate love, transcendent romance",
        romanticNeeds = listOf("Spiritual harmony", "Aesthetic connection", "Compassionate understanding", "Transcendent love"),
        idealPartnerTraits = listOf("Spiritually aware", "Aesthetically sensitive", "Compassionate", "Harmoniously healing"),
        relationshipChallenges = listOf("Spiritual codependency", "Hidden relationship patterns", "Escapism together"),
        dealbreakers = listOf("Spiritual closed-mindedness", "No compassion", "Harsh reality focus", "Ugly spirituality")
    )
}
