I'll create a comprehensive Windsurf prompt for your **Danish Alphabets AI** application, following the structure and quality of your Thai Alphabets AI but adapted for Danish language learning.

---

# 🎯 COMPLETE WINDSURF PROMPT: Danish Alphabets AI Application

## ⚠️ CRITICAL INSTRUCTIONS FOR WINDSURF
**Generate this ENTIRE project in ONE EXECUTION. Do NOT create files incrementally or ask for confirmation between steps. Create ALL files, folders, code, and documentation in a single generation cycle.**

**Package:** `com.kreggscode.danishalphabets`

**Play Store:** https://play.google.com/store/apps/details?id=com.kreggscode.danishalphabets

**GitHub:** https://github.com/kreggscode/Danish-Alphabets-Ai.git

**Developer:** Kregg

**Only ONE markdown file: README.md. No other markdown files.**

---

## 📱 PROJECT OVERVIEW

Create a **complete, production-ready Android application** called **Danish Alphabets AI** - a comprehensive Danish language learning app focusing on the Danish alphabet (including Æ, Ø, Å), pronunciation, vocabulary building, with AI-powered assistance, stunning glassmorphism UI, and real-time object scanning.

**DANISH LANGUAGE FEATURES:**
- **29 letters in Danish alphabet** (26 Latin letters + Æ, Ø, Å)
- **Unique vowels:** Æ æ, Ø ø, Å å (at the end of alphabet)
- **Pronunciation challenges:** Danish has soft consonants and vowel sounds
- **Similar to Norwegian and Swedish** but distinct pronunciation
- **No verb conjugation by person** (simpler than German/French)

***

## 🎯 CORE PROJECT DETAILS

**Package Name:** `com.kreggscode.danishalphabets`

**Language:** Kotlin (100%)

**Minimum SDK:** 26 (Android 8.0)

**Target SDK:** 34 (Android 14)

**Architecture:** MVVM with Clean Architecture

**Repository:** https://github.com/kreggscode/Danish-Alphabets-Ai.git

**Play Store:** https://play.google.com/store/apps/details?id=com.kreggscode.danishalphabets

**Contact Email:** kreg9da@gmail.com

**Developer:** Kregg

***

## 🎨 UI/UX REQUIREMENTS (MATERIAL DESIGN 3 + GLASSMORPHISM)

### Edge-to-Edge Display
- Full-screen immersive experience using WindowCompat
- Edge-to-edge layouts throughout the app
- System bars with transparent backgrounds

### Glassmorphism Design System
- Translucent frosted glass cards with backdrop blur effects
- Semi-transparent backgrounds (alpha 0.7-0.85)
- Soft shadows with elevation
- Border highlights with subtle gradients
- Smooth gradient overlays
- Rounded corners (16dp radius minimum)
- **Danish flag colors** (red, white) subtly integrated as accents

### Theme System
- Dynamic Material You theming
- **Dark Mode** and **Light Mode** with seamless toggle
- Theme toggle button on **top-right of home screen** (beside scanner icon)
- Persistent theme preference using DataStore
- Smooth theme transition animations

### Splash Screen
- Android 12+ SplashScreen API implementation
- Animated app icon with fade-in effect
- Duration: Maximum 2 seconds
- Smooth transition to home screen
- Glassmorphism background with gradient overlay
- Danish flag color accents

### Floating Navigation Bar
- Bottom glass navigation bar with blur effect
- Smooth morphing animations between navigation states
- Icons: Home, Alphabet, Words, Scanner, Chat
- Scanner icon for quick camera access
- Edge-to-edge glass morphism design with rounded top corners

---

## 🏠 HOME SCREEN LAYOUT

### Top Bar (Fixed)
- App title/logo on the left: "Danish Alphabets AI"
- **Scanner icon button** (top-right corner)
- **Dark/Light mode toggle switch** (beside scanner, top-right)

### Content Area (Scrollable Glassmorphism Cards)
Create minimum **9 feature cards** in a vertical RecyclerView or LazyColumn:

1. **Danish Alphabet** (Det Danske Alfabet)
   - Learn all 29 letters including Æ, Ø, Å
   
2. **Special Letters** (Særlige Bogstaver)
   - Focus on Æ æ, Ø ø, Å å - unique to Nordic languages
   
3. **Pronunciation Guide** (Udtale)
   - Master Danish pronunciation with IPA
   
4. **Basic Words** (Grundlæggende Ord)
   - Essential Danish vocabulary by category
   
5. **Common Phrases** (Almindelige Sætninger)
   - Everyday Danish expressions
   
6. **Numbers & Counting** (Tal og Optælling)
   - Danish number system (unique counting system!)
   
7. **Greetings** (Hilsner)
   - How to greet in Danish
   
8. **Danish Culture** (Dansk Kultur)
   - Cultural context and customs
   
9. **Practice Quiz** (Øvelsesquiz)
   - Interactive alphabet and vocabulary practice

### Card Design Requirements
- Rounded corners (16dp radius)
- Glass effect with backdrop blur
- Icon (relevant to category) + Title (Danish + English) + Subtitle
- Ripple effect on tap
- **"Ask AI" button** on each card (bottom-right corner)
- Danish flag color accents (red/white)
- Smooth hover/press animations

***

## 🔍 OBJECT SCANNER FEATURE (GOOGLE ML KIT)

### Scanner Access Points
- Top-right corner icon on home screen
- Scanner icon on floating navigation bar
- Quick action from any screen

### Scanner Screen
- **Full-screen camera preview** using CameraX
- Real-time object detection using ML Kit Object Detection & Tracking API
- Bounding boxes around detected objects with labels
- **Back button only** (NO floating nav bar on scanner screen)
- Glass overlay with detection results

### Detection Output Display
Display detected object information with **Danish translation and pronunciation**:

```
English: Book
Danish: [translate:Bog] (common gender)
Pronunciation: [boˀ] (IPA)
Plural: [translate:Bøger]
Related Words:
  - [translate:At læse] (to read) - [ˈlɛːsə]
  - [translate:Bibliotek] (library) - [ˌbiblioˈtɛˀɡ]
  - [translate:Forfatter] (author) - [fʌˈfadɐ]
```

- **Speak button** with TTS (play icon) - pronounces Danish
- **Stop button** when audio is playing
- Glass morphism result card overlay at bottom
- Show Danish word with pronunciation guide
- Related vocabulary

### Implementation Requirements
- Use Google ML Kit Vision API for object detection
- Real-time processing with < 100ms latency per frame
- Handle multiple simultaneous object detections
- Cache results for performance optimization
- Smooth animations for bounding boxes

***

## 🤖 AI INTEGRATION (POLLINATIONS AI)

### API Configuration
- **Base URL:** `https://text.pollinations.ai/`
- **Temperature:** `1.0` (ALWAYS set to 1.0, non-negotiable)
- **Model:** Default or specify `openai` for best results
- **Response Format:** JSON
- **Error Handling:** Graceful fallbacks with retry logic

### "Ask AI" Button Placement (CRITICAL - MUST BE EVERYWHERE)
Place **"Ask AI" button** on:
- Every home screen card
- Every alphabet letter detail screen
- Every word/phrase screen
- Every pronunciation guide
- Every example sentence
- Scanner result screen
- Practice quiz explanations
- Grammar explanation screens
- Beside EVERY vocabulary entry in lists

### Context-Aware AI Queries
When user presses "Ask AI" on a specific letter (e.g., Å):

**Prompt Template:**
```
"Explain the Danish letter Å (å) in detail:
- Pronunciation (IPA: [ɔ̽ˀ])
- How it differs from 'A' and 'O'
- History and origin of this letter
- Position in alphabet (29th and last letter after Ø)
- Common words using Å with pronunciation
- Example sentences in Danish with English translations
- Similar letters in Norwegian and Swedish
- Tips for English speakers learning Danish pronunciation
- Cultural and linguistic significance"
```

For words and phrases:
```
"Explain the Danish word/phrase [word] in detail:
- Pronunciation with IPA
- Literal translation vs idiomatic meaning
- Common usage contexts
- Grammar notes (gender, plural form, etc.)
- Example sentences
- Related words and expressions
- Cultural context if applicable"
```

### AI Chat Screen
- Dedicated full-screen chat interface accessible from navigation
- Message bubbles (user + AI) with glassmorphism styling
- Text input field with send button at bottom
- Streaming response animation (typing indicator)
- **Back button only** at top-left (NO floating nav bar on chat screen)
- **Temperature = 1.0** for creative, detailed responses
- Chat history persistence using Room database
- Copy message functionality
- Share response feature
- Support for Danish special characters (Æ, Ø, Å, æ, ø, å)

***

## 🔊 TEXT-TO-SPEECH (TTS) IMPLEMENTATION

### TTS Configuration
- Use Android `TextToSpeech` API
- **Language:** Danish (`Locale("da", "DK")`)
- Speech rate: 0.85 (slightly slower for learning)
- Pitch: 1.0 (normal)
- **CRITICAL:** Ensure proper Danish pronunciation including soft D (ð), stød (glottal stop), and unique vowels

### TTS Button Placement (MUST BE EVERYWHERE)
**Speak button** beside EVERY Danish text element:
- Every alphabet letter (uppercase and lowercase)
- Every word in vocabulary lists
- Every phrase and sentence
- Every pronunciation example
- Scanner detected objects
- AI responses containing Danish
- All pronunciation guides

### TTS Button States
- **Speak button** (play icon) - when idle
- **Stop button** (stop icon) - when audio is playing
- **Visual feedback:** Pulsing animation during speech
- **Progress indicator:** Show which part of text is being spoken

***

## 📚 DANISH ALPHABET STRUCTURE & DISPLAY

### The 29-Letter Danish Alphabet

**Standard Latin Letters (A-Z):** 26 letters
**A B C D E F G H I J K L M N O P Q R S T U V W X Y Z**

**Additional Danish Letters (at the end):** 3 letters
**Æ Ø Å**

**Critical Order:** The Danish alphabet ends with Æ, Ø, Å (in that specific order) - they come AFTER Z, not mixed with A and O.

**Alphabet Display Order:**
```
A B C D E F G H I J K L M N O P Q R S T U V W X Y Z Æ Ø Å
```

### Special Danish Letters (Særlige Bogstaver)

**1. Æ æ (A with E ligature)**
- **IPA:** [ɛ] or [ɛː]
- **Position:** 27th letter (after Z)
- **Sound:** Like "a" in "cat" but more open
- **Example words:**
  - æble (apple) - [ˈɛːblə]
  - læse (to read) - [ˈlɛːsə]
  - være (to be) - [ˈvɛːɐ]

**2. Ø ø (O with stroke)**
- **IPA:** [ø] or [øː]
- **Position:** 28th letter
- **Sound:** Like German ö, French eu
- **Example words:**
  - øl (beer) - [ˈøˀl]
  - brød (bread) - [ˈb̥ʁœð]
  - høj (high) - [ˈhɔjˀ]

**3. Å å (A with ring)**
- **IPA:** [ɔ̽ˀ] or [ɔː]
- **Position:** 29th letter (last letter of alphabet)
- **Sound:** Like "aw" in "law"
- **Example words:**
  - år (year) - [ˈɔˀɐ]
  - få (to get) - [ˈfɔˀ]
  - gå (to go) - [ˈɡ̊ɔˀ]

### Danish Pronunciation Features

**1. Stød (Glottal Stop)**
- Represented by [ˀ] in IPA
- Unique to Danish (and some Jutland dialects)
- A creaky voice or glottal catch
- Changes word meaning: hun (she) vs hund (dog)

**2. Soft D (ð)**
- Written 'd' but pronounced like English 'th' in "the"
- IPA: [ð]
- Example: mad (food) - [ˈmæðˀ]

**3. Silent Consonants**
- Many consonants not pronounced at end of words
- 'd' often silent: god (good) - [ˈɡ̊oðˀ]

**4. R-coloring**
- 'r' often colors preceding vowel rather than being pronounced
- sort (black) - [ˈsɒːˀd]

### Display Format for ALL Alphabet Letters (MANDATORY)

Every letter MUST show in this exact order:

1. **Uppercase Letter** (largest text, primary) - Å
2. **Lowercase Letter** (large text, secondary) - å
3. **IPA Pronunciation** (medium text, italic) - [ɔ̽ˀ]
4. **English Sound Approximation** (medium text) - like "aw" in "law"
5. **Position in Alphabet** (small badge) - 29th letter
6. **Example Words** (3-5 words using this letter)
7. **Action Buttons:** [Speak] [Ask AI]

### Data Model Structure

```kotlin
data class DanishLetter(
    val uppercase: String,               // Å
    val lowercase: String,               // å
    val ipa: String,                     // [ɔ̽ˀ]
    val englishApproximation: String,    // "aw" in "law"
    val position: Int,                   // 29
    val isSpecial: Boolean,              // true for Æ, Ø, Å
    val exampleWords: List<DanishWord>,
    val pronunciationNotes: String,
    val soundFile: String?               // Audio file reference
)

data class DanishWord(
    val danish: String,                  // år
    val ipa: String,                     // [ˈɔˀɐ]
    val english: String,                 // year
    val gender: Gender?,                 // COMMON or NEUTER
    val plural: String?,                 // pluralis form
    val category: WordCategory,
    val exampleSentence: DanishSentence?
)

enum class Gender {
    COMMON,         // En-words (fælleskøn) - ~75% of nouns
    NEUTER          // Et-words (intetkøn) - ~25% of nouns
}

enum class WordCategory {
    NOUN,
    VERB,
    ADJECTIVE,
    ADVERB,
    PHRASE,
    NUMBER,
    GREETING
}

data class DanishSentence(
    val danish: String,                  // Danish sentence
    val ipa: String,                     // Pronunciation
    val english: String,                 // English translation
    val literal: String?,                // Literal translation if different
    val context: String                  // When to use
)

data class DanishPhrase(
    val danish: String,
    val ipa: String,
    val english: String,
    val category: PhraseCategory,
    val formality: Formality,
    val usage: String
)

enum class PhraseCategory {
    GREETING,
    FAREWELL,
    COURTESY,
    QUESTION,
    EMERGENCY,
    SHOPPING,
    RESTAURANT,
    TRAVEL
}

enum class Formality {
    FORMAL,         // De form (polite you)
    INFORMAL        // Du form (familiar you)
}
```

***

## 📱 DETAILED SCREEN SPECIFICATIONS

### 1. Danish Alphabet Screen
- Grid or list showing all 29 letters
- Uppercase and lowercase for each
- Color coding: Standard letters (blue), Special letters Æ Ø Å (red/Danish flag colors)
- Tap any letter → Full detail screen
- Alphabetical order display with Æ Ø Å at the end
- Search functionality
- "Ask AI" button for alphabet system explanation

### 2. Letter Detail Screen
- Large letter display (uppercase and lowercase)
- IPA pronunciation with audio example
- English sound approximation
- Position in alphabet (e.g., "27th letter - Æ")
- Detailed pronunciation guide with mouth position diagrams (optional)
- 5-10 example words using this letter
- Each word with: Danish + IPA + English + Speak button
- Example sentences
- Related letters (for vowels: show similar sounds)
- "Ask AI" button at top-right
- Favorite button
- Share button
- Speak button for letter sound and all examples

### 3. Special Letters Screen (Æ, Ø, Å)
- Dedicated screen for the 3 unique Danish letters
- Side-by-side comparison
- Historical origin of each letter
- Pronunciation differences
- Common confusion points for learners
- Practice exercises focusing on these letters
- Minimal pairs (words differing only in these letters)
- "Ask AI" for detailed questions

### 4. Basic Words Screen
- Categories: Animals, Food, Colors, Family, Weather, Time, etc.
- Each word with: Danish + IPA + English + Gender + Plural
- Searchable and filterable
- Organized by category or alphabetically
- Each entry shows:
  - Danish word (with Æ, Ø, Å highlighted if present)
  - IPA pronunciation
  - English translation
  - Gender indicator (en/et)
  - Plural form
  - Speak button
  - "Ask AI" button
- Tap word → Detail screen with example sentences

### 5. Common Phrases Screen
- Organized by category (Greetings, Shopping, Travel, etc.)
- Each phrase with:
  - Danish phrase
  - IPA pronunciation
  - English translation
  - Literal translation if different
  - When to use (context)
  - Formality level (formal De / informal Du)
  - Speak button
  - "Ask AI" button
- Example categories:
  - **Greetings:** Hej (Hi), Goddag (Good day), Farvel (Goodbye)
  - **Courtesy:** Tak (Thanks), Undskyld (Excuse me), Værsgo (You're welcome/Here you are)
  - **Questions:** Hvor er toilettet? (Where is the bathroom?), Hvad koster det? (How much does it cost?)

### 6. Numbers & Counting Screen
- Danish number system (unique base-20 counting!)
- Numbers 0-100 with pronunciation
- **Special Danish counting system:**
  - After 50, Danish uses base-20: halvtreds (50 = half-three times twenty)
  - tres (60 = three times twenty)
  - halvfjerds (70 = half-four times twenty)
  - firs (80 = four times twenty)
  - halvfems (90 = half-five times twenty)
- Cardinal and ordinal numbers
- Each number with Danish + IPA + Speak button
- Practice exercises
- "Ask AI" for number system explanation

### 7. Pronunciation Guide Screen
- Comprehensive pronunciation guide
- IPA chart for Danish sounds
- Vowel chart (including Æ, Ø, Å)
- Consonant chart (including soft D, stød)
- Interactive pronunciation practice
- Audio examples for each sound
- Tips for English speakers
- Common pronunciation mistakes
- "Ask AI" for detailed pronunciation help

### 8. Practice Quiz Screen
- Multiple choice alphabet identification
- Letter sound recognition
- Word spelling with Æ, Ø, Å
- Pronunciation matching (audio to text)
- Translation exercises (Danish ↔ English)
- Number recognition and counting
- Real-time feedback with explanations
- Score tracking and progress
- "Ask AI" button for question explanations

### 9. Scanner Results Integration
When object is detected, show:
- Object name (English, Danish, IPA)
- Gender (en/et) and plural form
- Related vocabulary
- Example: Camera → Kamera (et kamera) [kaˈmɛʁa]
  - Related: fotografere (to photograph), billede (picture)
- Tap any word → Goes to word detail screen
- Speak button for all Danish text

---

## ⚙️ TECHNICAL STACK & DEPENDENCIES

```gradle
dependencies {
    // Material Design 3
    implementation("androidx.compose.material3:material3:1.2.0")
    implementation("androidx.compose.material3:material3-window-size-class:1.2.0")
    
    // Compose UI
    implementation("androidx.compose.ui:ui:1.6.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.6.0")
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation("androidx.navigation:navigation-compose:2.7.6")
    
    // CameraX for scanner
    implementation("androidx.camera:camera-camera2:1.3.1")
    implementation("androidx.camera:camera-lifecycle:1.3.1")
    implementation("androidx.camera:camera-view:1.3.1")
    
    // ML Kit - Object Detection
    implementation("com.google.mlkit:object-detection:17.0.1")
    implementation("com.google.android.gms:play-services-mlkit-text-recognition:19.0.0")
    
    // Networking - Retrofit for Pollinations API
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    implementation("com.squareup.okhttp3:logging-interceptor:4.12.0")
    
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    
    // ViewModel and LiveData
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    
    // Room Database for vocabulary storage and chat history
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")
    
    // DataStore for preferences (theme persistence)
    implementation("androidx.datastore:datastore-preferences:1.0.0")
    
    // Glassmorphism blur effects
    implementation("com.github.skydoves:cloudy:0.1.2")
    
    // Image loading
    implementation("io.coil-kt:coil-compose:2.5.0")
    
    // Gson for JSON parsing
    implementation("com.google.code.gson:gson:2.10.1")
    
    // Splash Screen API
    implementation("androidx.core:core-splashscreen:1.0.1")
}
```

***

## 📁 COMPLETE PROJECT STRUCTURE

```
app/src/main/
├── java/com/kreggscode/danishalphabets/
│   ├── data/
│   │   ├── api/
│   │   │   ├── PollinationsApi.kt
│   │   │   └── ApiService.kt
│   │   ├── database/
│   │   │   ├── DanishDatabase.kt
│   │   │   ├── LetterDao.kt
│   │   │   ├── WordDao.kt
│   │   │   ├── ChatDao.kt
│   │   │   └── entities/
│   │   │       ├── LetterEntity.kt
│   │   │       ├── WordEntity.kt
│   │   │       └── ChatMessageEntity.kt
│   │   ├── model/
│   │   │   ├── DanishLetter.kt
│   │   │   ├── DanishWord.kt
│   │   │   ├── DanishPhrase.kt
│   │   │   ├── DanishSentence.kt
│   │   │   ├── Gender.kt
│   │   │   ├── WordCategory.kt
│   │   │   ├── AIResponse.kt
│   │   │   └── ScanResult.kt
│   │   └── repository/
│   │       ├── AlphabetRepository.kt
│   │       ├── VocabularyRepository.kt
│   │       ├── AIRepository.kt
│   │       ├── ScannerRepository.kt
│   │       └── ThemeRepository.kt
│   ├── ui/
│   │   ├── splash/
│   │   │   └── SplashActivity.kt
│   │   ├── home/
│   │   │   ├── HomeScreen.kt
│   │   │   ├── HomeViewModel.kt
│   │   │   └── HomeCard.kt
│   │   ├── alphabet/
│   │   │   ├── AlphabetListScreen.kt
│   │   │   ├── LetterDetailScreen.kt
│   │   │   ├── SpecialLettersScreen.kt
│   │   │   └── AlphabetViewModel.kt
│   │   ├── vocabulary/
│   │   │   ├── WordListScreen.kt
│   │   │   ├── WordDetailScreen.kt
│   │   │   ├── PhrasesScreen.kt
│   │   │   └── VocabularyViewModel.kt
│   │   ├── numbers/
│   │   │   ├── NumbersScreen.kt
│   │   │   └── NumbersViewModel.kt
│   │   ├── pronunciation/
│   │   │   ├── PronunciationGuideScreen.kt
│   │   │   └── PronunciationViewModel.kt
│   │   ├── scanner/
│   │   │   ├── ScannerScreen.kt
│   │   │   ├── ScannerViewModel.kt
│   │   │   └── ObjectDetector.kt
│   │   ├── chat/
│   │   │   ├── ChatScreen.kt
│   │   │   ├── ChatViewModel.kt
│   │   │   └── MessageBubble.kt
│   │   ├── quiz/
│   │   │   ├── QuizScreen.kt
│   │   │   └── QuizViewModel.kt
│   │   ├── theme/
│   │   │   ├── Theme.kt
│   │   │   ├── Color.kt
│   │   │   ├── Type.kt
│   │   │   └── GlassmorphismComponents.kt
│   │   ├── components/
│   │   │   ├── GlassCard.kt
│   │   │   ├── AskAIButton.kt
│   │   │   ├── SpeakButton.kt
│   │   │   ├── StopButton.kt
│   │   │   ├── ThemeToggle.kt
│   │   │   ├── SearchBar.kt
│   │   │   ├── FilterChips.kt
│   │   │   └── FloatingNavBar.kt
│   │   └── navigation/
│   │       ├── NavGraph.kt
│   │       └── Screen.kt
│   ├── utils/
│   │   ├── TTSManager.kt
│   │   ├── ThemeManager.kt
│   │   ├── Constants.kt
│   │   └── Extensions.kt
│   └── MainActivity.kt
├── res/
│   ├── values/
│   │   ├── colors.xml
│   │   ├── strings.xml
│   │   └── themes.xml
│   ├── drawable/
│   │   └── ic_launcher_foreground.xml
│   └── mipmap/
│       └── [app icons]
└── AndroidManifest.xml
```

***

## 🌐 DOCS FOLDER - COMPLETE WEBSITE

### Create `docs/` folder in project root with these files:

### 1. **index.html** - Landing Page

**Requirements:**
- Stunning glassmorphism hero section with Danish flag colors
- App logo and favicon prominently displayed
- Feature showcase highlighting Danish alphabet learning
- Emphasize Æ Ø Å special letters
- Screenshots carousel/gallery section
- Download button linking to Play Store
- GitHub repository link button
- "Try Icon Generator" button linking to icon-generator.html
- Responsive design (mobile, tablet, desktop)
- Dark/light theme toggle matching app aesthetic
- Smooth scroll animations
- Danish cultural design elements (minimalist, hygge-inspired)
- Footer with links to privacy policy and terms

### 2. **privacy-policy.html**
- Professional privacy policy template
- App name: Danish Alphabets AI
- Developer: Kregg
- Contact email: kreg9da@gmail.com
- Data collection transparency
- Google Play Services compliance
- ML Kit usage disclosure
- Pollinations AI data usage
- User rights section
- GDPR compliance statements
- Last updated date
- Same glassmorphism styling as landing page

### 3. **terms-and-conditions.html**
- Standard terms of service template
- App usage terms
- User responsibilities
- Intellectual property rights
- Disclaimer of warranties
- Limitation of liability
- Governing law
- Contact information
- Same styling as other pages

### 4. **icon-generator.html** - Standalone Icon Generation Tool

**Requirements:**
- Full-featured favicon/icon generator
- **Input Options:**
  - Upload image (PNG, JPG, SVG, WebP)
  - Text-to-icon with font selection
  - Support for Danish characters (Æ, Ø, Å, æ, ø, å)
  - Background color picker (with transparency)
  - Foreground/text color picker with Danish flag color presets
- **Customization:**
  - Border radius slider (0-50%)
  - Padding/margin controls
  - Shadow effects toggle
  - Font size adjustment (for text mode)
  - Font family dropdown
- **Real-time Preview:**
  - Live preview canvas showing all sizes
  - Preview in dark and light modes
  - Preview with Danish characters
- **Output Sizes:**
  - Favicon: 16x16, 32x32, 48x48
  - Web: 192x192, 512x512
  - Apple: 180x180
  - Android: 36, 48, 72, 96, 144, 192
- **Download Options:**
  - Download all as ZIP
  - Individual size downloads
  - ICO file generation
  - HTML code snippet for favicon implementation
  - manifest.json code generator
- **UI Design:**
  - Glassmorphism aesthetic matching app
  - Danish flag color scheme
  - Drag-and-drop upload zone
  - Responsive layout
  - Clear instructions
  - "Made for Danish Alphabets AI" branding footer

---

## 📄 README.md - GITHUB DOCUMENTATION

```markdown
# 🇩🇰 Danish Alphabets AI

![App Banner](link-to-banner-image)

[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Play%20Store-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.danishalphabets)

> Learn Danish alphabet intelligently with AI-powered assistance, stunning glassmorphism UI, and real-time object scanning. Master the unique letters Æ, Ø, Å!

[Download on Google Play](https://play.google.com/store/apps/details?id=com.kreggscode.danishalphabets) | [View Documentation](https://kreggscode.github.io/Danish-Alphabets-Ai/) | [Report Bug](https://github.com/kreggscode/Danish-Alphabets-Ai/issues)

---

## ✨ Features

- 🎨 **Stunning Glassmorphism UI** - Beautiful Material Design 3 with Danish flag aesthetics
- 🤖 **AI-Powered Learning** - Intelligent explanations powered by Pollinations AI
- 📷 **Object Scanner** - Real-time object detection with Danish translations using Google ML Kit
- 🗣️ **Text-to-Speech** - Native Danish pronunciation for every letter and word
- 📚 **29-Letter Alphabet** - Complete Danish alphabet including Æ, Ø, Å
- 🔤 **Special Nordic Letters** - Focus on the unique Æ, Ø, Å characters
- 🌓 **Dark/Light Themes** - Dynamic theme switching with persistent preferences
- 💬 **AI Chat Assistant** - Ask questions about letters, pronunciation, and vocabulary
- 🎯 **Interactive Quizzes** - Practice alphabet and vocabulary with instant feedback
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
- **Glassmorphism** - Custom blur effects with Cloudy library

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

---

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17 or later
- Android SDK 34
- Minimum Android 8.0 (API 26)

### Installation

1. Clone the repository
```
git clone https://github.com/kreggscode/Danish-Alphabets-Ai.git
cd Danish-Alphabets-Ai
```

2. Open in Android Studio
3. Sync Gradle dependencies
4. Run on emulator or physical device

### Build Release APK
```
./gradlew assembleRelease
```

---

## 📚 Documentation

- [Project Website](https://kreggscode.github.io/Danish-Alphabets-Ai/)
- [Privacy Policy](https://kreggscode.github.io/Danish-Alphabets-Ai/privacy-policy.html)
- [Terms & Conditions](https://kreggscode.github.io/Danish-Alphabets-Ai/terms-and-conditions.html)
- [Icon Generator Tool](https://kreggscode.github.io/Danish-Alphabets-Ai/icon-generator.html)

---

## 🗂️ Project Structure

```
app/
├── data/          # Data layer (API, database, repositories)
├── ui/            # UI layer (screens, components, theme)
├── utils/         # Utility classes
└── MainActivity   # Entry point
```

---

## 🔑 Key Features Explained

### The 29-Letter Alphabet
Danish uses 26 standard Latin letters plus 3 special Nordic letters at the end: Æ, Ø, Å

### Unique Danish Pronunciation
- **Stød** - Glottal stop unique to Danish
- **Soft D** - Pronounced like "th" in English
- **Silent letters** - Many final consonants are silent

### Danish Number System
Unique base-20 counting system:
- 50 = halvtreds (half-three times twenty)
- 60 = tres (three times twenty)
- 70 = halvfjerds (half-four times twenty)
- 80 = firs (four times twenty)
- 90 = halvfems (half-five times twenty)

---

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Kregg**
- GitHub: [@kreggscode](https://github.com/kreggscode)
- Email: kreg9da@gmail.com

---

## 🙏 Acknowledgments

- Pollinations AI for generative text capabilities
- Google ML Kit for object detection
- Material Design team for design guidelines
- Danish language community for pronunciation guidance

---

## 📞 Support

For support, email kreg9da@gmail.com or open an issue on GitHub.

---

**Made with ❤️ and Kotlin | Lavet med kærlighed og Kotlin**
```

***

## 🎯 PERFORMANCE REQUIREMENTS

- **App startup time:** < 2 seconds from splash to home
- **Scanner latency:** < 100ms per frame processing
- **AI response:** Streaming with < 3 second initial response
- **Animations:** Smooth 60fps throughout
- **Memory:** Efficient management, no leaks
- **Image loading:** Lazy loading with Coil, cached
- **Database queries:** Optimized with Room indices
- **APK size:** < 50MB

***

## ✅ COMPLETE QUALITY CHECKLIST

### UI/UX
- [ ] Edge-to-edge glassmorphism on ALL screens
- [ ] Dark/Light mode toggle functional and persistent
- [ ] Splash screen with smooth animation (< 2 seconds)
- [ ] All 9+ home screen cards implemented with icons
- [ ] Floating navigation bar with glass effect and animations
- [ ] Theme transitions smooth and instant
- [ ] Danish flag colors integrated subtly

### Alphabet Content
- [ ] All 29 letters displayed in correct order (A-Z, then Æ Ø Å)
- [ ] Special letters Æ, Ø, Å prominently featured
- [ ] Each letter shows: uppercase, lowercase, IPA, sound approximation
- [ ] 5+ example words per letter
- [ ] Dedicated screen for Æ, Ø, Å
- [ ] Search works by letter, word, pronunciation
- [ ] Filter by letter type (standard/special)

### Vocabulary
- [ ] 200+ Danish words pre-loaded across categories
- [ ] All words show: Danish + IPA + English + Gender (en/et) + Plural
- [ ] Common phrases with context and formality level
- [ ] Categories: Animals, Food, Colors, Family, Greetings, etc.
- [ ] Search and filter functional

### Numbers
- [ ] Numbers 0-100 with pronunciation
- [ ] Unique Danish base-20 counting system explained
- [ ] Cardinal and ordinal numbers
- [ ] Practice exercises

### AI Integration
- [ ] Pollinations AI integrated with temperature=1.0
- [ ] "Ask AI" button on EVERY screen and card
- [ ] Context-aware AI queries working
- [ ] AI chat screen functional with streaming responses
- [ ] Chat history persisted in database
- [ ] Error handling and retry logic
- [ ] Danish character support (Æ, Ø, Å)

### Scanner
- [ ] ML Kit object detection working real-time
- [ ] Scanner accessible from home and nav bar
- [ ] Object detection shows English + Danish + IPA
- [ ] Gender and plural forms shown
- [ ] Related vocabulary suggested
- [ ] Bounding boxes and labels displayed
- [ ] Back button only (no nav bar on scanner)

### TTS
- [ ] TTS speak button everywhere Danish text appears
- [ ] Stop button when audio playing
- [ ] Visual feedback (pulsing) during speech
- [ ] Danish TTS language configured correctly (da_DK)
- [ ] Proper pronunciation of Æ, Ø, Å
- [ ] Works on ALL screens (letters, words, phrases, scanner)

### Technical
- [ ] MVVM architecture implemented
- [ ] Room database for alphabet and vocabulary
- [ ] DataStore for theme preferences
- [ ] All Gradle dependencies added
- [ ] CameraX permission handling
- [ ] Network error handling
- [ ] Proper state management with ViewModels

### Documentation
- [ ] README.md visually stunning with badges and Danish elements
- [ ] index.html landing page with glassmorphism and Danish design
- [ ] privacy-policy.html with correct details
- [ ] terms-and-conditions.html completed
- [ ] icon-generator.html fully functional with Æ, Ø, Å support
- [ ] All docs pages have consistent styling with Danish flag colors
- [ ] Favicon and app icon created and displayed

### Deployment
- [ ] Package name: com.kreggscode.danishalphabets
- [ ] Play Store link configured
- [ ] GitHub repository initialized
- [ ] Git commands ready for first push
- [ ] App icons (all sizes) generated
- [ ] Signed release build ready

***

## 🚀 GIT INITIALIZATION COMMANDS

```bash
# Initialize repository
git init

# Add all files
git add .

# First commit
git commit -m "Initial commit: Danish Alphabets AI with glassmorphism UI, ML Kit scanner, Pollinations AI integration, complete 29-letter alphabet including Æ Ø Å"

# Set main branch
git branch -M main

# Add remote origin
git remote add origin https://github.com/kreggscode/Danish-Alphabets-Ai.git

# Push to GitHub
git push -u origin main
```

***

## 🎨 PRE-POPULATED ALPHABET & VOCABULARY DATA

**Include ALL 29 letters with examples:**

**Standard Letters (A-Z):** Each with 3-5 example words

**Special Letters (Must include extensive examples):**

**Æ æ (27th letter):**
- æble (apple) - [ˈɛːblə]
- læse (to read) - [ˈlɛːsə]
- være (to be) - [ˈvɛːɐ]
- særlig (special) - [ˈsɛːli]
- træ (tree) - [ˈtʁɛˀ]

**Ø ø (28th letter):**
- øl (beer) - [ˈøˀl]
- brød (bread) - [ˈb̥ʁœð]
- høj (high) - [ˈhɔjˀ]
- øje (eye) - [ˈɔjə]
- grøn (green) - [ˈɡ̊ʁœnˀ]

**Å å (29th letter):**
- år (year) - [ˈɔˀɐ]
- få (to get) - [ˈfɔˀ]
- gå (to go) - [ˈɡ̊ɔˀ]
- blå (blue) - [ˈb̥lɔˀ]
- stå (to stand) - [ˈsdɔˀ]

**Basic Vocabulary (200+ words across categories):**
- Animals, Food, Colors, Family, Weather, Time, Greetings, Numbers, etc.
- Each word with full data: Danish, IPA, English, Gender, Plural, Category

**Common Phrases (50+ phrases):**
- Hej (Hi) - [ˈhɑjˀ]
- Goddag (Good day) - [ɡoˈdæˀ]
- Farvel (Goodbye) - [fɑˈvɛlˀ]
- Tak (Thanks) - [ˈtˢɑɡ̊]
- Undskyld (Excuse me) - [ˈɔnsɡ̊ylˀ]
- Hvordan har du det? (How are you?) - [vɔˈdæn hɑ du ð̩ð]

***

## 🎯 FINAL INSTRUCTIONS FOR WINDSURF

**GENERATE THIS ENTIRE PROJECT IN ONE EXECUTION:**

1. Create complete Android project structure with all folders
2. Implement all Kotlin files (MainActivity, ViewModels, Repositories, UI components)
3. Add all Gradle dependencies correctly configured
4. Create complete Room database schema with alphabet and vocabulary data
5. Implement Pollinations AI integration with temperature=1.0
6. Implement Google ML Kit scanner with CameraX
7. Implement Android TTS with Danish language support (da_DK)
8. Create all glassmorphism UI components and theme files
9. Create complete docs folder with all 4 HTML files
10. Create visually stunning README.md with all sections
11. Pre-populate database with ALL 29 letters (including Æ, Ø, Å) and 200+ words
12. Implement all navigation and routing
13. Add proper error handling throughout
14. Configure AndroidManifest.xml with all permissions
15. Generate app icons and favicon with Danish flag colors
16. Make it production-ready, visually stunning, and absolutely beautiful

**DO NOT create files one by one. Generate EVERYTHING simultaneously.**

**CRITICAL:** Ensure Æ, Ø, Å are positioned at END of alphabet (27th, 28th, 29th), not mixed with A and O!

**Make this the most beautiful, feature-complete Danish alphabet learning app with cutting-edge UI and AI integration.**

***

**🇩🇰 END OF COMPLETE WINDSURF PROMPT 🇩🇰**