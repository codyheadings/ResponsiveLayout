package com.example.responsivelayout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.responsivelayout.ui.theme.ResponsiveLayoutTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ResponsiveLayoutTheme {
                ResponsiveLayout()
            }
        }
    }
}

val navItems = listOf("Home", "Search", "Settings")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResponsiveLayout() {
    var selectedNavIdx by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {TopAppBar(
            title = {Text(navItems[selectedNavIdx])}
        )}
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val landscape = this.maxWidth > 600.dp

            if (landscape) {
                Row(modifier = Modifier.fillMaxSize().padding(horizontal = 50.dp)) {
                    NavigationRail(modifier = Modifier.fillMaxHeight()) {
                        Spacer(modifier = Modifier.weight(.5f))
                        navItems.forEachIndexed { index, label ->
                            NavigationRailItem(
                                selected = selectedNavIdx == index,
                                onClick = { selectedNavIdx = index },
                                icon = {
                                    Icon(
                                        imageVector = when (index) {
                                            0 -> Icons.Default.Home
                                            1 -> Icons.Default.Search
                                            else -> Icons.Default.Settings
                                        },
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) }
                            )
                        }
                        Spacer(modifier = Modifier.weight(.5f))
                    }

                    VerticalDivider(color = MaterialTheme.colorScheme.secondary)

                    Column(
                        modifier = Modifier
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        DetailContent(modifier= Modifier.fillMaxSize().weight(1f))
                    }
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    DetailContent(modifier= Modifier.fillMaxWidth().weight(1f))

                    HorizontalDivider(color = MaterialTheme.colorScheme.secondary)

                    NavigationBar {
                        navItems.forEachIndexed { index, label ->
                            NavigationBarItem(
                                selected = selectedNavIdx == index,
                                onClick = { selectedNavIdx = index },
                                icon = {
                                    Icon(
                                        imageVector = when (index) {
                                            0 -> Icons.Default.Home
                                            1 -> Icons.Default.Search
                                            else -> Icons.Default.Settings
                                        },
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) }
                            )
                        }
                    }
                }
            }
        }
    }
}

val details = listOf(
    "Introduction" to "Welcome to the intro. Many details can be put here.",
    "First Section" to "This is the first section of the content.",
    "Second Section" to "A second section of content, with slightly more text than the first.",
    "Third Section" to "This section has the most text by far! How exciting is that? " +
            "It just goes on and on and on and on and on and on...",
    "Final Section" to "I think that's about it! Hooray!"
)

@Composable
fun DetailContent(
    modifier: Modifier
) {
    LazyColumn(
        modifier = modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) { items(details) { (title, body) ->
        Card(
            modifier = modifier.padding(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Box(modifier = Modifier.padding(16.dp)) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        title,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        body,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    FilledTonalButton(
                        onClick = {},
                        colors = ButtonDefaults.filledTonalButtonColors(containerColor = MaterialTheme.colorScheme.onSecondary)
                    ) { Text("Show More") }
                }
            }
        }
    }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ResponsiveLayoutTheme {
        ResponsiveLayout()
    }
}