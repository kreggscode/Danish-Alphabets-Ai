package com.kreggscode.danishalphabets.data.model

data class DanishLetter(
    val uppercase: String,
    val lowercase: String,
    val ipa: String,
    val englishApproximation: String,
    val position: Int,
    val isSpecial: Boolean,
    val exampleWords: List<DanishWord>,
    val pronunciationNotes: String,
    val soundFile: String? = null
)
