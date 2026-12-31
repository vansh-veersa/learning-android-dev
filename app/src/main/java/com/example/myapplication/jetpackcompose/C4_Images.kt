package com.example.myapplication.jetpackcompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.R
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment

@Composable
fun ImageExample() {
    Image(
        painter = painterResource(R.drawable.green_grass),
        contentDescription = "This is image of green grass",
        modifier = Modifier
            .padding(12.dp)
            .size(300.dp)
            .background(Color.Red)
            .clip(RoundedCornerShape(16.dp)),
        contentScale = ContentScale.FillBounds // crop fit(default) fillbounds
    )
}

//@Preview(showSystemUi = true, showBackground = true)
@Composable
fun IconExample(modifier: Modifier = Modifier) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Person icon",
            modifier = Modifier.size(100.dp)
        )

    }
}