package com.techstackatlas.androidui.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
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
fun FilledButtonSample() {
    Button(onClick = { /* Save the form */ }, modifier = Modifier.padding(16.dp)) {
        Text("Save changes")
    }
}

@Preview(showBackground = true)
@Composable
fun OutlinedButtonSample() {
    OutlinedButton(onClick = { /* Go back */ }, modifier = Modifier.padding(16.dp)) {
        Text("Cancel")
    }
}

@Preview(showBackground = true)
@Composable
fun TextButtonSample() {
    TextButton(onClick = { /* Open the help page */ }, modifier = Modifier.padding(16.dp)) {
        Text("Learn more")
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonWithIconSample() {
    Button(onClick = { /* Add the item */ }, modifier = Modifier.padding(16.dp)) {
        Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
        Spacer(Modifier.width(ButtonDefaults.IconSpacing))
        Text("Add to cart")
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonRowSample() {
    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick = { /* Close the screen */ }) {
            Text("Cancel")
        }
        Button(onClick = { /* Save the form */ }) {
            Text("Save")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LikeIconButtonSample() {
    var liked by remember { mutableStateOf(false) }
    IconButton(onClick = { liked = !liked }, modifier = Modifier.padding(16.dp)) {
        Icon(
            imageVector = if (liked) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
            contentDescription = "Like"
        )
    }
}

@Preview(showBackground = true)
@Composable
fun FloatingActionButtonSample() {
    FloatingActionButton(onClick = { /* Create a note */ }, modifier = Modifier.padding(16.dp)) {
        Icon(Icons.Filled.Add, contentDescription = "New note")
    }
}

@Preview(showBackground = true)
@Composable
fun ExtendedFabSample() {
    ExtendedFloatingActionButton(
        onClick = { /* Compose a message */ },
        icon = { Icon(Icons.Filled.Edit, contentDescription = null) },
        text = { Text("Compose") },
        modifier = Modifier.padding(16.dp)
    )
}
