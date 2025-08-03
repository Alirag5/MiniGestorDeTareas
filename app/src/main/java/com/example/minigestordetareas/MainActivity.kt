package com.example.minigestordetareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.minigestordetareas.data.local.TaskDatabase
import com.example.minigestordetareas.data.repository.TaskRepositoryImpl
import com.example.minigestordetareas.domain.usecase.AddTaskUseCase
import com.example.minigestordetareas.domain.usecase.DeleteTaskUseCase
import com.example.minigestordetareas.domain.usecase.GetTasksUseCase
import com.example.minigestordetareas.domain.usecase.TaskUseCases
import com.example.minigestordetareas.domain.usecase.UpdateTaskUseCase
import com.example.minigestordetareas.ui.tasklist.TaskListScreen
import com.example.minigestordetareas.ui.tasklist.TaskViewModel
import com.example.minigestordetareas.ui.tasklist.TaskViewModelFactory
import com.example.minigestordetareas.ui.theme.MiniGestorDeTareasTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //  Acceso al DAO
        val dao = TaskDatabase.getDatabase(applicationContext).taskDao()

        //  Repository
        val repository = TaskRepositoryImpl(dao)

        //  Casos de uso
        val taskUseCases = TaskUseCases(
            getTasks = GetTasksUseCase(repository),
            addTask = AddTaskUseCase(repository),
            updateTask = UpdateTaskUseCase(repository),
            deleteTask = DeleteTaskUseCase(repository)
        )

        //  ViewModel con Factory
        val factory = TaskViewModelFactory(taskUseCases)
        val viewModel = ViewModelProvider(this, factory)[TaskViewModel::class.java]

        //  Set UI
        setContent {
            MiniGestorDeTareasTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        TaskListScreen(
                            viewModel = viewModel,
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}
