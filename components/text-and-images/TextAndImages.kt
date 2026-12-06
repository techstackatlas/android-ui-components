package com.techstackatlas.androidui.components.textandimages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun TypographyStylesSample() {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Welcome back", style = MaterialTheme.typography.headlineMedium)
        Text("Your lessons for today", style = MaterialTheme.typography.titleMedium)
        Text(
            "Pick up where you stopped and finish your first app.",
            style = MaterialTheme.typography.bodyMedium
        )
        Text("Updated 2 minutes ago", style = MaterialTheme.typography.labelSmall)
    }
}

@Preview(showBackground = true)
@Composable
fun BoldColourTextSample() {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Lesson complete!", fontWeight = FontWeight.Bold)
        Text("Great job, keep going", color = MaterialTheme.colorScheme.primary)
        Text(
            "Something went wrong",
            color = MaterialTheme.colorScheme.error,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EllipsisTextSample() {
    Text(
        text = "Android Studio is the official tool for building apps. It has an editor, " +
            "an emulator and everything else you need to ship your first app.",
        modifier = Modifier.padding(16.dp),
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
    )
}

@Preview(showBackground = true)
@Composable
fun MaterialIconsSample() {
    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Icon(Icons.Filled.Home, contentDescription = "Home")
        Icon(Icons.Filled.Favorite, contentDescription = "Favourite")
        Icon(Icons.Filled.Settings, contentDescription = "Settings")
    }
}

@Preview(showBackground = true)
@Composable
fun TintedIconSample() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Filled.Star,
            contentDescription = "Rated",
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        )
        Icon(
            Icons.Filled.Star,
            contentDescription = "Rated",
            tint = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.size(48.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun VectorImageSample() {
    Image(
        imageVector = Icons.Filled.Person,
        contentDescription = "Profile picture placeholder",
        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimaryContainer),
        modifier = Modifier
            .padding(16.dp)
            .size(96.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun InitialsAvatarSample() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .padding(16.dp)
            .size(56.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primary)
    ) {
        Text("AK", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true)
@Composable
fun IconAvatarRowSample() {
    Row(
        modifier = Modifier.padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Filled.Person,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.secondaryContainer)
                .padding(10.dp)
        )
        Column(modifier = Modifier.padding(start = 12.dp)) {
            Text("Asha Kumar", style = MaterialTheme.typography.titleMedium)
            Text("Android learner", style = MaterialTheme.typography.bodySmall)
        }
    }
}
