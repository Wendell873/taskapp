package com.example.taskapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.taskapp.data.Task

class TaskViewModel: ViewModel() {
    private val _taskUpdate = MutableLiveData<Task?>()
    val taskUpdate: LiveData<Task?> get() = _taskUpdate

    fun setUpdateTask(task: Task) {
        _taskUpdate.value = task
    }
}
