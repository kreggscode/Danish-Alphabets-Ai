# 🇩🇰 Danish Alphabets AI

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Play%20Store-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.danishalphabets)

> Learn Danish alphabet intelligently with AI-powered assistance, stunning glassmorphism UI, and real-time object scanning. Master the unique letters Æ, Ø, Å!

[Download on Google Play](https://play.google.com/store/apps/details?id=com.kreggscode.danishalphabets) | [View Documentation](https://kreggscode.github.io/Danish-Alphabets-Ai/) | [Report Bug](https://github.com/kreggscode/Danish-Alphabets-Ai/issues)

---

## ✨ Features

- 🎨 **Stunning Glassmorphism UI** - Beautiful Material Design 3 with Danish flag aesthetics
- 🤖 **AI-Powered Learning** - Intelligent explanations powered by Pollinations AI (Temperature: 1.0)
- 📷 **Object Scanner** - Real-time object detection with Danish translations using Google ML Kit
- 🗣️ **Text-to-Speech** - Native Danish pronunciation for every letter and word
- 📚 **29-Letter Alphabet** - Complete Danish alphabet including Æ, Ø, Å
- 🔤 **Special Nordic Letters** - Focus on the unique Æ, Ø, Å characters
- 🌓 **Dark/Light Themes** - Dynamic theme switching with persistent preferences
- 💬 **AI Chat Assistant** - Ask questions about letters, pronunciation, and vocabulary
- 🎯 **Interactive Learning** - Practice alphabet and vocabulary with instant feedback
- 🔍 **Smart Search** - Search by letter, word, or pronunciation
- 🔢 **Danish Numbers** - Learn unique Danish counting system (base-20!)

---

## 📱 Screenshots

[Add screenshots here - Home, Alphabet, Special Letters, Scanner, Chat]

---

## 🔤 The Danish Alphabet

**29 Letters:** A B C D E F G H I J K L M N O P Q R S T U V W X Y Z **Æ Ø Å**

### Special Letters (Unique to Nordic Languages)
- **Æ æ** - 27th letter, sounds like "a" in "cat"
- **Ø ø** - 28th letter, sounds like German "ö"
- **Å å** - 29th letter (last!), sounds like "aw" in "law"

---

## 🏗️ Tech Stack

### Frontend
- **Kotlin** - 100% Kotlin codebase
- **Jetpack Compose** - Modern declarative UI
- **Material Design 3** - Latest design guidelines
- **Glassmorphism** - Custom blur effects

### Architecture
- **MVVM** - Model-View-ViewModel pattern
- **Clean Architecture** - Separation of concerns
- **Coroutines & Flow** - Asynchronous programming
- **Room Database** - Local data persistence
- **DataStore** - Preferences management

### AI & ML
- **Pollinations AI** - Natural language generation (Temperature: 1.0)
- **Google ML Kit** - Object detection and text recognition
- **Android TTS** - Danish text-to-speech synthesis

### Other Libraries
- **Retrofit** - REST API client
- **CameraX** - Camera functionality
- **Coil** - Image loading
- **Navigation Compose** - Screen navigation
- **KSP** - Kotlin Symbol Processing (not KAPT)

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17 or later
- Android SDK 34
- Minimum Android 8.0 (API 26)

### Installation

1. Clone the repository
```bash
git clone https://github.com/kreggscode/Danish-Alphabets-Ai.git
cd Danish-Alphabets-Ai
```

2. Open in Android Studio
3. Sync Gradle dependencies
4. Run on emulator or physical device

### Build Release APK
```bash
./gradlew assembleRelease
```

---

## 📚 Documentation

- [Project Website](https://kreggscode.github.io/Danish-Alphabets-Ai/)
- [Privacy Policy](https://kreggscode.github.io/Danish-Alphabets-Ai/privacy-policy.html)
- [Terms & Conditions](https://kreggscode.github.io/Danish-Alphabets-Ai/terms-and-conditions.html)

---

## 🗂️ Project Structure

```
app/
├── data/          # Data layer (API, database, repositories)
│   ├── api/       # Pollinations AI API
│   ├── database/  # Room database
│   ├── model/     # Data models
│   └── repository/# Data repositories
├── ui/            # UI layer (screens, components, theme)
│   ├── alphabet/  # Alphabet screens
│   ├── chat/      # AI chat screen
│   ├── components/# Reusable UI components
│   ├── home/      # Home screen
│   ├── navigation/# Navigation setup
│   ├── theme/     # App theme
│   └── words/     # Vocabulary screens
├── utils/         # Utility classes
└── MainActivity   # Entry point
```

---

## 🔑 Key Features Explained

### The 29-Letter Alphabet
Danish uses the standard 26 Latin letters (A-Z) plus three additional letters at the end:
- **Æ** (27th letter)
- **Ø** (28th letter)
- **Å** (29th and last letter)

These letters are NOT mixed with A and O but come after Z in alphabetical order.

### AI Integration
- **Pollinations AI** with temperature set to **1.0** for balanced, creative responses
- Context-aware AI that understands Danish language nuances
- Conversation history for natural dialogue
- Specialized system prompt for Danish teaching

### Text-to-Speech
- Native Danish pronunciation using Android TTS
- Slightly slower speech rate (0.85x) for learning
- Proper pronunciation of:
  - Stød (glottal stop)
  - Soft D (ð)
  - Special vowels (Æ, Ø, Å)

### Glassmorphism Design
- Frosted glass effect cards
- Semi-transparent surfaces (70-85% opacity)
- Gradient borders (Indigo → Purple → Pink)
- Smooth animations and transitions
- Edge-to-edge display with transparent system bars

---

## 🎨 Design System

### Color Palette
- **Primary**: Indigo (#6366F1) → Purple (#8B5CF6) → Pink (#EC4899)
- **Danish Flag**: Red (#C8102E), White (#FFFFFF)
- **Background Light**: #F5F7FA
- **Background Dark**: #0A0E27

### Typography
- Material Design 3 type scale
- Support for Danish special characters (Æ, Ø, Å)
- Clear, readable fonts optimized for learning

---

## 🌐 API Configuration

### Pollinations AI
- **Base URL**: `https://text.pollinations.ai/`
- **Temperature**: `1.0` (CRITICAL - always 1.0)
- **Model**: `openai`
- **Max Tokens**: 1000
- **No API key required**

---

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Developer

**Kregg**
- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)
- Play Store: [Danish Alphabets AI](https://play.google.com/store/apps/details?id=com.kreggscode.danishalphabets)

---

## 🙏 Acknowledgments

- **Pollinations AI** for free, accessible AI API
- **Google ML Kit** for object detection
- **Material Design** for design guidelines
- **Danish Language Community** for linguistic resources

---

## 📞 Support

For support, email kreg9da@gmail.com or open an issue on GitHub.

---

## 🔄 Updates

### Version 1.0.0 (Current)
- Initial release
- 29-letter Danish alphabet
- AI-powered chat assistant
- Text-to-speech for all Danish content
- Glassmorphism UI with dark/light themes
- Basic vocabulary and phrases
- Object scanner (ready for ML Kit integration)

---

**Made with ❤️ for Danish language learners**
