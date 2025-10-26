# Batch Attribute Generation Guide

## Overview

This guide helps you generate PlacementAttributes for Moon/Mercury/Venus **12x faster and cheaper** than before.

**Old way:** 12 separate prompts per sign = 12 API calls
**New way:** 1 prompt for all 12 houses = 1 API call

**Savings:** ~90% reduction in tokens and cost

---

## Missing Attributes Status

### Moon (7/12 complete)
- ✅ Aries
- ✅ Taurus
- ✅ Gemini
- ✅ Cancer
- ✅ Leo
- ✅ Virgo
- ✅ Scorpio
- ❌ **Libra** (NEED)
- ❌ **Sagittarius** (NEED)
- ❌ **Capricorn** (NEED)
- ❌ **Aquarius** (NEED)
- ❌ **Pisces** (NEED)

### Mercury (0/12 complete)
- ❌ All 12 signs needed

---

## Step-by-Step Instructions

### Step 1: Choose What to Generate

Pick a planet and sign you need:
- Example: Moon in Libra
- Example: Mercury in Aries

### Step 2: Copy the Batch Prompt

See prompts below for each planet type.

### Step 3: Run the Prompt in Claude/ChatGPT

Paste the prompt, get back a JSON array with 12 house objects.

### Step 4: Convert JSON to Kotlin

Use the Python script:
```bash
python batch_generate_attributes.py moon libra
# Paste the JSON response
# Press Ctrl+Z then Enter (Windows) or Ctrl+D (Mac/Linux)
```

### Step 5: Move the File

Move the generated `.kt` file to:
```
app/src/main/java/com/julesmeister/orbitandchill/service/suitability/
```

### Step 6: Update CombinedInterpretationService

Add the import and case in `CombinedInterpretationService.kt`

---

## Batch Prompt Templates

### For Moon in [SIGN]

```
Generate PlacementAttributes for MOON in [SIGN] for ALL 12 houses.

MOON = Emotions, instincts, subconscious, mother, nurturing, habits, comfort, emotional needs
[SIGN] = [Sign qualities - see below]

For EACH house (1-12), provide COMPACT data in this EXACT JSON format:

{
  "house": 1,
  "strengths": ["trait1", "trait2", "trait3", "trait4", "trait5"],
  "challenges": ["challenge1", "challenge2", "challenge3", "challenge4"],
  "motivations": ["motivation1", "motivation2", "motivation3"],
  "talents": ["talent1", "talent2", "talent3"],
  "coreTraits": ["trait1", "trait2", "trait3", "trait4"],
  "energyType": "ACTIVE/PASSIVE/BALANCED/DYNAMIC/INTENSE/GENTLE",
  "expressionStyle": "One sentence describing how Moon in [SIGN] expresses in this house area",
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
}

House contexts:
1st: Self, identity, appearance, how you come across
2nd: Money, values, possessions, self-worth, resources
3rd: Communication, siblings, learning, short trips, neighbors
4th: Home, family, roots, private life, emotional foundation
5th: Creativity, romance, children, self-expression, fun
6th: Work, health, daily routines, service, habits
7th: Partnerships, marriage, one-on-one relationships, contracts
8th: Transformation, shared resources, intimacy, psychology, death/rebirth
9th: Philosophy, higher education, travel, beliefs, expansion
10th: Career, public image, authority, achievements, reputation
11th: Groups, friendships, social causes, hopes, aspirations
12th: Spirituality, subconscious, hidden matters, isolation, service

Return ONLY a JSON array of 12 objects, one per house. NO markdown, NO explanations, JUST the JSON array.
Keep text concise - each field should be SHORT and actionable.
```

### For Mercury in [SIGN]

```
Generate PlacementAttributes for MERCURY in [SIGN] for ALL 12 houses.

MERCURY = Communication, thinking, learning, siblings, short trips, daily interactions, mental processes
[SIGN] = [Sign qualities - see below]

[Use same JSON format as Moon template above]
```

---

## Sign Qualities Reference

Replace `[SIGN]` with one of these:

- **Aries**: Cardinal Fire - Bold, pioneering, assertive, independent, courageous
- **Taurus**: Fixed Earth - Stable, sensual, practical, persistent, comfort-loving
- **Gemini**: Mutable Air - Curious, communicative, adaptable, intellectual, versatile
- **Cancer**: Cardinal Water - Nurturing, protective, emotional, intuitive, home-loving
- **Leo**: Fixed Fire - Creative, dramatic, confident, generous, leadership-oriented
- **Virgo**: Mutable Earth - Analytical, practical, service-oriented, detail-focused, health-conscious
- **Libra**: Cardinal Air - Harmonious, diplomatic, relationship-focused, aesthetic, balanced
- **Scorpio**: Fixed Water - Intense, transformative, deep, powerful, investigative
- **Sagittarius**: Mutable Fire - Expansive, philosophical, adventurous, optimistic, freedom-loving
- **Capricorn**: Cardinal Earth - Ambitious, disciplined, responsible, structured, authoritative
- **Aquarius**: Fixed Air - Innovative, humanitarian, independent, unconventional, future-oriented
- **Pisces**: Mutable Water - Intuitive, compassionate, dreamy, spiritual, creative

---

## Example: Generate Moon in Libra

1. Copy the Moon template above
2. Replace `[SIGN]` with "LIBRA" and the qualities: "Cardinal Air - Harmonious, diplomatic, relationship-focused, aesthetic, balanced"
3. Paste into Claude and get JSON response
4. Save JSON to a file or copy it
5. Run: `python batch_generate_attributes.py moon libra`
6. Paste the JSON when prompted
7. Move the generated `MoonInLibraAttributes.kt` file

---

## Cost Comparison

**Old Method (per sign):**
- 12 individual prompts × ~1000 tokens each = ~12,000 tokens
- 12 individual responses × ~1500 tokens each = ~18,000 tokens
- **Total: ~30,000 tokens per sign**

**New Method (per sign):**
- 1 batch prompt = ~1500 tokens
- 1 batch response = ~3000 tokens
- **Total: ~4,500 tokens per sign**

**Savings: 85% reduction in tokens!**

For 5 remaining Moon signs + 12 Mercury signs = 17 signs total:
- Old: 510,000 tokens
- New: 76,500 tokens
- **You save ~430,000 tokens!**

---

## Tips for Best Results

1. **Be specific about brevity** - The prompt asks for SHORT text to keep file sizes manageable
2. **Validate JSON** - Use jsonlint.com to check the response before feeding to script
3. **Review before committing** - Quickly scan the generated file for quality
4. **Keep pattern consistent** - Use same prompt style for all signs to maintain consistency
5. **Do one at a time** - Generate, review, commit, then next sign

---

## Troubleshooting

**Q: JSON parsing error?**
A: Make sure you copied ONLY the JSON array, no markdown code fences or explanations

**Q: Script not found?**
A: Run from `orbitandchillmobile/scripts/` directory

**Q: Output looks wrong?**
A: Check that the AI didn't add markdown formatting. The response should start with `[` and end with `]`

**Q: Want to skip Python script?**
A: You can manually create the Kotlin file by copying the pattern from existing files

---

## Next: Update CombinedInterpretationService

After generating Moon files, update `CombinedInterpretationService.kt`:

```kotlin
// Add imports at top
import com.julesmeister.orbitandchill.service.suitability.MoonInLibraAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInSagittariusAttributes
// ... etc

// Add to getMoonAttributes function
private fun getMoonAttributes(sign: String, house: Int): PlacementAttributes? {
    return when (sign) {
        "aries" -> MoonInAriesAttributes.getAttributes(house)
        "taurus" -> MoonInTaurusAttributes.getAttributes(house)
        "gemini" -> MoonInGeminiAttributes.getAttributes(house)
        "cancer" -> MoonInCancerAttributes.getAttributes(house)
        "leo" -> MoonInLeoAttributes.getAttributes(house)
        "virgo" -> MoonInVirgoAttributes.getAttributes(house)
        "libra" -> MoonInLibraAttributes.getAttributes(house)  // NEW
        "scorpio" -> MoonInScorpioAttributes.getAttributes(house)
        "sagittarius" -> MoonInSagittariusAttributes.getAttributes(house)  // NEW
        "capricorn" -> MoonInCapricornAttributes.getAttributes(house)  // NEW
        "aquarius" -> MoonInAquariusAttributes.getAttributes(house)  // NEW
        "pisces" -> MoonInPiscesAttributes.getAttributes(house)  // NEW
        else -> null
    }
}

// And enable Moon in main function
fun getPlacementAttributes(planet: String, sign: String, house: Int): PlacementAttributes? {
    if (house < 1 || house > 12) return null

    return when (planet.lowercase()) {
        "sun" -> getSunAttributes(sign.lowercase(), house)
        "moon" -> getMoonAttributes(sign.lowercase(), house)  // ENABLE THIS
        // "mercury" -> getMercuryAttributes(sign, house)
        else -> null
    }
}
```
