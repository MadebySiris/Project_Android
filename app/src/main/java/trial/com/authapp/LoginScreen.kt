package com.example.authapp

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import trial.com.authapp.UserPreferences

@Composable
fun LoginScreen(userPrefs: UserPreferences, onSuccess: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    var email by remember { mutableStateOf("") }
    var pw by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Login")
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(email, { email = it }, label = { Text("Email") })
        OutlinedTextField(pw, { pw = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            scope.launch {
                val user = userPrefs.getUser()
                if (user != null && user.email == email && user.password == pw) {
                    Toast.makeText(ctx, "Login success", Toast.LENGTH_SHORT).show()
                    onSuccess()
                } else {
                    Toast.makeText(ctx, "Wrong credentials", Toast.LENGTH_SHORT).show()
                }
            }
        }) { Text("Login") }
    }
}
