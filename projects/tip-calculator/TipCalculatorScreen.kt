package com.techstackatlas.androidui.projects.tipcalculator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.ceil

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, widthDp = 360, heightDp = 720)
@Composable
fun TipCalculatorScreen() {
    // The state: everything the user can change lives here.
    var bill by rememberSaveable { mutableStateOf("48.50") }
    var tipPercent by rememberSaveable { mutableIntStateOf(15) }
    var roundUp by rememberSaveable { mutableStateOf(false) }

    // The result is calculated from the state, so it updates by itself.
    val billAmount = bill.toDoubleOrNull() ?: 0.0
    val tip = billAmount * tipPercent / 100
    val total = billAmount + tip
    val shownTotal = if (roundUp) ceil(total) else total

    Scaffold(topBar = { TopAppBar(title = { Text("Tip calculator") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            OutlinedTextField(
                value = bill,
                onValueChange = { bill = it },
                label = { Text("Bill amount") },
                prefix = { Text("$") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
            )
            Text("Tip", style = MaterialTheme.typography.titleMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(10, 15, 20).forEach { percent ->
                    FilterChip(
                        selected = tipPercent == percent,
                        onClick = { tipPercent = percent },
                        label = { Text("$percent %") },
                    )
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Round up the total", modifier = Modifier.weight(1f))
                Switch(checked = roundUp, onCheckedChange = { roundUp = it })
            }
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    ResultRow("Tip", "$" + "%.2f".format(tip))
                    ResultRow("Total", "$" + "%.2f".format(shownTotal), bold = true)
                }
            }
        }
    }
}

@Composable
private fun ResultRow(label: String, value: String, bold: Boolean = false) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        val weight = if (bold) FontWeight.Bold else FontWeight.Normal
        Text(label, style = MaterialTheme.typography.titleMedium, fontWeight = weight)
        Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = weight)
    }
}
