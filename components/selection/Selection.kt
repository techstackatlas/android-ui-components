package com.techstackatlas.androidui.components.selection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun TermsCheckboxSample() {
    var accepted by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked = accepted, onCheckedChange = { accepted = it })
        Text("I accept the terms")
    }
}

@Preview(showBackground = true)
@Composable
fun TwoCheckboxesSample() {
    var news by remember { mutableStateOf(true) }
    var offers by remember { mutableStateOf(false) }
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = news, onCheckedChange = { news = it })
            Text("Send me news")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = offers, onCheckedChange = { offers = it })
            Text("Send me offers")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DarkModeSwitchSample() {
    var enabled by remember { mutableStateOf(true) }
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("Dark mode")
        Switch(checked = enabled, onCheckedChange = { enabled = it })
    }
}

@Preview(showBackground = true)
@Composable
fun SizeRadioGroupSample() {
    val sizes = listOf("Small", "Medium", "Large")
    var selected by remember { mutableStateOf(sizes[1]) }
    Column(Modifier.selectableGroup()) {
        sizes.forEach { size ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .selectable(
                        selected = size == selected,
                        onClick = { selected = size },
                        role = Role.RadioButton,
                    ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                RadioButton(selected = size == selected, onClick = null)
                Text(size, Modifier.padding(start = 8.dp), style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VolumeSliderSample() {
    var volume by remember { mutableFloatStateOf(40f) }
    Column(Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Volume: ${volume.toInt()}")
        Slider(value = volume, onValueChange = { volume = it }, valueRange = 0f..100f)
    }
}

@Preview(showBackground = true)
@Composable
fun StepsSliderSample() {
    var stars by remember { mutableFloatStateOf(3f) }
    Column(Modifier.fillMaxWidth().padding(16.dp)) {
        Text("Rating: ${stars.toInt()} of 5")
        Slider(
            value = stars,
            onValueChange = { stars = it },
            valueRange = 1f..5f,
            steps = 3,
        )
    }
}
