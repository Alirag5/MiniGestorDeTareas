package com.example.minigestordetareas.data.local
// Operaciones de BDD
import androidx.room.*
import kotlinx.coroutines.flow.Flow
//  ¿Por qué usamos Flow?
//   Porque Jetpack Compose y Room trabajan muy bien con flujos de datos reactivos,
//   permitiéndonos observar cambios automáticamente sin tener que hacer “manual refresh”.
//   Define qué operaciones podemos hacer (insertar, obtener, actualizar, borrar).
@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks")
    fun getAllTasks(): Flow<List<TaskEntity>>  // Devuelve todas las tareas como Flow<List<TaskEntity>>, ideal para Compose + estado reactivo.

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity) // Inserta una tarea. Si ya existe (mismo ID), la reemplaza.

    @Update
    suspend fun updateTask(task: TaskEntity) // Actualiza una tarea existente (por ejemplo, marcar como completada).

    @Delete
    suspend fun deleteTask(task: TaskEntity) // Elimina una tarea.
}