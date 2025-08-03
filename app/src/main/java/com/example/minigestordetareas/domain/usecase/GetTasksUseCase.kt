package com.example.minigestordetareas.domain.usecase

import com.example.minigestordetareas.domain.model.Task
import com.example.minigestordetareas.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow

class GetTasksUseCase(
    private val repository: TaskRepository
){
    operator fun invoke(): Flow<List<Task>> {
        return repository.getAllTasks()
    }
}