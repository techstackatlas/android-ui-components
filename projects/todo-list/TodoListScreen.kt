package com.techstackatlas.androidui.projects.todolist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

private data class Task(val id: Int, val title: String, val done: Boolean = false) : java.io.Serializable

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, widthDp = 360, heightDp = 720)
@Composable
fun TodoListScreen() {
    var text by rememberSaveable { mutableStateOf("") }
    // Task is Serializable, so rememberSaveable can keep the whole list.
    var tasks by rememberSaveable {
        mutableStateOf(
            listOf(
                Task(1, "Buy milk"),
                Task(2, "Walk the dog", done = true),
                Task(3, "Read a chapter"),
                Task(4, "Call mum"),
            ),
        )
    }
    var nextId by rememberSaveable { mutableIntStateOf(5) }
    val tasksLeft = tasks.count { !it.done }

    Scaffold(topBar = { TopAppBar(title = { Text("To-do list") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text("New task") },
                    singleLine = true,
                    modifier = Modifier.weight(1f),
                )
                Button(onClick = {
                    if (text.isNotBlank()) {
                        tasks = tasks + Task(nextId, text.trim())
                        nextId++
                        text = ""
                    }
                }) { Text("Add") }
            }
            Text(
                "$tasksLeft tasks left",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(vertical = 12.dp),
            )
            // LazyColumn only draws the rows that are on screen.
            LazyColumn(Modifier.fillMaxWidth()) {
                items(tasks, key = { it.id }) { task ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = task.done,
                            onCheckedChange = { checked ->
                                tasks = tasks.map { if (it.id == task.id) it.copy(done = checked) else it }
                            },
                        )
                        Text(
                            task.title,
                            modifier = Modifier.weight(1f),
                            textDecoration = if (task.done) TextDecoration.LineThrough else TextDecoration.None,
                        )
                        IconButton(onClick = {
                            tasks = tasks.filter { it.id != task.id }
                        }) { Icon(Icons.Filled.Delete, contentDescription = "Delete ${task.title}") }
                    }
                }
            }
        }
    }
}
