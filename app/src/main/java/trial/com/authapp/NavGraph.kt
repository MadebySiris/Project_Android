package com.example.authapp

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import trial.com.authapp.UserPreferences

@Composable
fun AppNav(userPrefs: UserPreferences) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "splash") {
        composable("splash") { SplashScreen { nav.navigate("auth") { popUpTo("splash") { inclusive = true } } } }
        composable("auth") { AuthChoiceScreen(
            onLogin = { nav.navigate("login") },
            onRegister = { nav.navigate("register") }
        ) }
        composable("register") { RegisterScreen(userPrefs = userPrefs) { nav.popBackStack() } }
        composable("login") { LoginScreen(userPrefs = userPrefs) { nav.navigate("home") } }
        composable("home") { HomeScreen(userPrefs = userPrefs) { nav.navigate("auth") { popUpTo("home") { inclusive = true } } } }
    }
}
