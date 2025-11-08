package com.kreggscode.danishalphabets.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Alphabet : Screen("alphabet")
    object LetterDetail : Screen("letter_detail/{position}") {
        fun createRoute(position: Int) = "letter_detail/$position"
    }
    object Words : Screen("words")
    object Scanner : Screen("scanner")
    object Chat : Screen("chat")
    object SpecialLetters : Screen("special_letters")
    object Phrases : Screen("phrases")
    object Numbers : Screen("numbers")
    object Culture : Screen("culture")
}
