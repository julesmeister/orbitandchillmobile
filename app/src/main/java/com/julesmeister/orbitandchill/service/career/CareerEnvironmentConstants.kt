package com.julesmeister.orbitandchill.service.career

internal object CareerEnvironmentConstants {

    // Career work environment characteristics - for sign conflict detection
    val CAREER_WORK_ENVIRONMENT = mapOf(
        // Rigid 9-5, corporate, routine-heavy careers
        "Corporate" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = true),
        "Administration" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Finance" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Accounting" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Management" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Quality Assurance" to CareerEnvironment(rigid9to5 = false, routineHeavy = true, micromanagement = false),
        "Project Management" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),

        // Flexible, independent careers
        "Entrepreneurship" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Creator" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Writer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Artist" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Designer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Freelancer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Consulting" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Coaching" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Counseling" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),

        // Gig economy / variable
        "Real Estate Professional" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Sales Representative" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Travel" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Gaming" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Event Planning" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),

        // Consolidated specific careers - Rigid/Traditional (Earth signs prefer, Fire/Air/Water may conflict)
        "Manager" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Accountant" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Architect" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Surgeon" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = true),
        "Physician" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = true),
        "Nurse" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = true),
        "Educator" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Lawyer" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Engineer" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Scientist" to CareerEnvironment(rigid9to5 = false, routineHeavy = true, micromanagement = false),
        "Researcher" to CareerEnvironment(rigid9to5 = false, routineHeavy = true, micromanagement = false),
        "Analyst" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Administrator" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = true),
        "Insurance Agent" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Marketer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),

        // Consolidated specific careers - Flexible/Independent (Fire/Air/Water prefer, Earth may conflict)
        "Creator" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Writer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Artist" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Designer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Coach" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Counselor" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Freelancer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Entrepreneur" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Consultant" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "PR Specialist" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Communications Specialist" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Creative Lead" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false)
    )

    data class CareerEnvironment(
        val rigid9to5: Boolean,
        val routineHeavy: Boolean,
        val micromanagement: Boolean,
        val detailOriented: Boolean = false,
        val dataHeavy: Boolean = false,
        val competitive: Boolean = false,
        val aggressive: Boolean = false,
        val collaborative: Boolean = false,
        val highConflict: Boolean = false
    )
}
