#!/usr/bin/env python3
"""
Batch Attribute Generator for Orbit & Chill Mobile

This script generates PlacementAttributes for Moon/Mercury/Venus in efficient batches.
Instead of 12 separate API calls per sign, it generates all 12 houses in one call.

Usage:
    python batch_generate_attributes.py moon libra
    python batch_generate_attributes.py mercury aries
"""

import sys
import json

def generate_batch_prompt(planet: str, sign: str) -> str:
    """
    Generate a highly compressed prompt that produces all 12 house variations
    in a single API call.
    """

    # Planet meanings
    planet_meanings = {
        "moon": "Emotions, instincts, subconscious, mother, nurturing, habits, comfort, emotional needs",
        "mercury": "Communication, thinking, learning, siblings, short trips, daily interactions, mental processes",
        "venus": "Love, beauty, values, money, pleasure, relationships, aesthetics, what you attract",
        "mars": "Action, energy, drive, sexuality, anger, courage, competition, how you assert yourself"
    }

    # Sign qualities (brief)
    sign_qualities = {
        "aries": "Cardinal Fire - Bold, pioneering, assertive, independent, courageous",
        "taurus": "Fixed Earth - Stable, sensual, practical, persistent, comfort-loving",
        "gemini": "Mutable Air - Curious, communicative, adaptable, intellectual, versatile",
        "cancer": "Cardinal Water - Nurturing, protective, emotional, intuitive, home-loving",
        "leo": "Fixed Fire - Creative, dramatic, confident, generous, leadership-oriented",
        "virgo": "Mutable Earth - Analytical, practical, service-oriented, detail-focused, health-conscious",
        "libra": "Cardinal Air - Harmonious, diplomatic, relationship-focused, aesthetic, balanced",
        "scorpio": "Fixed Water - Intense, transformative, deep, powerful, investigative",
        "sagittarius": "Mutable Fire - Expansive, philosophical, adventurous, optimistic, freedom-loving",
        "capricorn": "Cardinal Earth - Ambitious, disciplined, responsible, structured, authoritative",
        "aquarius": "Fixed Air - Innovative, humanitarian, independent, unconventional, future-oriented",
        "pisces": "Mutable Water - Intuitive, compassionate, dreamy, spiritual, creative"
    }

    # House meanings (brief)
    house_meanings = {
        1: "Self, identity, appearance, how you come across",
        2: "Money, values, possessions, self-worth, resources",
        3: "Communication, siblings, learning, short trips, neighbors",
        4: "Home, family, roots, private life, emotional foundation",
        5: "Creativity, romance, children, self-expression, fun",
        6: "Work, health, daily routines, service, habits",
        7: "Partnerships, marriage, one-on-one relationships, contracts",
        8: "Transformation, shared resources, intimacy, psychology, death/rebirth",
        9: "Philosophy, higher education, travel, beliefs, expansion",
        10: "Career, public image, authority, achievements, reputation",
        11: "Groups, friendships, social causes, hopes, aspirations",
        12: "Spirituality, subconscious, hidden matters, isolation, service"
    }

    planet_desc = planet_meanings.get(planet.lower(), "")
    sign_desc = sign_qualities.get(sign.lower(), "")

    prompt = f"""Generate PlacementAttributes for {planet.upper()} in {sign.upper()} for ALL 12 houses.

{planet.upper()} = {planet_desc}
{sign.upper()} = {sign_desc}

For EACH house (1-12), provide COMPACT data in this EXACT JSON format:

{{
  "house": 1,
  "strengths": ["trait1", "trait2", "trait3", "trait4", "trait5"],
  "challenges": ["challenge1", "challenge2", "challenge3", "challenge4"],
  "motivations": ["motivation1", "motivation2", "motivation3"],
  "talents": ["talent1", "talent2", "talent3"],
  "coreTraits": ["trait1", "trait2", "trait3", "trait4"],
  "energyType": "ACTIVE/PASSIVE/BALANCED/DYNAMIC/INTENSE/GENTLE",
  "expressionStyle": "One sentence describing how {planet} in {sign} expresses in this house area",
  "careerFields": ["field1", "field2", "field3", "field4", "field5", "field6"],
  "businessIdeas": ["idea1", "idea2", "idea3", "idea4", "idea5", "idea6"],
  "workStyle": "One sentence",
  "idealWorkEnvironment": "One sentence",
  "leadershipStyle": "One sentence",
  "loveStyle": "One sentence",
  "romanticNeeds": ["need1", "need2", "need3", "need4"],
  "idealPartnerTraits": ["trait1", "trait2", "trait3", "trait4"],
  "relationshipChallenges": ["challenge1", "challenge2", "challenge3"],
  "dealbreakers": ["breaker1", "breaker2", "breaker3"]
}}

House contexts:
1st: {house_meanings[1]}
2nd: {house_meanings[2]}
3rd: {house_meanings[3]}
4th: {house_meanings[4]}
5th: {house_meanings[5]}
6th: {house_meanings[6]}
7th: {house_meanings[7]}
8th: {house_meanings[8]}
9th: {house_meanings[9]}
10th: {house_meanings[10]}
11th: {house_meanings[11]}
12th: {house_meanings[12]}

Return ONLY a JSON array of 12 objects, one per house. NO markdown, NO explanations, JUST the JSON array.
Keep text concise - each field should be SHORT and actionable.
"""

    return prompt

def generate_kotlin_file(planet: str, sign: str, data: list) -> str:
    """
    Generate the Kotlin file content from the JSON data.
    """

    planet_cap = planet.capitalize()
    sign_cap = sign.capitalize()

    # Planet meanings for comment
    planet_meanings = {
        "moon": "Emotions, instincts, subconscious, mother, nurturing, habits, comfort",
        "mercury": "Communication, thinking, learning, siblings, short trips, daily interactions",
        "venus": "Love, beauty, values, money, pleasure, relationships, aesthetics",
        "mars": "Action, energy, drive, sexuality, anger, courage, competition"
    }

    sign_qualities = {
        "aries": "Cardinal Fire - Bold, pioneering, assertive, independent, courageous",
        "taurus": "Fixed Earth - Stable, sensual, practical, persistent, comfort-loving",
        "gemini": "Mutable Air - Curious, communicative, adaptable, intellectual, versatile",
        "cancer": "Cardinal Water - Nurturing, protective, emotional, intuitive, home-loving",
        "leo": "Fixed Fire - Creative, dramatic, confident, generous, leadership-oriented",
        "virgo": "Mutable Earth - Analytical, practical, service-oriented, detail-focused, health-conscious",
        "libra": "Cardinal Air - Harmonious, diplomatic, relationship-focused, aesthetic, balanced",
        "scorpio": "Fixed Water - Intense, transformative, deep, powerful, investigative",
        "sagittarius": "Mutable Fire - Expansive, philosophical, adventurous, optimistic, freedom-loving",
        "capricorn": "Cardinal Earth - Ambitious, disciplined, responsible, structured, authoritative",
        "aquarius": "Fixed Air - Innovative, humanitarian, independent, unconventional, future-oriented",
        "pisces": "Mutable Water - Intuitive, compassionate, dreamy, spiritual, creative"
    }

    kotlin_code = f"""package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * {planet_cap} in {sign_cap} Attributes
 *
 * {planet_cap} represents: {planet_meanings.get(planet.lower(), "")}
 * {sign_cap}: {sign_qualities.get(sign.lower(), "")}
 *
 * {planet_cap} in {sign_cap} = Combined expression
 */
object {planet_cap}In{sign_cap}Attributes {{

    fun getAttributes(house: Int): PlacementAttributes? {{
        return when (house) {{
            1 -> {sign.lower()}1stHouse()
            2 -> {sign.lower()}2ndHouse()
            3 -> {sign.lower()}3rdHouse()
            4 -> {sign.lower()}4thHouse()
            5 -> {sign.lower()}5thHouse()
            6 -> {sign.lower()}6thHouse()
            7 -> {sign.lower()}7thHouse()
            8 -> {sign.lower()}8thHouse()
            9 -> {sign.lower()}9thHouse()
            10 -> {sign.lower()}10thHouse()
            11 -> {sign.lower()}11thHouse()
            12 -> {sign.lower()}12thHouse()
            else -> null
        }}
    }}
"""

    # Generate each house function
    for house_data in data:
        house_num = house_data['house']
        ordinal = get_ordinal(house_num)

        kotlin_code += f"""
    private fun {sign.lower()}{ordinal}House() = PlacementAttributes(
        planetName = "{planet_cap}",
        signName = "{sign_cap}",
        houseNumber = {house_num},

        strengths = listOf({format_list(house_data.get('strengths', []))}),
        challenges = listOf({format_list(house_data.get('challenges', []))}),
        motivations = listOf({format_list(house_data.get('motivations', []))}),
        talents = listOf({format_list(house_data.get('talents', []))}),
        coreTraits = listOf({format_list(house_data.get('coreTraits', []))}),

        energyType = EnergyType.{house_data.get('energyType', 'BALANCED')},
        expressionStyle = "{house_data.get('expressionStyle', '')}",

        careerFields = listOf({format_list(house_data.get('careerFields', []))}),
        businessIdeas = listOf({format_list(house_data.get('businessIdeas', []))}),
        workStyle = "{house_data.get('workStyle', '')}",
        idealWorkEnvironment = "{house_data.get('idealWorkEnvironment', '')}",
        leadershipStyle = "{house_data.get('leadershipStyle', '')}",

        loveStyle = "{house_data.get('loveStyle', '')}",
        romanticNeeds = listOf({format_list(house_data.get('romanticNeeds', []))}),
        idealPartnerTraits = listOf({format_list(house_data.get('idealPartnerTraits', []))}),
        relationshipChallenges = listOf({format_list(house_data.get('relationshipChallenges', []))}),
        dealbreakers = listOf({format_list(house_data.get('dealbreakers', []))})
    )
"""

    kotlin_code += "}\n"
    return kotlin_code

def format_list(items: list) -> str:
    """Format a Python list as Kotlin list items"""
    if not items:
        return ""
    return ", ".join([f'"{item}"' for item in items])

def get_ordinal(num: int) -> str:
    """Convert house number to ordinal (1st, 2nd, 3rd, etc.)"""
    ordinals = {
        1: "1st", 2: "2nd", 3: "3rd", 4: "4th", 5: "5th", 6: "6th",
        7: "7th", 8: "8th", 9: "9th", 10: "10th", 11: "11th", 12: "12th"
    }
    return ordinals.get(num, f"{num}th")

def main():
    if len(sys.argv) < 3:
        print("Usage: python batch_generate_attributes.py <planet> <sign>")
        print("Example: python batch_generate_attributes.py moon libra")
        print("\nPlanets: moon, mercury, venus, mars")
        print("Signs: aries, taurus, gemini, cancer, leo, virgo, libra, scorpio, sagittarius, capricorn, aquarius, pisces")
        sys.exit(1)

    planet = sys.argv[1].lower()
    sign = sys.argv[2].lower()

    valid_planets = ["moon", "mercury", "venus", "mars"]
    valid_signs = ["aries", "taurus", "gemini", "cancer", "leo", "virgo",
                   "libra", "scorpio", "sagittarius", "capricorn", "aquarius", "pisces"]

    if planet not in valid_planets:
        print(f"Error: Invalid planet '{planet}'. Must be one of: {', '.join(valid_planets)}")
        sys.exit(1)

    if sign not in valid_signs:
        print(f"Error: Invalid sign '{sign}'. Must be one of: {', '.join(valid_signs)}")
        sys.exit(1)

    # Generate the prompt
    prompt = generate_batch_prompt(planet, sign)

    print("=" * 80)
    print(f"BATCH PROMPT FOR {planet.upper()} IN {sign.upper()}")
    print("=" * 80)
    print(prompt)
    print("=" * 80)
    print("\nCopy the above prompt to Claude/ChatGPT to generate the JSON data.")
    print("Then paste the JSON response below and press Ctrl+D (Unix) or Ctrl+Z (Windows):")
    print("=" * 80)

    # Read JSON response from stdin
    try:
        json_input = sys.stdin.read()
        data = json.loads(json_input)

        if not isinstance(data, list) or len(data) != 12:
            print("Error: Expected a JSON array with exactly 12 objects")
            sys.exit(1)

        # Generate Kotlin file
        kotlin_code = generate_kotlin_file(planet, sign, data)

        # Write to file
        output_file = f"{planet.capitalize()}In{sign.capitalize()}Attributes.kt"
        with open(output_file, 'w', encoding='utf-8') as f:
            f.write(kotlin_code)

        print(f"\n✅ Successfully generated: {output_file}")
        print(f"📁 Move this file to: app/src/main/java/com/julesmeister/orbitandchill/service/suitability/")

    except json.JSONDecodeError as e:
        print(f"Error parsing JSON: {e}")
        sys.exit(1)
    except KeyboardInterrupt:
        print("\n\nCancelled by user")
        sys.exit(1)

if __name__ == "__main__":
    main()
