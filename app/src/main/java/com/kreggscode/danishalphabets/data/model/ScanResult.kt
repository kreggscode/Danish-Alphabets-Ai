package com.kreggscode.danishalphabets.data.model

data class ScanResult(
    val englishName: String,
    val danishTranslation: String,
    val ipa: String,
    val gender: Gender?,
    val plural: String?,
    val relatedWords: List<DanishWord>
)
