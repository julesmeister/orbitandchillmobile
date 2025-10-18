# Cafe Astrology Scoring Formula - Analysis

## Test Data from PDF (Jules' Chart)

| Aspect | Orb | PDF Score | Notes |
|--------|-----|-----------|-------|
| Sun △ Moon | 0°00' | 133 | Exact trine |
| Sun ☌ Venus | 3°36' | 305 | Wide conjunction |
| Sun ☌ Mars | 8°55' | 34 | Very wide conjunction |
| Sun □ Jupiter | 1°32' | -78 | Tight square |
| Moon △ Venus | 3°36' | 88 | Matching Sun-Venus orb |
| Mercury ☌ Saturn | 0°52' | 438 | **Highest score** |
| Mercury □ Pluto | 1°38' | -98 | Tight square |
| Venus □ Jupiter | 2°03' | -79 | Medium square |
| Mars ☌ Uranus | 9°38' | 13 | Very wide conjunction |
| Saturn □ Pluto | 2°30' | -44 | Medium square |
| Uranus ☌ Neptune | 1°46' | 165 | Outer planet conjunction |

**Total: 1298 (positive) -490 (negative) = 808 (net)**

## Pattern Analysis

### Conjunctions (same orb, different scores):
- Sun-Venus (3°36'): 305
- Moon-Venus (3°36'): 88

This shows planet importance matters significantly!
- Sun weight appears much higher than Moon weight
- Sun-Venus involves two personal planets = higher score

### Mercury-Saturn Analysis (438 points)
For this to score 438 with orb 0.87°:
- Base: 100
- Orb mult: ~0.95
- If result is 438: planet factor = 438 / (100 × 0.95) = 4.61

This suggests planet weights might be ADDED, not averaged:
- Mercury (8) + Saturn (6) = 14
- 100 × 0.95 × (14/10) = 133... still not 438

OR base scores might be higher for conjunctions with personal planets.

### Alternative Formula Ideas

**Possibility 1: Different base scores by planet type**
- Personal planet aspects might have base × multiplier
- Mercury-Saturn might use base 500 instead of 100

**Possibility 2: Squared or exponential orb penalty**
- Not linear degradation but curved

**Possibility 3: Planet weights are multiplicative not additive**
- Mercury (8) × Saturn (6) / 10 = 4.8
- 100 × 0.95 × 4.8 = 456 (close to 438!)

Let me test Possibility 3:
- Mercury-Saturn: 100 × 0.95 × (8×6/10) = 456 ❌ (close but not exact)

## Current Implementation Issues

My current formula:
```kotlin
score = baseScore × orbMultiplier × (avgPlanetWeight / 10)
```

This produces scores that are too low compared to the PDF.

## Next Steps

1. Try different planet weight formulas (multiplicative, exponential)
2. Consider that Cafe Astrology might use a proprietary formula we can't exactly replicate
3. Option: Create a formula that produces similar *relative* rankings even if absolute values differ
4. Option: Use empirical data to create a lookup table or regression model

## Recommendation

Since we don't have access to Cafe Astrology's exact proprietary formula, I recommend:
1. Keep the current algorithmic approach (it's logical and sound)
2. Adjust weights/multipliers to better match the PDF pattern
3. Document that scores are "inspired by" rather than "identical to" Cafe Astrology
4. Focus on getting the RELATIVE importance correct (top aspects should rank similarly)
