package com.example.minigestordetareas.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.minigestordetareas.domain.model.Task

// Esta clase representa cómo se guarda la tarea en la base de datos (Room)
@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String, // CORREGIDO: debe ser String, no Int
    val isDone: Boolean = false
)

// Conversión de Entity → Dominio
fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,
        title = title,
        description = description,
        isDone = isDone
    )
}

// Conversión de Dominio → Entity
fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        title = title,
        description = description,
        isDone = isDone
    )
}
