package com.example.myapplication.jetpackcompose

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

//@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun RowLayoutExample() {
    Row(
        modifier = Modifier.fillMaxSize(),
//        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically

    ) {
        Text(text = "Apple", fontSize = 30.sp)
        Text(text = "Grapes", fontSize = 30.sp)
        Text(text = "Banana", fontSize = 30.sp)

    }
}

//@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun ColumnLayoutExample() {
    Column(
        modifier = Modifier.fillMaxSize(),
//        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Apple", fontSize = 30.sp)
        Text(text = "Grapes", fontSize = 30.sp)
        Text(text = "Banana", fontSize = 30.sp)

    }
}

//@Preview(showSystemUi = true, showBackground = true)
@Composable
fun BoxLayoutExample() {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Apple",
            fontSize = 30.sp,
            modifier = Modifier.align(alignment = Alignment.Center)
        )
        Text(
            text = "Grapes",
            fontSize = 30.sp,
            modifier = Modifier.align(Alignment.CenterStart)
        )
        Text(
            text = "Banana",
            fontSize = 30.sp,
            modifier = Modifier.align(Alignment.BottomEnd)

        )
    }
}