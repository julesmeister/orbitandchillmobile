# Orbit & Chill

**The Ultimate Cosmic Companion for Mobile.**

Orbit & Chill is a powerful, professional-grade astrology and metaphysics application built with Kotlin and Jetpack Compose. It combines traditional Western Astrology with Bazi (Four Pillars of Destiny) to provide deep insights into personality, timing, and relationships.

![Banner](https://raw.githubusercontent.com/julesmeister/orbitandchillmobile/master/screenshots/banner.png)

## ✨ Key Features

### 🌌 Advanced Charting
- **Natal Charts**: High-precision SVG rendering with support for all major planets and celestial points (Chiron, Lilith, Nodes, etc.).
- **Bi-Wheel Transits**: View real-time planetary transits against your natal chart.
- **Aspect Analysis**: Detailed aspect detection with configurable orbs and applying/separating logic.

### 💖 Relationship Synastry
- **Dual-System Analysis**: Combine Western Synastry with Bazi Compatibility.
- **Bazi Scoring**: Multi-factor compatibility scoring (Element Harmony, Spouse Palace, Day Master interaction).
- **Meeting Insights**: Record significant meetings to analyze the electional astrology of your relationships.

### 🌙 Moon Magic
- **Lunar Calendar**: Track moon signs, phases, and Void-of-Course (VOC) periods.
- **Correspondences**: Magical energies, herbs, and crystals for each lunar sign.

### 🌩️ Life Story (Predictive Astrology)
- **Advanced Forecasting**: Interpretations for eclipses, profections, and house ruler transits.
- **Career & Health**: Specific dashboards for professional and wellness forecasting.

### ☁️ Cloud Synchronization
- **Turso Connected**: Securely sync your saved persons and charts across devices using our Turso-powered backend.
- **Offline First**: Work offline and sync your changes automatically when you're back online.

---

## 🛠️ Technology Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Material 3 Adaptive)
- **Database**: Room (Local) + Turso/libSQL (Remote)
- **Calculations**: Astronomy Engine (JitPack)
- **Architecture**: MVVM with Clean Architecture principles

---

## 🚀 Getting Started

### Prerequisites
- Android Studio 2026.2 or newer (AGP 9.5 support).
- JDK 25 (Android Studio's bundled JetBrains Runtime 25 works out of the box).

### Configuration
1. Clone the repository.
2. Add your Turso credentials to `app/src/main/java/com/julesmeister/orbitandchill/data/turso/TursoConfig.kt`.
3. Add your AdMob Unit IDs to `app/src/main/java/com/julesmeister/orbitandchill/service/monetization/AdManager.kt`.
4. Build and run!

---

## 📜 Legal
- **Privacy Policy**: [docs/legal/PRIVACY_POLICY.md](docs/legal/PRIVACY_POLICY.md)
- **Terms of Service**: [docs/legal/TERMS_OF_SERVICE.md](docs/legal/TERMS_OF_SERVICE.md)
- **Monetization**: [docs/releases/MONETIZATION.md](docs/releases/MONETIZATION.md)

---

## 🤝 Contributing
Contributions are welcome! Please see our [TECHNICAL_NOTES.md](docs/architecture/TECHNICAL_NOTES.md) for architectural details.

**Orbit & Chill** - *Your life, written in the stars.*
