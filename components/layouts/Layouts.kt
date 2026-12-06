package com.techstackatlas.androidui.components.layouts

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun ColumnBasicSample() {
    Column(modifier = Modifier.padding(16.dp)) {
        Box(Modifier.fillMaxWidth().height(48.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) { Text("First") }
        Box(Modifier.fillMaxWidth().height(48.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) { Text("Second") }
        Box(Modifier.fillMaxWidth().height(48.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.tertiaryContainer), contentAlignment = Alignment.Center) { Text("Third") }
    }
}

@Preview(showBackground = true)
@Composable
fun ColumnCenteredSample() {
    Column(
        modifier = Modifier.fillMaxWidth().height(200.dp).padding(16.dp),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(Modifier.width(120.dp).height(40.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) { Text("Title") }
        Box(Modifier.width(200.dp).height(40.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) { Text("Subtitle") }
        Box(Modifier.width(80.dp).height(40.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.tertiaryContainer), contentAlignment = Alignment.Center) { Text("OK") }
    }
}

@Preview(showBackground = true)
@Composable
fun RowBasicSample() {
    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(Modifier.size(64.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) { Text("A") }
        Box(Modifier.size(64.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) { Text("B") }
        Box(Modifier.size(64.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.tertiaryContainer), contentAlignment = Alignment.Center) { Text("C") }
    }
}

@Preview(showBackground = true)
@Composable
fun RowSpaceBetweenSample() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(48.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) { Text("Back") }
        Text("Settings", style = MaterialTheme.typography.titleMedium)
        Box(Modifier.size(48.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) { Text("Save") }
    }
}

@Preview(showBackground = true)
@Composable
fun BoxOverlaySample() {
    Box(modifier = Modifier.padding(16.dp)) {
        Box(Modifier.size(140.dp).clip(RoundedCornerShape(16.dp)).background(MaterialTheme.colorScheme.primaryContainer))
        Box(Modifier.padding(40.dp).size(100.dp).clip(RoundedCornerShape(16.dp)).background(MaterialTheme.colorScheme.tertiary), contentAlignment = Alignment.Center) {
            Text("On top", color = MaterialTheme.colorScheme.onTertiary)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BoxAlignmentSample() {
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp).padding(16.dp).clip(RoundedCornerShape(16.dp)).background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Text("Top start", Modifier.align(Alignment.TopStart).padding(8.dp))
        Text("Center", Modifier.align(Alignment.Center))
        Text("Bottom end", Modifier.align(Alignment.BottomEnd).padding(8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun WeightRowSample() {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Box(Modifier.weight(1f).height(56.dp).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) { Text("1") }
        Box(Modifier.weight(2f).height(56.dp).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) { Text("2") }
        Box(Modifier.weight(1f).height(56.dp).background(MaterialTheme.colorScheme.tertiaryContainer), contentAlignment = Alignment.Center) { Text("1") }
    }
}

@Preview(showBackground = true)
@Composable
fun SpacedByColumnSample() {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Box(Modifier.fillMaxWidth().height(40.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) { Text("Name") }
        Box(Modifier.fillMaxWidth().height(40.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) { Text("Email") }
        Box(Modifier.fillMaxWidth().height(40.dp).clip(RoundedCornerShape(8.dp)).background(MaterialTheme.colorScheme.tertiaryContainer), contentAlignment = Alignment.Center) { Text("Password") }
    }
}

@Preview(showBackground = true)
@Composable
fun SpacerPaddingSample() {
    Column(modifier = Modifier.padding(16.dp).background(MaterialTheme.colorScheme.surfaceVariant).padding(16.dp)) {
        Text("Padding is the space inside", style = MaterialTheme.typography.titleSmall)
        Spacer(Modifier.height(24.dp))
        Text("A Spacer adds a gap of 24 dp above this line")
    }
}
