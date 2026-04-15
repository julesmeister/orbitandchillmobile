package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.ChartAspect

/**
 * Aspect Archetype Models
 *
 * Data classes and enums for archetype detection system
 */

/**
 * Detected archetype with its strength and contributing aspects
 */
data class DetectedArchetype(
    val name: String,
    val category: ArchetypeCategory,
    val description: String,
    val score: Int,
    val matchingAspects: List<ChartAspect>,
    val contributingPatterns: List<String>
)

/**
 * Archetype categories for organization
 */
enum class ArchetypeCategory {
    CREATIVE,           // Artist, Musician, Writer
    INTELLECTUAL,      // Scientist, Teacher, Analyst
    LEADERSHIP,        // CEO, Politician, Commander
    HEALING,           // Doctor, Therapist, Healer
    CHALLENGING,       // Scammer, Manipulator, Rebel
    SPIRITUAL,         // Mystic, Psychic, Guru
    TECHNICAL,         // Engineer, Innovator, Programmer
    SOCIAL,            // Diplomat, Connector, Influencer
    ATHLETIC,          // Athlete, Warrior, Competitor
    BUSINESS           // Entrepreneur, Sales, Strategist
}

/**
 * Aspect pattern definition for archetype matching
 */
data class ArchetypeAspectPattern(
    val planet1: String,
    val planet2: String,
    val aspectTypes: List<String>,
    val weight: Int
)

/**
 * Archetype definition with all its patterns
 */
data class ArchetypeDefinition(
    val name: String,
    val category: ArchetypeCategory,
    val description: String,
    val patterns: List<ArchetypeAspectPattern>,
    val signSpecificDescriptions: Map<String, String> = emptyMap() // sign -> additional description
)
