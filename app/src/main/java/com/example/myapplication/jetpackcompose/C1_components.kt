package com.example.myapplication.jetpackcompose

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TextExample() {
    Text( // Composable used to display text on screen
        text = "This is first component",
        color = Color.Blue,
        fontSize = 13.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Cursive,
        textAlign = TextAlign.Center
    )
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun TextFieldExample() {
    var name by remember { mutableStateOf("") }
    TextField(
        value = name,
        onValueChange = {name=it},
        label = {Text(text="Enter your text here")},
//        singleLine = true,
        shape = CircleShape,
        colors = TextFieldDefaults.colors(

        )
    )
    
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun OutlinedTextFieldExample() {
    var value by remember{mutableStateOf(("This is the default text"))}
    OutlinedTextField(
        value=value,
        onValueChange = {value=it}

    )
}