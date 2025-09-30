package com.example.authapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import trial.com.authapp.UserPreferences

@Composable
fun HomeScreen(userPrefs: UserPreferences, onLogout: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Home Screen")
        Spacer(Modifier.height(12.dp))
        Button(onClick = { onLogout() }) { Text("Logout") }
    }
}
