package com.techstackatlas.androidui.components.lists

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun FruitLazyColumnSample() {
    val fruits = listOf("Apple", "Banana", "Cherry", "Grape", "Lemon", "Mango", "Orange", "Pear")
    Box(Modifier.height(260.dp)) {
        LazyColumn(Modifier.fillMaxWidth()) {
            items(fruits) { fruit ->
                Text(fruit, Modifier.padding(16.dp), style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DividerLazyColumnSample() {
    val tasks = listOf("Buy milk", "Call Sam", "Read a chapter", "Water the plants", "Plan the trip")
    Box(Modifier.height(260.dp)) {
        LazyColumn(Modifier.fillMaxWidth()) {
            items(tasks) { task ->
                Text(task, Modifier.padding(16.dp))
                HorizontalDivider()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IconRowSample() {
    ListItem(
        headlineContent = { Text("Notifications") },
        supportingContent = { Text("Choose which alerts you get") },
        leadingContent = { Icon(Icons.Filled.Notifications, contentDescription = null) },
    )
}

@Preview(showBackground = true)
@Composable
fun SettingsListSample() {
    val rows = listOf(
        Triple(Icons.Filled.Person, "Account", "Name and photo"),
        Triple(Icons.Filled.Notifications, "Notifications", "Sounds and alerts"),
        Triple(Icons.Filled.Email, "Messages", "Inbox and replies"),
        Triple(Icons.Filled.Settings, "General", "Language and theme"),
    )
    Box(Modifier.height(260.dp)) {
        LazyColumn(Modifier.fillMaxWidth()) {
            items(rows) { (icon, title, subtitle) ->
                ListItem(
                    headlineContent = { Text(title) },
                    supportingContent = { Text(subtitle) },
                    leadingContent = { Icon(icon, contentDescription = null) },
                )
                HorizontalDivider()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChipsLazyRowSample() {
    val topics = listOf("Kotlin", "Compose", "XML", "Gradle", "Room", "Retrofit", "Testing")
    LazyRow(
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(topics) { topic ->
            SuggestionChip(onClick = { }, label = { Text(topic) })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardsLazyRowSample() {
    val lessons = listOf("Lesson 1", "Lesson 2", "Lesson 3", "Lesson 4", "Lesson 5")
    LazyRow(
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(lessons) { lesson ->
            Card {
                Box(Modifier.height(100.dp).padding(16.dp), contentAlignment = Alignment.Center) {
                    Text(lesson, style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ItemGridSample() {
    val names = (1..12).map { "Item $it" }
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.height(260.dp),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(names) { name ->
            Box(
                Modifier
                    .height(72.dp)
                    .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center,
            ) {
                Text(name, color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }
    }
}
