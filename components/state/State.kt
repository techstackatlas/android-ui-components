package com.techstackatlas.androidui.components.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun CounterStateSample() {
    var count by remember { mutableIntStateOf(0) }
    Row(
        modifier = Modifier.width(320.dp).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        OutlinedButton(onClick = { count-- }) { Text("-") }
        Text("Count: $count", style = MaterialTheme.typography.titleLarge)
        Button(onClick = { count++ }) { Text("+") }
    }
}

@Preview(showBackground = true)
@Composable
fun ShowHideTextSample() {
    var visible by remember { mutableStateOf(true) }
    Column(
        modifier = Modifier.width(320.dp).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Button(onClick = { visible = !visible }) {
            Text(if (visible) "Hide details" else "Show details")
        }
        if (visible) {
            Text("Free delivery on orders over $20.")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingEchoSample() {
    var name by remember { mutableStateOf("Sam") }
    Column(
        modifier = Modifier.width(320.dp).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Your name") },
        )
        Text("Hello, $name!", style = MaterialTheme.typography.titleLarge)
    }
}

@Preview(showBackground = true)
@Composable
fun LikeToggleSample() {
    var liked by remember { mutableStateOf(true) }
    Row(
        modifier = Modifier.width(320.dp).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = { liked = !liked }) {
            Icon(
                imageVector = if (liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = if (liked) "Unlike" else "Like",
                tint = if (liked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            )
        }
        Text(if (liked) "You liked this" else "Tap the heart")
    }
}

@Preview(showBackground = true)
@Composable
fun StateHoistingSample() {
    // The child is stateless: it gets the count and reports clicks, but owns no state.
    val counter: @Composable (Int, () -> Unit) -> Unit = { count, onIncrement ->
        Button(onClick = onIncrement) { Text("Clicked $count times") }
    }
    // The parent is stateful: it owns the count.
    var count by remember { mutableIntStateOf(0) }
    Column(modifier = Modifier.width(320.dp).padding(16.dp)) {
        counter(count) { count++ }
    }
}
