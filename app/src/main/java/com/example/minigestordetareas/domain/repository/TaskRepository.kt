package com.example.minigestordetareas.domain.repository

import com.example.minigestordetareas.domain.model.Task
import kotlinx.coroutines.flow.Flow

// Define lo que se espera que haga el repositorio,
// sin importar si usa Room, Firebase o cualquier otra fuente de datos. Por eso se usa en domain.
// Es usada por los casos de uso.

interface TaskRepository {

    fun getAllTasks(): Flow<List<Task>>
    suspend fun insertTask(task: Task)
    suspend fun updateTask(task: Task)
    suspend fun deleteTask(task: Task)

}