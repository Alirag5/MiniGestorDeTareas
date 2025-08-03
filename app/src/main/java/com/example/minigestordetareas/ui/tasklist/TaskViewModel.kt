package com.example.minigestordetareas.ui.tasklist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.minigestordetareas.domain.model.Task
import com.example.minigestordetareas.domain.usecase.TaskUseCases
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class TaskViewModel(
    private val taskUseCases: TaskUseCases
) : ViewModel() {

    // Estado observable para la UI (la lista de tareas)
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    init {
        loadTasks()
    }

    // Se llama al iniciar, observa los cambios de Room
    private fun loadTasks() {
        viewModelScope.launch {
            taskUseCases.getTasks().collectLatest { taskList ->
                _tasks.value = taskList
            }
        }
    }

    // Llama al caso de uso para agregar
    fun addTask(task: Task) {
        viewModelScope.launch {
            taskUseCases.addTask(task)
        }
    }

    // Llama al caso de uso para modificar una tarea
    fun updateTask(task: Task) {
        viewModelScope.launch {
            taskUseCases.updateTask(task)
        }
    }

    // Llama al caso de uso para eliminar
    fun deleteTask(task: Task) {
        viewModelScope.launch {
            taskUseCases.deleteTask(task)
        }
    }
}