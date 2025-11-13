package com.example.myapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.ToggleOn
import androidx.compose.material.icons.filled.UnfoldMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapp.R
import com.example.myapp.data.RoutePoint
import com.example.myapp.data.RoutePointType
import com.example.myapp.data.sampleRoutePoints
import com.example.myapp.ui.theme.MyAppTheme
import androidx.compose.material3.Slider
import androidx.compose.material.icons.filled.FolderOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.BottomAppBarDefaults

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationSimulatorScreen() {
    MyAppTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_launcher_background),
                                contentDescription = "App Icon",
                                modifier = Modifier.size(32.dp)
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Column {
                                Text(text = "目标应用", style = MaterialTheme.typography.bodySmall)
                                Text(text = "地图", fontWeight = FontWeight.Bold)
                            }
                        }
                    },
                    actions = {
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(Icons.Default.ToggleOn, contentDescription = "Toggle")
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar(
                    actions = {
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(Icons.Default.FolderOpen, contentDescription = "Select Route")
                        }
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(Icons.Default.Save, contentDescription = "Save Configuration")
                        }
                    },
                    floatingActionButton = {
                        FloatingActionButton(onClick = { /*TODO*/ }) {
                            Icon(Icons.Default.PlayArrow, contentDescription = "Play")
                        }
                    }
                )
            }
        ) { paddingValues ->
            LazyColumn(modifier = Modifier.padding(paddingValues)) {
                item {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_background),
                        contentDescription = "Map",
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f),
                        contentScale = ContentScale.Crop
                    )
                }
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                }
                item {
                    ControlSliders()
                }
                item {
                    RouteList()
                }
            }
        }
    }
}

@Composable
fun RouteList() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "当前路线点",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Icon(Icons.Default.UnfoldMore, contentDescription = "Unfold")
            }
            Spacer(modifier = Modifier.height(16.dp))
            sampleRoutePoints.forEach { point ->
                RoutePointListItem(point)
            }
        }
    }
}

@Composable
fun RoutePointListItem(point: RoutePoint) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = when (point.type) {
                RoutePointType.START -> Icons.Default.LocationOn
                RoutePointType.WAYPOINT -> Icons.Default.LocationOn
                RoutePointType.END -> Icons.Default.Flag
            },
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.size(16.dp))
        Column {
            Text(text = point.name, fontWeight = FontWeight.Bold)
            Text(
                text = point.address,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LocationSimulatorScreenPreview() {
    LocationSimulatorScreen()
}

@Composable
fun ControlSliders() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "速度 (km/h)", style = MaterialTheme.typography.titleMedium)
            Slider(value = 0.5f, onValueChange = {})
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "位置抖动", style = MaterialTheme.typography.titleMedium)
            Slider(value = 0.5f, onValueChange = {})
        }
    }
}
