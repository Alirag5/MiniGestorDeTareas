package com.example.minigestordetareas.ui.tasklist

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.minigestordetareas.domain.model.Task
import com.example.minigestordetareas.ui.tasklist.TaskViewModel

@Composable
fun TaskListScreen(
    viewModel: TaskViewModel,       // Recibe el ViewModel para manejar la lógica de las tareas
    modifier: Modifier = Modifier   // Modifier opcional para personalizar el diseño desde afuera
) {
    val taskList by viewModel.tasks.collectAsState() // Observa la lista de tareas y actualiza la UI automáticamente

    var title by remember { mutableStateOf("") }        // Estado local para el campo de título
    var description by remember { mutableStateOf("") }  // Estado local para el campo de descripción

    Column( // Contenedor vertical para todos los elementos de la pantalla
        modifier = modifier
            .fillMaxSize()               // Ocupa toda la pantalla
            .background(Color.LightGray) // Le da un color de fondo gris claro a la pantalla
            .padding(16.dp)         // Margen interno de 16dp en todo el contenido
    ) {
        Text(
            text = "MINI GESTOR DE TAREAS",              // Texto del título de la pantalla
            style = MaterialTheme.typography.titleLarge  // Usa la tipografía grande del tema
        )

        Spacer(modifier = Modifier.height(8.dp))   // Espacio vertical de 8dp debajo del título

        OutlinedTextField(  // Campo de texto para ingresar el título de la tarea
            value = title,                           // Estado que guarda el texto escrito
            onValueChange = { title = it },          // Actualiza el estado al escribir
            label = { Text("Título") },       // Etiqueta que muestra “Título”
            modifier = Modifier.fillMaxWidth()       // Ocupa todo el ancho disponible
        )

        Spacer(modifier = Modifier.height(4.dp))    // Espacio de 4dp entre título y descripción

        OutlinedTextField(  // Campo de texto para la descripción (más alto)
            value = description,                       // Estado que guarda el texto escrito
            onValueChange = { description = it },      // Actualiza el estado al escribir
            label = { Text("Descripción") },    // Etiqueta que muestra “Descripción”
            modifier = Modifier
                .fillMaxWidth()                   // Ocupa todo el ancho
                .height(120.dp),          // más alto que el título
            maxLines = 5,                         //  permite escribir varias líneas
            singleLine = false                    // 👈 permite salto de línea
        )

        Spacer(modifier = Modifier.height(8.dp))      // Espacio de 8dp entre descripción y botón

        Button( // Botón para agregar la tarea
            onClick = {
                if (title.isNotBlank()) {                                             // Solo agrega si el título no está vacío
                    viewModel.addTask(Task(title = title, description = description)) // Llama al ViewModel para agregar la tarea
                    title = ""                                                        // Limpia el campo de título
                    description = ""                                                  // Limpia el campo de descripción
                }
            },
            modifier = Modifier.align(Alignment.End)        // Alinea el botón a la derecha
        ) {
            Text("Agregar")                          // Texto que muestra el botón
        }

        Spacer(modifier = Modifier.height(16.dp))     // Espacio de 16dp antes de la lista de tareas

        LazyColumn { // Lista de tareas desplazable
            items(taskList) { task ->                          // Itera sobre cada tarea de la lista
                TaskItem(                                      // Muestra cada tarea con su diseño
                    task = task,                               // Pasa la tarea actual
                    onDoneChange = { updatedTask ->            // Callback cuando se marca/desmarca como hecha
                        viewModel.updateTask(updatedTask)      // Actualiza en el ViewModel
                    },
                    onDelete = {                               // Callback cuando se toca el ícono de borrar
                        viewModel.deleteTask(task)             // Elimina la tarea en el ViewModel
                    }
                )
                Spacer(modifier = Modifier.height(8.dp))       // Espacio de 8dp entre tareas
            }
        }
    }
}

