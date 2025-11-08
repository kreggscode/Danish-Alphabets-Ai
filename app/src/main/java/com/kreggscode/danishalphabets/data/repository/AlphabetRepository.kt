package com.kreggscode.danishalphabets.data.repository

import com.kreggscode.danishalphabets.data.model.*

class AlphabetRepository {
    
    fun getAllLetters(): List<DanishLetter> {
        return listOf(
            // Standard letters A-Z
            createLetter("A", "a", "[ɑ]", "like 'a' in 'father'", 1, false),
            createLetter("B", "b", "[b]", "like 'b' in 'boy'", 2, false),
            createLetter("C", "c", "[s]", "like 's' in 'see' or 'k' in 'cat'", 3, false),
            createLetter("D", "d", "[d] or [ð]", "like 'd' in 'dog' or soft 'th' in 'the'", 4, false),
            createLetter("E", "e", "[e] or [ɛ]", "like 'e' in 'bed'", 5, false),
            createLetter("F", "f", "[f]", "like 'f' in 'fish'", 6, false),
            createLetter("G", "g", "[ɡ]", "like 'g' in 'go'", 7, false),
            createLetter("H", "h", "[h]", "like 'h' in 'house'", 8, false),
            createLetter("I", "i", "[i]", "like 'ee' in 'see'", 9, false),
            createLetter("J", "j", "[j]", "like 'y' in 'yes'", 10, false),
            createLetter("K", "k", "[k]", "like 'k' in 'kite'", 11, false),
            createLetter("L", "l", "[l]", "like 'l' in 'love'", 12, false),
            createLetter("M", "m", "[m]", "like 'm' in 'mother'", 13, false),
            createLetter("N", "n", "[n]", "like 'n' in 'no'", 14, false),
            createLetter("O", "o", "[o] or [ɔ]", "like 'o' in 'go'", 15, false),
            createLetter("P", "p", "[p]", "like 'p' in 'pen'", 16, false),
            createLetter("Q", "q", "[k]", "like 'k' in 'queen'", 17, false),
            createLetter("R", "r", "[ʁ] or [ɐ]", "guttural 'r' or r-coloring", 18, false),
            createLetter("S", "s", "[s]", "like 's' in 'sun'", 19, false),
            createLetter("T", "t", "[t]", "like 't' in 'top'", 20, false),
            createLetter("U", "u", "[u]", "like 'oo' in 'food'", 21, false),
            createLetter("V", "v", "[v]", "like 'v' in 'very'", 22, false),
            createLetter("W", "w", "[v]", "like 'v' in 'very'", 23, false),
            createLetter("X", "x", "[ks]", "like 'x' in 'box'", 24, false),
            createLetter("Y", "y", "[y]", "like German 'ü'", 25, false),
            createLetter("Z", "z", "[s]", "like 's' in 'zoo'", 26, false),
            
            // Special Danish letters
            DanishLetter(
                uppercase = "Æ",
                lowercase = "æ",
                ipa = "[ɛ] or [ɛː]",
                englishApproximation = "like 'a' in 'cat' but more open",
                position = 27,
                isSpecial = true,
                exampleWords = listOf(
                    DanishWord("æble", "[ˈɛːblə]", "apple", Gender.NEUTER, "æbler", WordCategory.NOUN),
                    DanishWord("læse", "[ˈlɛːsə]", "to read", null, null, WordCategory.VERB),
                    DanishWord("være", "[ˈvɛːɐ]", "to be", null, null, WordCategory.VERB),
                    DanishWord("æg", "[ˈɛɡ̊ˀ]", "egg", Gender.NEUTER, "æg", WordCategory.NOUN),
                    DanishWord("sætte", "[ˈsɛdə]", "to set/put", null, null, WordCategory.VERB)
                ),
                pronunciationNotes = "The letter Æ is the 27th letter of the Danish alphabet, coming after Z. It represents an open front unrounded vowel, similar to the 'a' in 'cat' but more open. It's unique to Nordic languages."
            ),
            DanishLetter(
                uppercase = "Ø",
                lowercase = "ø",
                ipa = "[ø] or [øː]",
                englishApproximation = "like German 'ö' or French 'eu'",
                position = 28,
                isSpecial = true,
                exampleWords = listOf(
                    DanishWord("øl", "[ˈøˀl]", "beer", Gender.COMMON, "øl", WordCategory.NOUN),
                    DanishWord("brød", "[ˈb̥ʁœð]", "bread", Gender.NEUTER, "brød", WordCategory.NOUN),
                    DanishWord("høj", "[ˈhɔjˀ]", "high", null, null, WordCategory.ADJECTIVE),
                    DanishWord("øje", "[ˈɔjə]", "eye", Gender.NEUTER, "øjne", WordCategory.NOUN),
                    DanishWord("øre", "[ˈøːɐ]", "ear", Gender.NEUTER, "ører", WordCategory.NOUN)
                ),
                pronunciationNotes = "The letter Ø is the 28th letter of the Danish alphabet. It represents a front rounded vowel, similar to German 'ö' or French 'eu'. Round your lips as if saying 'o' but try to say 'e'."
            ),
            DanishLetter(
                uppercase = "Å",
                lowercase = "å",
                ipa = "[ɔ̽ˀ] or [ɔː]",
                englishApproximation = "like 'aw' in 'law'",
                position = 29,
                isSpecial = true,
                exampleWords = listOf(
                    DanishWord("år", "[ˈɔˀɐ]", "year", Gender.NEUTER, "år", WordCategory.NOUN),
                    DanishWord("få", "[ˈfɔˀ]", "to get/few", null, null, WordCategory.VERB),
                    DanishWord("gå", "[ˈɡ̊ɔˀ]", "to go/walk", null, null, WordCategory.VERB),
                    DanishWord("blå", "[ˈb̥lɔˀ]", "blue", null, null, WordCategory.ADJECTIVE),
                    DanishWord("står", "[ˈsd̥ɔːˀɐ]", "stands", null, null, WordCategory.VERB)
                ),
                pronunciationNotes = "The letter Å is the 29th and LAST letter of the Danish alphabet. It represents a back rounded vowel, similar to 'aw' in 'law'. Historically, it replaced 'aa' in Danish spelling."
            )
        )
    }
    
    private fun createLetter(
        upper: String,
        lower: String,
        ipa: String,
        approx: String,
        pos: Int,
        special: Boolean
    ): DanishLetter {
        return DanishLetter(
            uppercase = upper,
            lowercase = lower,
            ipa = ipa,
            englishApproximation = approx,
            position = pos,
            isSpecial = special,
            exampleWords = emptyList(),
            pronunciationNotes = "Standard Danish letter with typical pronunciation patterns."
        )
    }
    
    fun getSpecialLetters(): List<DanishLetter> {
        return getAllLetters().filter { it.isSpecial }
    }
    
    fun getLetterByPosition(position: Int): DanishLetter? {
        return getAllLetters().find { it.position == position }
    }
}
