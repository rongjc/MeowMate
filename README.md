# 🐱 MeowMate — Your All-in-One Cat Companion App

A cute, playful Android app built with **Kotlin + Jetpack Compose** for cat lovers. MeowMate helps you understand your feline friend, play interactive games, and enjoy cat-themed content.

---

## ✨ Features

### 1. 📚 Cat Knowledge Base + AI Chat
- **25 curated articles** organized by category: Health, Behavior, Nutrition, Breeds, Fun Facts, and Care
- **AI Cat Expert chatbot** powered by OpenAI API — ask any cat-related question
- Quick question suggestions for easy conversation starters
- Expandable article cards with rich content
- Category filter chips for easy browsing

### 2. 🔊 Cat Sounds Dictionary
- **10 cat vocalizations** explained in detail: Meow, Purr, Hiss, Chirp/Trill, Chatter, Growl, Yowl, Spit, Snarl, Silent Meow
- Each sound includes: meaning, description, when you'll hear it, and how to respond
- Visual sound wave indicators
- Tap to expand detailed explanations

### 3. 💬 Cat-to-Human Translator
- **20 cat behaviors** analyzed: slow blink, tail positions, ear positions, kneading, bunting, and more
- Translate what your cat is trying to tell you
- Visual behavior cards with emoji representations
- Mood indicator chips (Happy, Relaxed, Playful, Curious, etc.)

### 4. 🎮 Interactive Games
- **Laser Pointer**: Move your finger to control a laser dot that triggers playful cat reactions
- **Cat Tap**: Tap falling fish for points with a 60-second timer
- **Memory Match**: Classic card-flipping memory game with cat-themed cards
- **Feather String**: Swipe to play with a feather on a string

### 5. 📺 Cat TV
- **10 curated video channels** for your cat to watch: Birds, Fish, Squirrels, Butterflies, Bugs, Mice, Laser Dots, Nature Sounds, Fireplace, Aquarium
- Auto-play simulation with animated content
- Volume and fullscreen controls

### 6. ⚙️ Settings
- OpenAI API key configuration for the AI chatbot
- Dark/Light theme toggle
- Sound effects and haptic feedback controls
- App info and credits

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Kotlin 1.9.22 |
| UI Framework | Jetpack Compose |
| Navigation | Navigation Compose |
| Architecture | MVVM + Repository |
| AI Integration | OpenAI Chat API |
| Persistence | DataStore Preferences |
| Build System | Gradle 8.2 with KTS |
| Min SDK | 24 (Android 7.0) |
| Target SDK | 34 (Android 14) |

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or newer
- Android SDK 34
- Kotlin 1.9.22

### Setup
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle dependencies
4. (Optional) Add your OpenAI API key in Settings for the AI chatbot
5. Run on an emulator or physical device (API 24+)

---

## 📁 Project Structure

```
MeowMate/
├── app/
│   ├── src/main/
│   │   ├── java/com/meowmate/
│   │   │   ├── MainActivity.kt
│   │   │   ├── data/
│   │   │   │   ├── model/Models.kt
│   │   │   │   └── repository/CatDataRepository.kt
│   │   │   ├── ui/
│   │   │   │   ├── components/CommonComponents.kt
│   │   │   │   ├── navigation/
│   │   │   │   │   ├── Screen.kt
│   │   │   │   │   └── NavGraph.kt
│   │   │   │   ├── screens/
│   │   │   │   │   ├── home/HomeScreen.kt
│   │   │   │   │   ├── knowledge/
│   │   │   │   │   │   ├── KnowledgeScreen.kt
│   │   │   │   │   │   └── ChatScreen.kt
│   │   │   │   │   ├── sounds/SoundsScreen.kt
│   │   │   │   │   ├── translator/TranslatorScreen.kt
│   │   │   │   │   ├── games/
│   │   │   │   │   │   ├── GamesScreen.kt
│   │   │   │   │   │   └── GamePlayScreen.kt
│   │   │   │   │   ├── cattv/CatTVScreen.kt
│   │   │   │   │   └── settings/SettingsScreen.kt
│   │   │   │   └── theme/
│   │   │   │       ├── Color.kt
│   │   │   │       └── Theme.kt
│   │   │   └── util/
│   │   │       ├── SettingsManager.kt
│   │   │       └── OpenAIClient.kt
│   │   ├── res/
│   │   │   ├── drawable/
│   │   │   ├── mipmap-anydpi-v26/
│   │   │   └── values/
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── gradle/wrapper/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

---

## 🐾 License

MIT License — feel free to use, modify, and distribute.
