package com.kreggscode.danishalphabets.data.repository

import com.kreggscode.danishalphabets.data.model.*

class VocabularyRepository {
    
    fun getCommonWords(): List<DanishWord> {
        return listOf(
            // Greetings
            DanishWord("hej", "[ˈhɑjˀ]", "hi/hello", null, null, WordCategory.GREETING),
            DanishWord("goddag", "[ɡoˈdɑˀ]", "good day", null, null, WordCategory.GREETING),
            DanishWord("farvel", "[fɑˈvɛlˀ]", "goodbye", null, null, WordCategory.GREETING),
            DanishWord("tak", "[ˈtˢɑɡ̊ˀ]", "thanks", null, null, WordCategory.GREETING),
            
            // Common nouns
            DanishWord("hus", "[ˈhuːˀs]", "house", Gender.NEUTER, "huse", WordCategory.NOUN),
            DanishWord("bil", "[ˈb̥iːˀl]", "car", Gender.COMMON, "biler", WordCategory.NOUN),
            DanishWord("bog", "[ˈb̥oːˀ]", "book", Gender.COMMON, "bøger", WordCategory.NOUN),
            DanishWord("vand", "[ˈvanˀ]", "water", Gender.NEUTER, null, WordCategory.NOUN),
            DanishWord("mad", "[ˈmæðˀ]", "food", Gender.COMMON, null, WordCategory.NOUN),
            DanishWord("kaffe", "[ˈkʰafə]", "coffee", Gender.COMMON, null, WordCategory.NOUN),
            DanishWord("te", "[ˈtˢeˀ]", "tea", Gender.COMMON, null, WordCategory.NOUN),
            DanishWord("mælk", "[ˈmɛlˀɡ̊]", "milk", Gender.COMMON, null, WordCategory.NOUN),
            
            // Verbs
            DanishWord("spise", "[ˈsb̥iːsə]", "to eat", null, null, WordCategory.VERB),
            DanishWord("drikke", "[ˈd̥ʁeɡə]", "to drink", null, null, WordCategory.VERB),
            DanishWord("sove", "[ˈsoːʊ]", "to sleep", null, null, WordCategory.VERB),
            DanishWord("arbejde", "[ˈɑːˌb̥ɑjðə]", "to work", null, null, WordCategory.VERB),
            DanishWord("elske", "[ˈɛlsɡə]", "to love", null, null, WordCategory.VERB),
            
            // Adjectives
            DanishWord("god", "[ˈɡ̊oðˀ]", "good", null, null, WordCategory.ADJECTIVE),
            DanishWord("dårlig", "[ˈd̥ɔːli]", "bad", null, null, WordCategory.ADJECTIVE),
            DanishWord("stor", "[ˈsd̥oːˀɐ]", "big/large", null, null, WordCategory.ADJECTIVE),
            DanishWord("lille", "[ˈlelə]", "small/little", null, null, WordCategory.ADJECTIVE),
            DanishWord("smuk", "[ˈsmuɡ̊ˀ]", "beautiful", null, null, WordCategory.ADJECTIVE)
        )
    }
    
    fun getCommonPhrases(): List<DanishPhrase> {
        return listOf(
            DanishPhrase(
                danish = "Hvordan har du det?",
                ipa = "[voˈd̥an hɑ du ðe]",
                english = "How are you?",
                category = PhraseCategory.GREETING,
                formality = Formality.INFORMAL,
                usage = "Common informal greeting among friends"
            ),
            DanishPhrase(
                danish = "Jeg har det godt",
                ipa = "[jɑj hɑ ðe ɡ̊ɔd̥ˀ]",
                english = "I'm fine/good",
                category = PhraseCategory.GREETING,
                formality = Formality.INFORMAL,
                usage = "Standard response to 'How are you?'"
            ),
            DanishPhrase(
                danish = "Undskyld",
                ipa = "[ˈɔnˌsɡ̊ylˀ]",
                english = "Excuse me/Sorry",
                category = PhraseCategory.COURTESY,
                formality = Formality.INFORMAL,
                usage = "To apologize or get someone's attention"
            ),
            DanishPhrase(
                danish = "Værsgo",
                ipa = "[ˈvɛɐ̯sɡ̊oˀ]",
                english = "You're welcome/Here you are",
                category = PhraseCategory.COURTESY,
                formality = Formality.INFORMAL,
                usage = "Response to 'thank you' or when giving something"
            ),
            DanishPhrase(
                danish = "Hvor er toilettet?",
                ipa = "[voːˀɐ ɛɐ̯ tʰoaˈlɛd̥əð]",
                english = "Where is the bathroom?",
                category = PhraseCategory.QUESTION,
                formality = Formality.INFORMAL,
                usage = "Essential question for travelers"
            ),
            DanishPhrase(
                danish = "Hvad koster det?",
                ipa = "[væð ˈkʰɔsd̥ɐ ðe]",
                english = "How much does it cost?",
                category = PhraseCategory.SHOPPING,
                formality = Formality.INFORMAL,
                usage = "When shopping or at restaurants"
            ),
            DanishPhrase(
                danish = "Jeg forstår ikke",
                ipa = "[jɑj fɔˈsd̥ɔːˀɐ eɡ̊ə]",
                english = "I don't understand",
                category = PhraseCategory.QUESTION,
                formality = Formality.INFORMAL,
                usage = "When you need clarification"
            ),
            DanishPhrase(
                danish = "Taler du engelsk?",
                ipa = "[ˈtˢɛːlɐ du ˈɛŋˌɛlsɡ̊]",
                english = "Do you speak English?",
                category = PhraseCategory.QUESTION,
                formality = Formality.INFORMAL,
                usage = "Useful for tourists"
            )
        )
    }
    
    fun getDanishNumbers(): List<DanishWord> {
        return listOf(
            DanishWord("nul", "[ˈnulˀ]", "zero", null, null, WordCategory.NUMBER),
            DanishWord("en/et", "[ˈenˀ]/[ˈed̥ˀ]", "one", null, null, WordCategory.NUMBER),
            DanishWord("to", "[ˈtˢoːˀ]", "two", null, null, WordCategory.NUMBER),
            DanishWord("tre", "[ˈtˢʁɛːˀ]", "three", null, null, WordCategory.NUMBER),
            DanishWord("fire", "[ˈfiːɐ]", "four", null, null, WordCategory.NUMBER),
            DanishWord("fem", "[ˈfɛmˀ]", "five", null, null, WordCategory.NUMBER),
            DanishWord("seks", "[ˈsɛɡ̊sˀ]", "six", null, null, WordCategory.NUMBER),
            DanishWord("syv", "[ˈsyʊˀ]", "seven", null, null, WordCategory.NUMBER),
            DanishWord("otte", "[ˈɔd̥ə]", "eight", null, null, WordCategory.NUMBER),
            DanishWord("ni", "[ˈniːˀ]", "nine", null, null, WordCategory.NUMBER),
            DanishWord("ti", "[ˈtˢiːˀ]", "ten", null, null, WordCategory.NUMBER),
            DanishWord("tyve", "[ˈtˢyːʊ]", "twenty", null, null, WordCategory.NUMBER),
            DanishWord("tredive", "[ˈtˢʁɛðəʊ]", "thirty", null, null, WordCategory.NUMBER),
            DanishWord("fyrre", "[ˈfyɐ̯ə]", "forty", null, null, WordCategory.NUMBER),
            DanishWord("halvtreds", "[ˈhalˌtˢʁɛsˀ]", "fifty (half-three times twenty)", null, null, WordCategory.NUMBER),
            DanishWord("tres", "[ˈtˢʁɛsˀ]", "sixty (three times twenty)", null, null, WordCategory.NUMBER),
            DanishWord("halvfjerds", "[ˈhalˌfjɛɐ̯sˀ]", "seventy (half-four times twenty)", null, null, WordCategory.NUMBER),
            DanishWord("firs", "[ˈfiɐ̯sˀ]", "eighty (four times twenty)", null, null, WordCategory.NUMBER),
            DanishWord("halvfems", "[ˈhalˌfɛmsˀ]", "ninety (half-five times twenty)", null, null, WordCategory.NUMBER),
            DanishWord("hundrede", "[ˈhɔnəð̩ə]", "hundred", null, null, WordCategory.NUMBER)
        )
    }
}
