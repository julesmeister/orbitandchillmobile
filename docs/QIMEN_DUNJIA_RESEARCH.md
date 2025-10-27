# Qimen Dunjia (奇門遁甲) Implementation Research

**Date:** 2025-10-27
**Purpose:** Research for adding Qimen Dunjia feature to Orbit & Chill Mobile

---

## What is Qimen Dunjia?

**Qimen Dunjia (奇門遁甲)** is an ancient Chinese divination and forecasting system, over 5,000 years old, considered one of the "Three Greatest Ancient Chinese Divination Tools."

### Core Components

1. **9 Palaces (九宮)** - 3x3 grid based on Luo Shu magic square
2. **8 Doors (八門)** - Life, Death, Injury, Du, Jing, Open, Rest, Scene
3. **9 Stars (九星)** - Heaven's auxiliaries, sky pillars, etc.
4. **8 Gods (八神)** - Directional deities
5. **10 Heavenly Stems (天干)** - Jia, Yi, Bing, Ding, Wu, Ji, Geng, Xin, Ren, Gui
6. **12 Earthly Branches (地支)** - Zi, Chou, Yin, Mao, Chen, Si, Wu, Wei, Shen, You, Xu, Hai

### Use Cases

- Business decision timing
- Marriage/relationship compatibility
- Feng Shui applications
- Medical divination
- Personal fortune divination
- Strategic planning (originally military)

---

## Library Search Results

### ❌ No Direct Java/Kotlin Libraries Found

Unfortunately, there are **no production-ready Qimen Dunjia libraries for Java or Kotlin**.

### Available Implementations (Other Languages)

#### 1. Python: kinqimen ⭐ BEST OPTION
**Repository:** https://github.com/kentang2017/kinqimen
**Language:** Python
**License:** MIT (open source)
**Status:** Most complete and maintained

**Features:**
- Full-featured Qimen charting engine
- Day/hour/instant-based charts
- Multiple calculation methods:
  - 拆補 (Chaibū - Patch and repair method)
  - 置閏 (Zhìrùn - Intercalation method)
  - 金函玉鏡 (Jīnhán yùjìng - Golden letter jade mirror style)
  - 時家奇門 (Shíjiā qímén - Hour-based Qimen)
- Outputs: Heavenly Stems, Earthly Branches, 8 Doors, 9 Stars, 8 Gods, Palace positions

**Dependencies:**
- Python 3.x
- sxtwl (Chinese calendar library)

**Usage:**
```python
from kinqimen import kinqimen
kinqimen.Qimen(year, month, day, hour).pan(1)  # 拆補
kinqimen.Qimen(year, month, day, hour).gpan()   # 金函日家
kinqimen.Qimen(year, month, day, hour).overall() # 時家奇門 + 金函日家
```

**Output Format:** JSON/dictionary containing all chart elements

---

#### 2. Node.js: nodejs-qmdj
**Repository:** https://github.com/funan-tech-folks/nodejs-qmdj
**Language:** JavaScript (Node.js)
**License:** MIT
**Status:** Minimal activity (2 commits, exploratory)

**Limitations:**
- Very limited documentation
- Appears to be early-stage/abandoned
- No clear API usage examples
- Not suitable for production

---

#### 3. Objective-C: QiMenDunJia
**Repository:** https://github.com/Yvainovski/QiMenDunJia
**Language:** Objective-C (100%)
**License:** GPL-3.0
**Status:** Inactive (created 2018, no recent activity)

**Features:**
- Efficient algorithm for divination setup
- Based on ancient calendar
- Can function as CLI tool or library

**Limitations:**
- Objective-C (iOS/macOS only)
- Not maintained
- Would require complete rewrite for Android

---

#### 4. Go: bazica (Related - Bazi only)
**Repository:** https://github.com/tommitoan/bazica
**Language:** Go
**License:** Not specified

**Features:**
- Converts solar calendar to Bazi chart
- Uses Hsia Calendar for Heavenly Stems & Earthly Branches
- Constructs Four Pillars of Destiny

**Limitations:**
- Only does Bazi (Four Pillars), not full Qimen
- Written in Go, not Java/Kotlin

---

### Chinese Calendar Libraries (Foundation Needed)

To implement Qimen, we first need Chinese calendar conversion. Options:

#### 1. XhinLiang/LunarCalendar ⭐ RECOMMENDED
**Repository:** https://github.com/XhinLiang/LunarCalendar
**Language:** Java
**Platform:** Android-compatible
**Status:** Active, well-maintained

**Installation:**
```gradle
dependencies {
    implementation 'com.xhinliang:LunarCalendar:4.0.7'
}
```

**Features:**
- Converts Gregorian ↔ Chinese Lunar calendar
- High performance
- Easy to use API
- Production-ready

---

#### 2. magiclen/JavaChineseCalendar
**Repository:** https://github.com/magiclen/JavaChineseCalendar
**Language:** Java
**Platform:** Cross-platform

**Features:**
- Gregorian ↔ Chinese calendar conversion
- Ba Zi (八字) weight computation
- Pure Java implementation

---

#### 3. Android ICU4J (Built-in)
**API:** `android.icu.util.ChineseCalendar`
**Platform:** Android built-in

**Features:**
- Part of Android framework
- No external dependency
- Standard Chinese calendar support

**Limitations:**
- Basic calendar conversion only
- No Bazi or Qimen-specific features

---

## Implementation Options

### Option 1: Use Python Library via HTTP API 🌐
**Approach:** Run kinqimen as a web service

**Pros:**
- ✅ Uses the most complete library (kinqimen)
- ✅ No need to rewrite algorithms
- ✅ Can update server-side without app updates

**Cons:**
- ❌ Requires internet connection
- ❌ Need to host/maintain API server
- ❌ Latency concerns
- ❌ Privacy concerns (sending birth data to server)

**Architecture:**
```
Android App → HTTP Request → Python API Server (kinqimen) → JSON Response → Display in App
```

---

### Option 2: Port Python Library to Kotlin 🔧
**Approach:** Translate kinqimen algorithms to Kotlin

**Pros:**
- ✅ Fully offline
- ✅ No external dependencies
- ✅ Fast performance
- ✅ Complete control

**Cons:**
- ❌ Significant development time (2-4 weeks)
- ❌ Need to understand complex algorithms
- ❌ Risk of implementation errors
- ❌ Difficult to validate accuracy
- ❌ Maintenance burden

**Estimated Effort:**
- Chinese calendar conversion: 3-5 days
- Qimen core algorithms: 1-2 weeks
- Testing and validation: 1 week
- **Total: 2-4 weeks**

---

### Option 3: Minimal Implementation (Display Only) 📊
**Approach:** Show basic Qimen chart without full calculations

**Scope:**
- Display 3x3 grid
- Show 8 Doors and 9 Stars in palaces
- Basic Chinese calendar conversion
- **No complex rotating elements**
- **No interpretations**

**Pros:**
- ✅ Achievable in 1 week
- ✅ Uses existing libraries (LunarCalendar)
- ✅ Provides visual reference

**Cons:**
- ⚠️ Limited functionality
- ⚠️ May not be accurate for all methods
- ⚠️ Users can't get interpretations

---

### Option 4: Partner with Existing Service 🤝
**Approach:** Integrate with existing Qimen calculator APIs

**Services Found:**
- qimen.guru
- bazi-calculator.com/calcQMDJ.php
- mingli.info/qmdj
- qmdj.biz

**Pros:**
- ✅ No development needed
- ✅ Professional accuracy
- ✅ Maintained by experts

**Cons:**
- ❌ Most don't offer public APIs
- ❌ Would need to negotiate partnerships
- ❌ Potential costs
- ❌ Dependency on external service

---

## Complexity Analysis

### Technical Challenges

1. **Chinese Calendar Conversion** ⚠️ MEDIUM
   - Converting Gregorian → Chinese Solar/Lunar
   - Handling timezone correctly (China Standard Time)
   - Calculating Jia Zi (60-cycle system)
   - Determining 24 Solar Terms

2. **Heavenly Stems & Earthly Branches** ⚠️ MEDIUM
   - Year, Month, Day, Hour pillars
   - Five elements associations
   - Yin/Yang assignments

3. **9 Palaces Grid Setup** ⚠️ MEDIUM
   - Luo Shu magic square (4 9 2, 3 5 7, 8 1 6)
   - Palace rotation based on time/stems

4. **8 Doors Placement** 🔴 HIGH
   - Complex rotation rules
   - Different schools have different methods
   - Depends on duty stem and time

5. **9 Stars Placement** 🔴 HIGH
   - Rotating positions
   - Interaction with doors and palaces

6. **8 Gods Placement** 🔴 HIGH
   - Directional assignments
   - Time-based rotations

7. **Interpretations** 🔴 VERY HIGH
   - Hundreds of combinations
   - Requires deep domain knowledge
   - Different schools interpret differently

### Estimated Development Time

| Component | Time | Difficulty |
|-----------|------|------------|
| Chinese Calendar Integration | 2-3 days | Medium |
| Basic 9 Palaces Display | 2-3 days | Medium |
| Heavenly Stems/Branches | 3-4 days | Medium |
| 8 Doors Algorithm | 5-7 days | High |
| 9 Stars Algorithm | 5-7 days | High |
| 8 Gods Algorithm | 3-5 days | High |
| UI Design & Layout | 5-7 days | Medium |
| Testing & Validation | 5-7 days | High |
| **Total (Minimal)** | **2-3 weeks** | - |
| **Total (Full)** | **2-3 months** | - |

---

## Recommendation

### 🎯 Best Approach: Phased Implementation

#### Phase 1: Foundation (Week 1)
**Goal:** Set up Chinese calendar conversion
- ✅ Integrate `XhinLiang/LunarCalendar` library
- ✅ Convert birth date/time to Chinese calendar
- ✅ Display Heavenly Stems & Earthly Branches (Four Pillars)
- ✅ Show in new "Qimen" tab

**Deliverable:** Working Bazi (Four Pillars) display

---

#### Phase 2: Basic Qimen (Week 2-3)
**Goal:** Display simplified Qimen chart
- ⚠️ Port basic algorithms from kinqimen
- ⚠️ Calculate 9 Palaces grid
- ⚠️ Place 8 Doors and 9 Stars (simplified method)
- ⚠️ Create 3x3 grid UI

**Deliverable:** Static Qimen chart visualization

---

#### Phase 3: Enhancement (Week 4+)
**Goal:** Add interpretations and advanced features
- 🔴 Add basic interpretations for common combinations
- 🔴 Support different calculation methods
- 🔴 Hour-by-hour chart generation
- 🔴 Interactive palace selection

**Deliverable:** Full-featured Qimen module

---

### Alternative: API-First Approach

If you want faster results:

1. **Deploy kinqimen as API** (1-2 days)
   - Use Python Flask/FastAPI
   - Deploy on Heroku/Railway/Vercel
   - Create simple REST endpoints

2. **Integrate API in app** (2-3 days)
   - Make HTTP requests
   - Parse JSON responses
   - Display in UI

3. **Add offline fallback** (later)
   - Port algorithms gradually
   - Use API when available, local when offline

---

## Licensing Considerations

- ✅ **kinqimen**: MIT License - Can use freely with attribution
- ✅ **LunarCalendar**: Permissive - Can use in commercial apps
- ✅ **nodejs-qmdj**: MIT License - Can reference/port algorithms
- ⚠️ **QiMenDunJia (Objective-C)**: GPL-3.0 - Would require app to be GPL

**Recommendation:** Use MIT-licensed resources (kinqimen, LunarCalendar)

---

## Risk Assessment

### Technical Risks

1. **Algorithm Accuracy** 🔴 HIGH
   - Different schools/methods exist
   - Hard to validate without expertise
   - Users may compare with other apps
   - **Mitigation:** Use proven library (kinqimen), extensive testing

2. **Complexity Underestimation** 🟡 MEDIUM
   - Qimen is more complex than Western astrology
   - Rotating elements are non-trivial
   - **Mitigation:** Phased approach, start simple

3. **Maintenance Burden** 🟡 MEDIUM
   - Chinese calendar edge cases
   - Different interpretations
   - **Mitigation:** Use well-maintained libraries

### User Risks

1. **Confusion** 🟡 MEDIUM
   - Mixing Western + Chinese metaphysics
   - Users may not understand Qimen
   - **Mitigation:** Clear separation, educational content

2. **Inaccuracy Complaints** 🟡 MEDIUM
   - Users compare with other calculators
   - Different schools give different results
   - **Mitigation:** State which method/school is used, disclaimers

---

## Conclusion

### ✅ Feasible, But Challenging

**Yes, adding Qimen Dunjia is possible**, but it requires:
- **Significant development time** (2-3 weeks minimum)
- **Chinese metaphysics expertise** (for validation)
- **Careful library selection** (LunarCalendar + ported kinqimen)

### 🎯 Recommended Path

1. **Start with Bazi (Four Pillars)** - Easier, foundational
2. **Use API approach initially** - Faster to market
3. **Port algorithms gradually** - Reduce dependency over time
4. **Add interpretations last** - Most time-consuming

### 📊 Priority Assessment

Compared to completing Western astrology features:
- **Qimen Dunjia**: Niche audience, high complexity
- **Western Astrology**: Broader audience, more complete

**Suggestion:** Consider finishing Western astrology features first (Synastry, Progressions, Transits) before adding Qimen, unless you have strong user demand for it.

---

## Next Steps (If Proceeding)

1. **Decision:** Choose implementation approach (API vs Local)
2. **Setup:** Integrate `XhinLiang/LunarCalendar` library
3. **Research:** Study kinqimen algorithms deeply
4. **Prototype:** Build simple Bazi display first
5. **Validate:** Test with known charts
6. **Iterate:** Add Qimen features incrementally

---

**Created:** 2025-10-27
**Status:** 📋 RESEARCH COMPLETE
**Recommendation:** ⚠️ High complexity - consider carefully before implementing

**Alternative:** Focus on completing Western astrology features first, add Qimen in future version if user demand justifies the development effort.
