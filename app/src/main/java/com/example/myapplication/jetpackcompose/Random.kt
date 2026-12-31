package com.example.myapplication.jetpackcompose

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.jetpackcompose.views.CounterViewModel

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BgPadding() {
    Text("this is a text", modifier = Modifier
        .fillMaxWidth()
        .background(Color.Green)
        .padding(16.dp)
    )
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WeightExample() {
    Row (
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("This is the first text", modifier = Modifier.background(Color.Green))
        Text("This is the second Text", modifier = Modifier
            .background(Color.Blue)
            .weight(1f))
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Counter() {
    var count by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            10.dp,
            alignment = Alignment.CenterVertically
        )
    ) {
        Text("$count")
        Button(
            onClick = {count++},
            enabled = count<10
        ) {
            Text("increment")
        }
        Button(
            onClick = {count--},
            enabled = count>0
        ) {
            Text("decrement")
        }
    }
}
//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Counter2(viewModel: CounterViewModel = viewModel()) {
    Log.d("Component", "Component Function Ran")
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            10.dp,
            alignment = Alignment.CenterVertically
        )
    ) {
        Text("${viewModel.count}")
        Button(
            onClick = {viewModel.increment()},
            enabled = viewModel.count<10
        ) {
            Text("increment")
        }
        Button(
            onClick = viewModel::decrement,
            enabled = viewModel.count>0
        ) {
            Text("decrement")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NameParent() {
    var name by remember {mutableStateOf("")}
    NameInput(name, {it->name=it})

}

@Composable
fun NameInput(name:String, onChange:(String)->Unit) {
    TextField(value = name, onValueChange = onChange)
}