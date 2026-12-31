package com.example.myapplication.jetpackcompose.intentsPlayground

import android.net.Uri
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue

class ImageViewModel: ViewModel(){
    var uri: Uri? by mutableStateOf(null)
        private set

    fun updateUri(newUri:Uri?){
        uri = newUri
    }
}