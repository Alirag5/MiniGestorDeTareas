package com.example.minigestordetareas.ui.tasklist
// 📦 Paquete donde vive el ViewModelFactory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.minigestordetareas.domain.usecase.TaskUseCases
// 📥 Importaciones necesarias: ViewModel, ViewModelProvider y los casos de uso

// 🏭 Fábrica para crear instancias de TaskViewModel
class TaskViewModelFactory(
    private val taskUseCases: TaskUseCases // 👈 Recibe los casos de uso (lógica de negocio)
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST") // 🚨 Suprime una advertencia de casteo inseguro
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // 👆 Método que Android usa cuando necesita una instancia de un ViewModel

        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            // ✅ Verifica si el ViewModel que pide Android es TaskViewModel
            return TaskViewModel(taskUseCases) as T
            // 👉 Crea un TaskViewModel con los casos de uso y lo convierte (cast) a T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
        // ❌ Si alguien pide un ViewModel que no sea TaskViewModel, lanza un error
    }
}
