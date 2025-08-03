package com.example.minigestordetareas.domain.usecase

import com.example.minigestordetareas.domain.model.Task
import com.example.minigestordetareas.domain.repository.TaskRepository

class AddTaskUseCase (
    private val repository: TaskRepository
){
    suspend operator fun invoke(task: Task){
        repository.insertTask(task)
    }
}