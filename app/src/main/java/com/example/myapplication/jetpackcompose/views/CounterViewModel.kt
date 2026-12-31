package com.example.myapplication.jetpackcompose.views

import android.util.Log
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class CounterViewModel: ViewModel() {
    var count by mutableIntStateOf(0)
        private set

    init {
        Log.d("CounterViewModel","Initialised")
    }

    fun increment(){
        count++
    }

    fun decrement(){
        count--;
    }
}