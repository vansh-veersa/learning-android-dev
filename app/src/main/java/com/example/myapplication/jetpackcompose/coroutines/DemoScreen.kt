package com.example.myapplication.jetpackcompose.coroutines

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun DemoScreen(modifier: Modifier = Modifier, vm: DemoViewModel = viewModel()) {
    var clicks by remember { mutableIntStateOf(0) }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Clicks: $clicks")
        Button(onClick = { clicks++ }) { Text("Tap me (is the UI alive?)") }

        Text(vm.result)
        if (vm.isLoading) CircularProgressIndicator()

        Button(onClick = vm::loadBlocking) { Text("Load (blocking, BAD)") }
        Button(onClick = vm::loadWithCoroutine) { Text("Load (coroutine)") }
        Button(onClick = vm::loadOnIoThread) { Text("Load (IO thread)") }
    }
}