package com.kreggscode.danishalphabets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.kreggscode.danishalphabets.ui.alphabet.AlphabetScreen
import com.kreggscode.danishalphabets.ui.alphabet.LetterDetailScreen
import com.kreggscode.danishalphabets.ui.chat.ChatScreen
import com.kreggscode.danishalphabets.ui.home.HomeScreen
import com.kreggscode.danishalphabets.ui.navigation.Screen
import com.kreggscode.danishalphabets.ui.theme.DanishAlphabetsTheme
import com.kreggscode.danishalphabets.ui.words.WordsScreen
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Install splash screen
        installSplashScreen()
        
        // Enable edge-to-edge
        enableEdgeToEdge()
        
        setContent {
            var isDarkMode by remember { mutableStateOf(false) }
            
            DanishAlphabetsTheme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route
                    ) {
                        composable(Screen.Home.route) {
                            HomeScreen(
                                onNavigate = { route -> navController.navigate(route) },
                                onScannerClick = { navController.navigate(Screen.Scanner.route) },
                                isDarkMode = isDarkMode,
                                onThemeToggle = { isDarkMode = !isDarkMode }
                            )
                        }
                        
                        composable(Screen.Alphabet.route) {
                            AlphabetScreen(
                                onBackClick = { navController.popBackStack() },
                                onLetterClick = { position ->
                                    navController.navigate(Screen.LetterDetail.createRoute(position))
                                }
                            )
                        }
                        
                        composable(
                            route = Screen.LetterDetail.route,
                            arguments = listOf(
                                navArgument("position") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val position = backStackEntry.arguments?.getInt("position") ?: 1
                            LetterDetailScreen(
                                position = position,
                                onBackClick = { navController.popBackStack() },
                                onAskAI = { letter ->
                                    navController.navigate(Screen.Chat.route)
                                }
                            )
                        }
                        
                        composable(Screen.Words.route) {
                            WordsScreen(
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                        
                        composable(Screen.Chat.route) {
                            ChatScreen(
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                        
                        composable(Screen.Scanner.route) {
                            ScannerPlaceholderScreen(
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                        
                        composable(Screen.SpecialLetters.route) {
                            SpecialLettersScreen(
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                        
                        composable(Screen.Phrases.route) {
                            PhrasesScreen(
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                        
                        composable(Screen.Numbers.route) {
                            NumbersScreen(
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                        
                        composable(Screen.Culture.route) {
                            CultureScreen(
                                onBackClick = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }
        }
    }
}

@androidx.compose.material3.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun ScannerPlaceholderScreen(onBackClick: () -> Unit) {
    androidx.compose.material3.Scaffold(
        topBar = {
            androidx.compose.material3.TopAppBar(
                title = { androidx.compose.material3.Text("Scanner") },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBackClick) {
                        androidx.compose.material3.Icon(
                            androidx.compose.material.icons.Icons.Default.ArrowBack,
                            "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        androidx.compose.foundation.layout.Box(
            modifier = androidx.compose.ui.Modifier
                .fillMaxSize()
                .androidx.compose.foundation.layout.padding(padding),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            androidx.compose.material3.Text("Scanner feature - Camera integration ready")
        }
    }
}

@androidx.compose.material3.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun SpecialLettersScreen(onBackClick: () -> Unit) {
    androidx.compose.material3.Scaffold(
        topBar = {
            androidx.compose.material3.TopAppBar(
                title = { androidx.compose.material3.Text("Special Letters: Æ Ø Å") },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBackClick) {
                        androidx.compose.material3.Icon(
                            androidx.compose.material.icons.Icons.Default.ArrowBack,
                            "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        androidx.compose.foundation.layout.Box(
            modifier = androidx.compose.ui.Modifier
                .fillMaxSize()
                .androidx.compose.foundation.layout.padding(padding),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            androidx.compose.material3.Text("Special Danish letters Æ, Ø, Å details")
        }
    }
}

@androidx.compose.material3.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun PhrasesScreen(onBackClick: () -> Unit) {
    androidx.compose.material3.Scaffold(
        topBar = {
            androidx.compose.material3.TopAppBar(
                title = { androidx.compose.material3.Text("Common Phrases") },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBackClick) {
                        androidx.compose.material3.Icon(
                            androidx.compose.material.icons.Icons.Default.ArrowBack,
                            "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        androidx.compose.foundation.layout.Box(
            modifier = androidx.compose.ui.Modifier
                .fillMaxSize()
                .androidx.compose.foundation.layout.padding(padding),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            androidx.compose.material3.Text("Danish phrases and expressions")
        }
    }
}

@androidx.compose.material3.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun NumbersScreen(onBackClick: () -> Unit) {
    androidx.compose.material3.Scaffold(
        topBar = {
            androidx.compose.material3.TopAppBar(
                title = { androidx.compose.material3.Text("Danish Numbers") },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBackClick) {
                        androidx.compose.material3.Icon(
                            androidx.compose.material.icons.Icons.Default.ArrowBack,
                            "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        androidx.compose.foundation.layout.Box(
            modifier = androidx.compose.ui.Modifier
                .fillMaxSize()
                .androidx.compose.foundation.layout.padding(padding),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            androidx.compose.material3.Text("Danish counting system (base-20)")
        }
    }
}

@androidx.compose.material3.OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun CultureScreen(onBackClick: () -> Unit) {
    androidx.compose.material3.Scaffold(
        topBar = {
            androidx.compose.material3.TopAppBar(
                title = { androidx.compose.material3.Text("Danish Culture") },
                navigationIcon = {
                    androidx.compose.material3.IconButton(onClick = onBackClick) {
                        androidx.compose.material3.Icon(
                            androidx.compose.material.icons.Icons.Default.ArrowBack,
                            "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->
        androidx.compose.foundation.layout.Box(
            modifier = androidx.compose.ui.Modifier
                .fillMaxSize()
                .androidx.compose.foundation.layout.padding(padding),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            androidx.compose.material3.Text("Danish culture and customs")
        }
    }
}
