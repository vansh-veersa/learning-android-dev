package com.example.myapplication.jetpackcompose

import android.app.Activity
import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.myapplication.DetailActivity
import com.example.myapplication.jetpackcompose.intentsPlayground.IntentActivity

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    val launcher =
        rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                val newEmail = result.data?.getStringExtra("EMAIL")
                if (!newEmail.isNullOrBlank()) {
                    Toast.makeText(context,"Got email",Toast.LENGTH_SHORT).show()
                }
            }
        }
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(value = name, onValueChange = { name = it })
        Button({
            val intent = Intent(context, DetailActivity::class.java)
            intent.putExtra("name", name)
            context.startActivity(intent)
        }) {
            Text("Open Detail")
        }

        Spacer(modifier = Modifier.height(30.dp))
        Button({
            val intent = Intent(context.applicationContext, IntentActivity::class.java)
            context.startActivity(intent)

        }) {
            Text("Open IntentActivity")
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button({
            val intent = Intent(context.applicationContext, LoginActivity::class.java)
            launcher.launch(intent)

        }) {
            Text("Open Login Page")
        }

    }
}