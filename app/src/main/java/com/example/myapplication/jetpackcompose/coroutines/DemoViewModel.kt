package com.example.myapplication.jetpackcompose.coroutines

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DemoViewModel : ViewModel(){
    var isLoading by mutableStateOf(false)
        private set
    var result by mutableStateOf("Nothing Loaded yet")

    fun loadBlocking(){
        Log.d("DEMO", "loadBlocking on ${Thread.currentThread().name}")
        isLoading = true
        Thread.sleep(3000)
        result = "Loaded (blocking)"
        isLoading = false
    }

    fun loadWithCoroutine(){
        if(isLoading)return
        viewModelScope.launch {
            Log.d("DEMO", "launch body on ${Thread.currentThread().name}")
            isLoading = true
            try {
                result = fetchData()
            }
            finally {
                isLoading = false
                Log.d("DEMO", "load finished or cancelled")
            }
        }
    }

    fun loadOnIoThread(){
        if(isLoading)return
        viewModelScope.launch {
            isLoading = true;
            try {
                result = withContext(Dispatchers.IO){
                    Log.d("DEMO", "inside withContext on ${Thread.currentThread().name}")
                    Thread.sleep(3000) // blocks, but a worker thread, not main
                    "Loaded (IO thread)"
                }
            }
            finally {
                isLoading = false
            }
        }
    }

    private suspend fun fetchData(): String {
        delay(3000) // pretend network call; suspends, does not block
        return "Loaded (coroutine)"
    }

    override fun onCleared() {
        Log.d("DEMO", "ViewModel cleared")
    }
}