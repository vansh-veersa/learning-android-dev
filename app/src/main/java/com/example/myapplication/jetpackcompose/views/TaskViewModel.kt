package com.example.myapplication.jetpackcompose.views

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import kotlin.random.Random


data class Task(val id:Int, val title: String)

class TaskViewModel : ViewModel(){
    var list = mutableStateListOf<Task>()
        private set

    fun addTask(title:String){
        if(title.isBlank())return
        list.add(Task(id = Random.nextInt(1, Int.MAX_VALUE),title = title))
    }

    fun removeTask(id:Int){
        list.removeIf { it.id==id }
    }
}