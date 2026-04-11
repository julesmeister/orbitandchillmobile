package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.service.career.CareerEnvironmentConstants.CAREER_WORK_ENVIRONMENT
import com.julesmeister.orbitandchill.service.career.CareerEnvironmentConstants.CareerEnvironment

/**
 * Maps specific careers to their parent categories for penalty propagation.
 * This allows penalties defined for broad categories (e.g., "Engineering")
 * to apply to all specific careers under that category (e.g., "Software Engineer", "Civil Engineer").
 */
internal object CareerPenaltyMappings {

    /**
     * Reverse mapping: specific career -> parent category
     * Built from SPECIFIC_CAREER_MAPPINGS
     */
    private val SPECIFIC_TO_PARENT_MAP: Map<String, String> = buildMap {
        CareerConstants.SPECIFIC_CAREER_MAPPINGS.forEach { (parent, specifics) ->
            specifics.forEach { specific ->
                put(specific, parent)
            }
        }
    }

    /**
     * Keywords to detect career categories from specific career names.
     * Used when explicit mapping doesn't exist.
     */
    private val CAREER_CATEGORY_KEYWORDS = mapOf(
        // Technology / Engineering
        "Engineer" to "Engineering",
        "Developer" to "Technology",
        "Programmer" to "Technology",
        "Technician" to "Tech",
        "Analyst" to "Analytics",
        "Data" to "Analytics",
        "IT " to "Tech",
        "Software" to "Technology",
        "Systems" to "Technology",

        // Business / Finance
        "Manager" to "Management",
        "Accountant" to "Finance",
        "Finance" to "Finance",
        "Banking" to "Finance",
        "Investment" to "Finance",
        "Sales" to "Sales",
        "Marketing" to "Marketing",
        "Business" to "Corporate",

        // Healthcare
        "Doctor" to "Medicine",
        "Physician" to "Medicine",
        "Nurse" to "Nursing",
        "Surgeon" to "Surgery",
        "Therapist" to "Healing",
        "Dentist" to "Healthcare",
        "Pharmacist" to "Healthcare",
        "Medical" to "Healthcare",

        // Creative
        "Designer" to "Design",
        "Artist" to "Arts",
        "Writer" to "Writing",
        "Creator" to "Content Creation",
        "Musician" to "Music",
        "Film" to "Film",
        "Photographer" to "Arts",

        // Education
        "Teacher" to "Teaching",
        "Educator" to "Teaching",
        "Professor" to "Higher Education",
        "Trainer" to "Teaching",

        // Service / Care
        "Counselor" to "Counseling",
        "Coach" to "Coaching",
        "Social Worker" to "Social Work",
        "Caregiver" to "Nurturing Professions",
        "Therapist" to "Psychology",
        "Psychologist" to "Psychology",

        // Law / Government
        "Lawyer" to "Law",
        "Attorney" to "Law",
        "Legal" to "Law",
        "Diplomat" to "Diplomacy",
        "Policy" to "Government",

        // Research / Science
        "Scientist" to "Science",
        "Researcher" to "Research",
        "Lab" to "Science",
        "Academic" to "Higher Education",

        // Trades / Practical
        "Architect" to "Architecture",
        "Construction" to "Construction",
        "Contractor" to "Construction",

        // Media / Communication
        "Journalist" to "Communications",
        "PR " to "Public Relations",
        "Communications" to "Communications",
        "Editor" to "Publishing",
        "Publisher" to "Publishing",

        // Independent / Freelance
        "Freelancer" to "Entrepreneurship",
        "Consultant" to "Consulting",
        "Entrepreneur" to "Entrepreneurship",
        "Founder" to "Entrepreneurship",

        // Service Industry
        "Hospitality" to "Hospitality",
        "Chef" to "Food Industry",
        "Restaurant" to "Food Industry",
        "Event" to "Event Planning",
        "Travel" to "Travel",

        // Support / Admin
        "Administrative" to "Administration",
        "Assistant" to "Corporate",
        "Coordinator" to "Corporate",
        "Operations" to "Corporate",
        "HR " to "Human Resources",
        "Recruiter" to "Human Resources",

        // Specialties
        "Insurance" to "Insurance",
        "Real Estate" to "Real Estate",
        "Aviation" to "Aviation",
        "Military" to "Military",
        "Sports" to "Sports",
        "Fashion" to "Fashion",
        "Beauty" to "Beauty"
    )

    /**
     * Career groups for environment detection (when no parent category found).
     * These are used as fallback for specific careers not in the main mappings.
     */
    private val RIGID_9TO5_CAREERS = setOf(
        "Manager", "Accountant", "Administrator", "Coordinator",
        "Nurse", "Physician", "Surgeon", "Educator", "Teacher",
        "Lawyer", "Engineer", "Analyst", "Office", "Banker",
        "Corporate", "Executive", "Director" // Management roles
    )

    private val ROUTINE_HEAVY_CAREERS = setOf(
        "Accountant", "Bookkeeper", "Auditor", "Data Entry",
        "Quality Assurance", "QA ", "Tester", "Inspector",
        "Researcher", "Scientist", "Lab ", "Analyst"
    )

    private val MICROMANAGEMENT_CAREERS = setOf(
        "Call Center", "Customer Service", "Support Agent",
        "Retail", "Cashier", "Food Service", "Waiter", "Server",
        "Nurse" // Hospital nursing often has strict protocols
    )

    private val COMPETITIVE_CAREERS = setOf(
        "Sales", "Broker", "Trader", "Investment", "Real Estate",
        "Recruiter", "Attorney", "Litigation", "Sports",
        "Competitive", "Professional Athlete"
    )

    private val HIGH_CONFLICT_CAREERS = setOf(
        "Negotiation", "Litigation", "Crisis", "Emergency",
        "Security", "Military", "Police", "Detective",
        "Collection", "Debt", "Investigator"
    )

    private val DETAIL_ORIENTED_CAREERS = setOf(
        "Accountant", "Auditor", "Engineer", "Architect",
        "Surgeon", "Anesthesiologist", "Pharmacist", "Lab ",
        "QA ", "Quality", "Editor", "Proofreader", "Tax ",
        "Compliance", "Auditor", "Inspector"
    )

    private val DATA_HEAVY_CAREES = setOf(
        "Data Analyst", "Data Scientist", "Statistician",
        "Actuary", "Quant", "Financial Analyst", "Researcher",
        "Scientist", "Business Intelligence", "BI ",
        "Database", "Analytics"
    )

    private val COLLABORATIVE_CAREERS = setOf(
        "HR ", "Human Resources", "Social Worker", "Counselor",
        "Therapist", "Teacher", "Nurse", "Caregiver",
        "Team Lead", "Scrum Master", "Product Manager",
        "Project Manager", "Coordinator", "Facilitator"
    )

    /**
     * Get the career environment for a specific career,
     * looking up parent category if needed.
     */
    fun getCareerEnvironment(career: String): CareerEnvironment {
        // First try direct lookup
        CAREER_WORK_ENVIRONMENT[career]?.let { return it }

        // Try parent category lookup
        val parentCategory = findParentCategory(career)
        if (parentCategory != null) {
            CAREER_WORK_ENVIRONMENT[parentCategory]?.let { return it }
        }

        // Fallback: infer from keywords
        return inferEnvironmentFromKeywords(career)
    }

    /**
     * Find the parent category for a specific career.
     */
    private fun findParentCategory(career: String): String? {
        // Try exact match in reverse mapping
        SPECIFIC_TO_PARENT_MAP[career]?.let { return it }

        // Try keyword matching
        CAREER_CATEGORY_KEYWORDS.forEach { (keyword, category) ->
            if (career.contains(keyword, ignoreCase = true)) {
                return category
            }
        }

        return null
    }

    /**
     * Infer environment from career name keywords when no parent found.
     */
    private fun inferEnvironmentFromKeywords(career: String): CareerEnvironment {
        val normalized = career.lowercase()

        return CareerEnvironment(
            rigid9to5 = RIGID_9TO5_CAREERS.any { normalized.contains(it.lowercase()) },
            routineHeavy = ROUTINE_HEAVY_CAREERS.any { normalized.contains(it.lowercase()) },
            micromanagement = MICROMANAGEMENT_CAREERS.any { normalized.contains(it.lowercase()) },
            detailOriented = DETAIL_ORIENTED_CAREERS.any { normalized.contains(it.lowercase()) },
            dataHeavy = DATA_HEAVY_CAREES.any { normalized.contains(it.lowercase()) },
            competitive = COMPETITIVE_CAREERS.any { normalized.contains(it.lowercase()) },
            aggressive = HIGH_CONFLICT_CAREERS.any { normalized.contains(it.lowercase()) },
            collaborative = COLLABORATIVE_CAREERS.any { normalized.contains(it.lowercase()) },
            highConflict = HIGH_CONFLICT_CAREERS.any { normalized.contains(it.lowercase()) }
        )
    }

    /**
     * Check if a specific career would be penalized by a given environment trait.
     * Useful for logging/debugging.
     */
    fun wouldBePenalized(career: String, trait: String): Boolean {
        val env = getCareerEnvironment(career)
        return when (trait.lowercase()) {
            "rigid9to5", "rigid" -> env.rigid9to5
            "routine", "routineheavy" -> env.routineHeavy
            "micro", "micromanagement" -> env.micromanagement
            "detail", "detailoriented" -> env.detailOriented
            "data", "dataheavy" -> env.dataHeavy
            "competitive" -> env.competitive
            "aggressive" -> env.aggressive
            "collaborative" -> env.collaborative
            "conflict", "highconflict" -> env.highConflict
            else -> false
        }
    }
}
