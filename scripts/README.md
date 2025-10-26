# Batch Attribute Generation Scripts

## What's This?

Tools to help you generate PlacementAttributes **12x faster and 85% cheaper** than before.

Instead of generating each house individually (12 API calls per sign), you generate all 12 houses in one API call.

---

## Files in This Directory

- **`BATCH_GENERATION_GUIDE.md`** - Complete instructions and reference
- **`batch_generate_attributes.py`** - Python script to convert JSON to Kotlin files
- **`moon_libra_prompt.txt`** - Example ready-to-use prompt for Moon in Libra

---

## Quick Start (3 Steps)

### Step 1: Copy a Prompt

Open `moon_libra_prompt.txt` (or create your own from the guide).

### Step 2: Run in Claude/ChatGPT

Paste the prompt, get back JSON with 12 house objects.

### Step 3: Convert to Kotlin

**Option A: Using Python Script** (recommended)
```bash
cd scripts
python batch_generate_attributes.py moon libra
# Paste the JSON response
# Press Ctrl+Z + Enter (Windows) or Ctrl+D (Mac/Linux)
```

**Option B: Manual** (if you don't have Python)
- Copy an existing `MoonIn[Sign]Attributes.kt` file
- Replace the data manually using the JSON

---

## What You Need to Generate

### Moon (5 signs remaining)
- Libra
- Sagittarius
- Capricorn
- Aquarius
- Pisces

### Mercury (12 signs - all of them)
- Aries, Taurus, Gemini, Cancer, Leo, Virgo
- Libra, Scorpio, Sagittarius, Capricorn, Aquarius, Pisces

---

## Cost Savings Example

**Old way (how you did Sun signs):**
- Moon in Libra: 12 prompts = ~30,000 tokens
- 5 remaining Moon signs = ~150,000 tokens
- 12 Mercury signs = ~360,000 tokens
- **Total: ~510,000 tokens**

**New way (batch generation):**
- Moon in Libra: 1 prompt = ~4,500 tokens
- 5 remaining Moon signs = ~22,500 tokens
- 12 Mercury signs = ~54,000 tokens
- **Total: ~76,500 tokens**

**You save 433,500 tokens (85% reduction!)** 💰

---

## Next Steps After Generating

1. Move generated `.kt` file to:
   ```
   app/src/main/java/com/julesmeister/orbitandchill/service/suitability/
   ```

2. Update `CombinedInterpretationService.kt`:
   - Add import for new file
   - Add case in `getMoonAttributes()` or `getMercuryAttributes()`
   - Enable the planet in `getPlacementAttributes()` if not already enabled

3. Test in the app!

---

## Tips

- **Generate one sign at a time** - Don't try to do all at once
- **Review each file** - Quick quality check before committing
- **Keep prompts consistent** - Use same format for all to maintain quality
- **Save JSON responses** - In case you need to regenerate

---

## Questions?

See `BATCH_GENERATION_GUIDE.md` for full details, troubleshooting, and examples.
