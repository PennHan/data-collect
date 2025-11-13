package com.example.myapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.IosShare
import androidx.compose.material.icons.filled.StarOutline
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapp.data.NetworkRequest
import com.example.myapp.data.sampleNetworkRequests
import com.example.myapp.ui.theme.MyAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NetworkRequestInspectorScreen(request: NetworkRequest) {
    var selectedTabIndex by remember { mutableStateOf(0) }
    val tabs = listOf("Overview", "Headers", "Body", "Timeline")

    MyAppTheme {
        Scaffold(
            topBar = {
                Column {
                    TopAppBar(
                        title = { Text(request.url, fontWeight = FontWeight.Bold) },
                        navigationIcon = {
                            IconButton(onClick = { /*TODO*/ }) {
                                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                            }
                        }
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(Icons.Default.Flag, contentDescription = "Flag")
                        }
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(Icons.Default.IosShare, contentDescription = "Share")
                        }
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(Icons.Default.VisibilityOff, contentDescription = "Hide")
                        }
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(Icons.Default.StarOutline, contentDescription = "Star")
                        }
                    }
                }
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                TabRow(selectedTabIndex = selectedTabIndex) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTabIndex == index,
                            onClick = { selectedTabIndex = index },
                            text = { Text(title) }
                        )
                    }
                }
                when (selectedTabIndex) {
                    0 -> OverviewContent(request)
                    // Other tabs will be implemented here
                }
            }
        }
    }
}

@Composable
fun OverviewContent(request: NetworkRequest) {
    Column(modifier = Modifier.padding(16.dp)) {
        OverviewRow("Method", request.method)
        OverviewRow("Status", request.status.toString())
        OverviewRow("IP Address", "192.168.1.1")
        OverviewRow("Duration", request.duration)
        OverviewRow("Size", request.size)
        OverviewRow("Date", "Mon, 23 Oct 2023 10:30:00 GMT")
        OverviewRow("Protocol", "HTTP/2")
    }
}

@Composable
fun OverviewRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(0.3f),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
        Text(
            text = value,
            modifier = Modifier.weight(0.7f),
            style = MaterialTheme.typography.bodyMedium
        )
    }
    Divider()
}

@Preview(showBackground = true)
@Composable
fun NetworkRequestInspectorScreenPreview() {
    NetworkRequestInspectorScreen(request = sampleNetworkRequests.first())
}
