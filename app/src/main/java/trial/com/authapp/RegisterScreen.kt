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
import trial.com.authapp.User
import trial.com.authapp.UserPreferences

@Composable
fun RegisterScreen(userPrefs: UserPreferences, onDone: () -> Unit) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    var first by remember { mutableStateOf("") }
    var last by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pw by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Register")
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(first, { first = it }, label = { Text("First Name") })
        OutlinedTextField(last, { last = it }, label = { Text("Last Name") })
        OutlinedTextField(dob, { dob = it }, label = { Text("Date of Birth") })
        OutlinedTextField(email, { email = it }, label = { Text("Email") })
        OutlinedTextField(pw, { pw = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(12.dp))
        Button(onClick = {
            if (first.length < 3 || first.length > 30) {
                Toast.makeText(ctx, "First name must be 3–30 chars", Toast.LENGTH_SHORT).show()
            } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(ctx, "Invalid email", Toast.LENGTH_SHORT).show()
            } else if (pw.length < 6) {
                Toast.makeText(ctx, "Password too short", Toast.LENGTH_SHORT).show()
            } else {
                scope.launch {
                    userPrefs.saveUser(User(first, last, dob, email, pw))
                    Toast.makeText(ctx, "Registered!", Toast.LENGTH_SHORT).show()
                    onDone()
                }
            }
        }) { Text("Submit") }
    }
}
