package com.techstackatlas.androidui.components.messages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun SaveChangesDialogSample() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            title = { Text("Save changes?") },
            text = { Text("You have changes that are not saved yet.") },
            confirmButton = { TextButton(onClick = { open = false }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { open = false }) { Text("Discard") } },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DeleteIconDialogSample() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            icon = { Icon(Icons.Default.Delete, contentDescription = null) },
            title = { Text("Delete this photo?") },
            text = { Text("It will be removed from your gallery.") },
            confirmButton = { TextButton(onClick = { open = false }) { Text("Delete") } },
            dismissButton = { TextButton(onClick = { open = false }) { Text("Cancel") } },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SnackbarWithActionSample() {
    Snackbar(
        modifier = Modifier.padding(8.dp),
        action = { TextButton(onClick = { /* bring the message back */ }) { Text("Undo") } },
    ) {
        Text("Message deleted")
    }
}

@Preview(showBackground = true)
@Composable
fun SimpleSnackbarSample() {
    Snackbar(modifier = Modifier.padding(8.dp)) {
        Text("Photo saved to gallery")
    }
}

@Preview(showBackground = true)
@Composable
fun CircularProgressSample() {
    Column(
        modifier = Modifier.width(320.dp).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        CircularProgressIndicator(progress = { 0.7f })
        Text("Uploading... 70%", color = MaterialTheme.colorScheme.onSurface)
    }
}

@Preview(showBackground = true)
@Composable
fun LinearProgressSample() {
    Column(
        modifier = Modifier.width(320.dp).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("Downloading level 3", color = MaterialTheme.colorScheme.onSurface)
        LinearProgressIndicator(progress = { 0.4f }, modifier = Modifier.width(280.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun LoadingProgressSample() {
    Column(
        modifier = Modifier.width(320.dp).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text("Loading your feed", color = MaterialTheme.colorScheme.onSurface)
        LinearProgressIndicator(modifier = Modifier.width(280.dp))
    }
}
