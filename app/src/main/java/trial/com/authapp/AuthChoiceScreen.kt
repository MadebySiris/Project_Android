package com.example.authapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AuthChoiceScreen(onLogin: () -> Unit, onRegister: () -> Unit) {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Welcome!")
            Spacer(Modifier.height(16.dp))
            Button(onClick = onLogin, modifier = Modifier.fillMaxWidth(0.6f)) { Text("Login") }
            Spacer(Modifier.height(8.dp))
            Button(onClick = onRegister, modifier = Modifier.fillMaxWidth(0.6f)) { Text("Register") }
        }
    }
}
