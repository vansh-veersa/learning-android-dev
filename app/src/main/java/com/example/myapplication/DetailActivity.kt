package com.example.myapplication

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class DetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val name = intent.getStringExtra("name")
        val email = getSharedPreferences("LoginPrefs", Context.MODE_PRIVATE).getString("email","")

        println("name: $name")
        println("email: $email")
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DetailScreen(
                        name = if(name.isNullOrEmpty())"Unkown" else name,
                        email = if(email.isNullOrEmpty())"Unkown@gmail.com" else email,
                        modifier = Modifier.padding(innerPadding),
                        onClose = { finish() }
                    )
                }
            }
        }
    }
}

@Composable
fun DetailScreen(name: String, email: String, modifier: Modifier = Modifier, onClose: () -> Unit) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(name, color = Color.Black)
        Text(email, color = Color.Black)
        Button(onClose) { Text("Close") }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun DetailScreenPReview() {
    DetailScreen("Vansh", "vansh@gmail.com", Modifier){ }
}

@Composable
fun Greeting2(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

//@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    MyApplicationTheme {
        Greeting2("Android")
    }
}