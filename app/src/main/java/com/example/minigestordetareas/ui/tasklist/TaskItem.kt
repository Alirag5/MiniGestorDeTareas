package com.example.minigestordetareas.ui.tasklist

// Importaciones necesarias para Composables y Material Design
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.minigestordetareas.domain.model.Task

@Composable
fun TaskItem(
    task: Task,                    // 👈 La tarea individual que se va a mostrar
    onDoneChange: (Task) -> Unit,  // 👈 Callback para actualizar si está marcada como “hecha”
    onDelete: () -> Unit           // 👈 Callback para borrar la tarea
) {
    Card( // 📦 Componente visual con bordes redondeados y elevación
        elevation = CardDefaults.cardElevation(4.dp),  // 👈 Le da sombra de 4.dp
        modifier = Modifier.fillMaxWidth()             // 👈 Ocupa todo el ancho de la pantalla
    ) {
        Row( // 📐 Distribuye los elementos en fila dentro de la tarjeta
            modifier = Modifier
                .padding(8.dp)                         // 👈 Agrega margen interno de 8dp
                .fillMaxWidth(),                       // 👈 La fila ocupa todo el ancho
            horizontalArrangement = Arrangement.SpaceBetween // 👈 Espacia elementos entre extremos
        ) {
            Column(modifier = Modifier.weight(1f)) {   // 📏 Columna para el texto (ocupa todo el espacio restante)
                Text(
                    text = task.title,                      // 👈 Muestra el título de la tarea
                    style = MaterialTheme.typography.titleMedium // 👈 Estilo de texto para título
                )
                if (task.description.isNotBlank()) {   // 👈 Solo muestra la descripción si no está vacía
                    Text(
                        text = task.description,            // 👈 Texto de la descripción
                        style = MaterialTheme.typography.bodyMedium // 👈 Estilo para texto normal
                    )
                }
            }

            // 📦 Fila que contiene los controles de “hecho” y “eliminar”
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(                                   // ✅ Checkbox para marcar tarea como hecha
                    checked = task.isDone,                  // 👈 Muestra si está marcada o no
                    onCheckedChange = {                     // 👈 Cuando cambia, llama al callback
                        onDoneChange(task.copy(isDone = it)) // 👈 Crea copia de la tarea con el nuevo estado
                    }
                )
                IconButton(onClick = onDelete) {            // 🗑 Botón para eliminar la tarea
                    Icon(
                        Icons.Default.Delete,               // 👈 Ícono de basura
                        contentDescription = "Eliminar"     // 👈 Descripción accesible
                    )
                }
            }
        }
    }
}

