package com.example.myapplication.jetpackcompose.intentsPlayground


import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import coil3.compose.AsyncImage
import com.example.myapplication.DetailActivity
import com.example.myapplication.ui.theme.MyApplicationTheme

class IntentActivity : ComponentActivity() {


    // ViewModel Instance(C03)
    private val viewModel: ImageViewModel by viewModels()
//    1. Standard: Creates a new Activity instance every time.
//    2. SingleTop: Reuses the instance if it's already at the top; otherwise creates a new one.
//    3. SingleTask: Reuses an existing instance and clears all Activities above it.
//    4. SingleInstance: Runs the Activity in its own isolated task.
//    5. SingleInstancePerTask: Keeps the Activity as the task's root, allowing instances in multiple tasks.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        println("onCreate() called!")
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme() {

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    AsyncImage(
                        model = viewModel.uri,
                        contentDescription = null
                    )
                    Text("Main Activity")
                    Button(
                        onClick = {
                            val intent = Intent(
                                applicationContext,
                                DetailActivity::class.java
                            )
                            startActivity(intent)
                        }
                    ) {
                        Text("Go to Second Activity")
                    }
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW)
                            intent.data = Uri.parse("https://neatroots.com/mentorship-program/")
                            startActivity(intent)
                        }
                    ) {
                        Text("AnDev Formula Link")
                    }

                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_MAIN)
                            intent.setPackage("com.google.android.apps.maps")
                            try {
                                startActivity(intent)
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }

                        }
                    ) {
                        Text("Open Maps App")
                    }

                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_SEND)
                            intent.type = "text/plain"
                            intent.putExtra(
                                Intent.EXTRA_TEXT,
                                "Hi! I am from Mission Android 2026!"
                            )
                            startActivity(Intent.createChooser(intent, "Share Via"))
                        }
                    ) {

                        Text("Send Text Message")
                    }
                }

            }
        }

        val uri = if (Build.VERSION.SDK_INT >= 33) {
            intent.getParcelableExtra(
                Intent.EXTRA_STREAM,
                Uri::class.java
            )
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Uri>(
                Intent.EXTRA_STREAM
            )
        }

        viewModel.updateUri(uri)

    }
}
