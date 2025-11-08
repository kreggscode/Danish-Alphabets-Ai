package com.kreggscode.danishalphabets.data.model

data class DanishWord(
    val danish: String,
    val ipa: String,
    val english: String,
    val gender: Gender? = null,
    val plural: String? = null,
    val category: WordCategory,
    val exampleSentence: DanishSentence? = null
)
