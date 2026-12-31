package com.example.myapplication.jetpackcompose


import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.edit

class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sharedPreferences = getSharedPreferences(
            "LoginPrefs",
            Context.MODE_PRIVATE
        )

        // Check whether credentials were previously stored.
        var savedEmail by mutableStateOf( sharedPreferences.getString("email", null))
        var savedPassword by mutableStateOf(sharedPreferences.getString("password", null))

        setContent {
            MaterialTheme {
                LoginScreen(
                    credentialsExist = !savedEmail.isNullOrBlank() &&
                            !savedPassword.isNullOrBlank(),
                    existingEmail = savedEmail,
                    onLogin = { email, password ->

                        // Update SharedPreferences after login.
                        sharedPreferences.edit {
                            putString("email", email)
                            putString("password", password)
                        }

                        Toast.makeText(
                            this,
                            "Login successful!",
                            Toast.LENGTH_SHORT
                        ).show()
                        val intent = Intent().apply{
                            putExtra("EMAIL",email)
                        }
                        setResult(Activity.RESULT_OK,intent)
                        finish()
                    },
                    onClearData = {
                        sharedPreferences.edit { clear() }
                        savedEmail = null
                    }
                )
            }
        }
    }
}

@Composable
fun LoginScreen(
    credentialsExist: Boolean,
    existingEmail: String?,
    onLogin: (String, String) -> Unit,
    onClearData:()->Unit
) {
//    val activity = LocalContext.current as? Activity
    var email by remember(existingEmail) { mutableStateOf(existingEmail?:"") }
    var password by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Welcome Back!",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (credentialsExist)
                "Previous credentials are stored. Please log in again."
            else
                "Please enter your credentials.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                errorMessage = ""
            },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                errorMessage = ""
            },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {
                if (email.isBlank() || password.isBlank()) {
                    errorMessage = "Please enter email and password"
                } else {
                    onLogin(email, password)
                    errorMessage = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClearData,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Clear Data")
        }
    }
}
