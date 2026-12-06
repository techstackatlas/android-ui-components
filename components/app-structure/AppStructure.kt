package com.techstackatlas.androidui.components.appstructure

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun ScaffoldTopBarSample() {
    Scaffold(
        modifier = Modifier.width(320.dp).height(260.dp),
        topBar = { TopAppBar(title = { Text("My notes") }) },
    ) { padding ->
        Text("Nothing here yet", modifier = Modifier.padding(padding).padding(16.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun ScaffoldFabSample() {
    Scaffold(
        modifier = Modifier.width(320.dp).height(280.dp),
        topBar = { TopAppBar(title = { Text("My notes") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Icon(Icons.Default.Add, contentDescription = "Add note")
            }
        },
    ) { padding ->
        Text("Tap + to write a note", modifier = Modifier.padding(padding).padding(16.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun BackArrowTopBarSample() {
    Scaffold(
        modifier = Modifier.width(320.dp).height(260.dp),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Recipe") },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Share, contentDescription = "Share")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "More options")
                    }
                },
            )
        },
    ) { padding ->
        Text("Pancakes with berries", modifier = Modifier.padding(padding).padding(16.dp))
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun CenteredTitleSearchSample() {
    Scaffold(
        modifier = Modifier.width(320.dp).height(260.dp),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Discover") },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                },
            )
        },
    ) { padding ->
        Text("Picked for you today", modifier = Modifier.padding(padding).padding(16.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun BottomNavigationBarSample() {
    var selected by remember { mutableIntStateOf(0) }
    val labels = listOf("Home", "Favorites", "Profile")
    val icons = listOf(Icons.Default.Home, Icons.Default.Favorite, Icons.Default.Person)
    Scaffold(
        modifier = Modifier.width(320.dp).height(280.dp),
        bottomBar = {
            NavigationBar {
                labels.forEachIndexed { index, label ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Icon(icons[index], contentDescription = null) },
                        label = { Text(label) },
                    )
                }
            }
        },
    ) { padding ->
        Text("You are on: ${labels[selected]}", modifier = Modifier.padding(padding).padding(16.dp))
    }
}
