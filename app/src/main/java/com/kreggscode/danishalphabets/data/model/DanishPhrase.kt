package com.kreggscode.danishalphabets.data.model

data class DanishPhrase(
    val danish: String,
    val ipa: String,
    val english: String,
    val category: PhraseCategory,
    val formality: Formality,
    val usage: String
)
