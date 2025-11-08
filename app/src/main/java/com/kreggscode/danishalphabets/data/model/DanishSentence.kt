package com.kreggscode.danishalphabets.data.model

data class DanishSentence(
    val danish: String,
    val ipa: String,
    val english: String,
    val literal: String? = null,
    val context: String
)
