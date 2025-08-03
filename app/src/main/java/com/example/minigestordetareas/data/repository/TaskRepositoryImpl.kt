package com.example.minigestordetareas.data.repository

import com.example.minigestordetareas.data.local.TaskDao
import com.example.minigestordetareas.data.local.TaskEntity
import com.example.minigestordetareas.data.local.toDomain
import com.example.minigestordetareas.data.local.toEntity
import com.example.minigestordetareas.domain.model.Task
import com.example.minigestordetareas.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

//  Es como un “puente” entre Room y el dominio.

class TaskRepositoryImpl(
    private val dao: TaskDao
) : TaskRepository{

    override fun getAllTasks(): Flow<List<Task>> {
        return dao.getAllTasks().map { taskEntities ->
            taskEntities.map {it.toDomain()}
        }
    }

    override suspend fun insertTask(task: Task) {
        dao.insertTask(task.toEntity())
    }

    override suspend fun updateTask(task: Task) {
        dao.updateTask(task.toEntity())
    }

    override suspend fun deleteTask(task: Task) {
        dao.deleteTask(task.toEntity())
    }
}
