# Aspect Archetype Strength Scoring System

## Overview

The strength score for each aspect archetype is calculated using a multi-factor scoring system that goes beyond simple aspect counting. Each matching aspect contributes to the total score based on several weighted factors.

## Scoring Formula

```
Total Score = Σ (Pattern Weight × Orb Multiplier × Applying Bonus × Aspect Type Multiplier × House/Sign Multiplier)
```

## Scoring Factors

### 1. Pattern Weight (Base Score)

Each archetype pattern has a base weight indicating its importance to that archetype:

- **Weight 4**: Core defining aspects (most important)
- **Weight 3**: Strong supporting aspects
- **Weight 2**: Contributing aspects

*Example: In the "Artist" archetype, Venus-Neptune has weight 4 (core artistic vision), while Sun-Venus has weight 2 (supporting).*

### 2. Orb Multiplier (Tightness)

Tighter orbs (closer to exact aspect) receive higher multipliers:

| Orb Range | Multiplier |
|-----------|------------|
| ≤ 1.0°    | 2.0x       |
| ≤ 3.0°    | 1.5x       |
| ≤ 5.0°    | 1.2x       |
| ≤ 7.0°    | 1.0x       |
| > 7.0°    | 0.8x       |

*Example: A Venus-Neptune conjunction at 0.5° orb gets 2.0x multiplier, while one at 6° orb gets 1.0x.*

### 3. Applying Bonus

Applying aspects (moving toward exact) receive a bonus:

- **Applying**: 1.2x multiplier
- **Separating**: 1.0x (no bonus)

*Example: A Venus-Jupiter trine that is applying gets 1.2x, while a separating one gets 1.0x.*

### 4. Aspect Type Multiplier

Hard aspects (more intense) receive higher multipliers:

| Aspect Type | Multiplier |
|-------------|------------|
| Conjunction | 1.5x       |
| Square      | 1.3x       |
| Opposition  | 1.3x       |
| Trine       | 1.0x       |
| Sextile     | 1.0x       |
| Other       | 0.8x       |

*Example: A Sun-Pluto square gets 1.3x, while a Sun-Pluto trine gets 1.0x.*

### 5. Planet Dignity Multiplier

Planets in their ruling signs, exaltation, detriment, or fall affect the score:

#### Ruling Signs (1.3x)
- Sun in Leo
- Moon in Cancer
- Mercury in Gemini or Virgo
- Venus in Taurus or Libra
- Mars in Aries or Scorpio
- Jupiter in Sagittarius or Pisces
- Saturn in Capricorn or Aquarius
- Pluto in Scorpio (modern)
- Uranus in Aquarius (modern)
- Neptune in Pisces (modern)

#### Exaltation (1.15x)
- Sun in Aries
- Moon in Taurus
- Mercury in Virgo
- Venus in Pisces
- Mars in Capricorn
- Jupiter in Cancer
- Saturn in Libra

#### Detriment (0.85x)
- Sun in Libra
- Moon in Capricorn
- Mercury in Sagittarius or Pisces
- Venus in Aries or Scorpio
- Mars in Libra or Taurus
- Jupiter in Gemini or Virgo
- Saturn in Cancer or Leo
- Pluto in Aries (modern)
- Uranus in Leo (modern)
- Neptune in Virgo (modern)

#### Fall (0.7x)
- Sun in Aquarius
- Moon in Scorpio
- Mercury in Pisces
- Venus in Virgo
- Mars in Cancer
- Jupiter in Capricorn
- Saturn in Aries

*Example: Venus in Taurus (ruling) gets 1.3x, while Venus in Virgo (fall) gets 0.7x.*

### 6. House Placement Multiplier

Certain houses amplify or diminish specific planetary energies:

#### Sun (1.2x in houses 1, 5, 10; 0.9x in houses 7, 8, 12)
- **Amplified**: Identity, creativity, career houses
- **Diminished**: Partnerships, transformation, hidden houses

#### Moon (1.2x in houses 1, 4, 7; 0.9x in houses 8, 10, 12)
- **Amplified**: Self, home, relationships
- **Diminished**: Transformation, career, hidden

#### Mercury (1.2x in houses 1, 3, 6; 0.85x in house 12)
- **Amplified**: Self, communication, work
- **Diminished**: Hidden (scattered)

#### Venus (1.2x in houses 2, 5, 7; 0.9x in houses 6, 8, 12)
- **Amplified**: Values, love, partnerships
- **Diminished**: Work, transformation, hidden

#### Mars (1.2x in houses 1, 6, 10; 0.9x in houses 4, 7, 12)
- **Amplified**: Action, work, career
- **Diminished**: Home, partnerships, hidden

#### Jupiter (1.2x in houses 1, 5, 9, 11; 0.85x in house 12)
- **Amplified**: Self, creativity, philosophy, friends
- **Diminished**: Hidden (isolated)

#### Saturn (1.2x in houses 4, 7, 10; 0.85x in houses 1, 5)
- **Amplified**: Home, partnerships, career
- **Diminished**: Self, creativity

#### Pluto (1.2x in houses 8, 12)
- **Amplified**: Transformation, hidden

#### Uranus (1.2x in house 11; 0.85x in houses 4, 7)
- **Amplified**: Friends/groups
- **Diminished**: Home, partnerships

#### Neptune (1.2x in house 12; 0.85x in houses 6, 10)
- **Amplified**: Hidden/spiritual
- **Diminished**: Work, career

*Example: Mars in the 10th house (career) gets 1.2x, while Mars in the 4th house (home) gets 0.9x.*

## Example Calculation

**Scenario**: User has a Venus-Neptune conjunction (0.8° orb, applying) with Venus in Taurus (house 2) and Neptune in Pisces (house 12).

**Pattern Weight**: 4 (core pattern for "Artist" archetype)

**Orb Multiplier**: 2.0x (0.8° is ≤ 1.0°)

**Applying Bonus**: 1.2x (applying aspect)

**Aspect Type Multiplier**: 1.5x (conjunction)

**Planet Dignity Multiplier**: 
- Venus in Taurus: 1.3x (ruling sign)
- Neptune in Pisces: 1.3x (ruling sign)
- Combined: 1.3 × 1.3 = 1.69x

**House Placement Multiplier**:
- Venus in house 2: 1.2x (Venus amplified in values house)
- Neptune in house 12: 1.2x (Neptune amplified in hidden house)
- Combined: 1.2 × 1.2 = 1.44x

**Total Score**: 4 × 2.0 × 1.2 × 1.5 × 1.69 × 1.44 = **35.0**

## Strength Bar Display

The strength bar in the UI shows the score normalized against a maximum possible score of 20:

```
Strength = (Score / 20) × 100%
```

A score of 35 would show as 100% (capped at maximum).

## Interpretation

- **High Strength (80-100%)**: Multiple strong aspects with tight orbs, good dignity, and favorable house placements
- **Medium Strength (40-79%)**: Several matching aspects with moderate orbs and mixed dignity/house support
- **Low Strength (1-39%)**: Few matching aspects with wide orbs or challenging dignity/house placements
