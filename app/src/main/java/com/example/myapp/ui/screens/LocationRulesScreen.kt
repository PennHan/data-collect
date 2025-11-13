package com.example.myapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapp.data.LocationRule
import com.example.myapp.data.sampleLocationRules
import com.example.myapp.ui.composables.PrimaryButton
import com.example.myapp.ui.theme.MyAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LocationRulesScreen() {
    MyAppTheme {
        Surface(modifier = Modifier.width(300.dp)) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("定位规则", fontWeight = FontWeight.Bold) },
                        actions = {
                            IconButton(onClick = { /*TODO*/ }) {
                                Icon(Icons.Default.Add, contentDescription = "Add Rule")
                            }
                        }
                    )
                },
                bottomBar = {
                    PrimaryButton(
                        text = "添加新规则",
                        onClick = { /*TODO*/ },
                        modifier = Modifier.padding(16.dp)
                    )
                }
            ) { paddingValues ->
                LazyColumn(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(paddingValues)
                ) {
                    items(sampleLocationRules) { rule ->
                        LocationRuleListItem(rule)
                    }
                }
            }
        }
    }
}

@Composable
fun LocationRuleListItem(rule: LocationRule) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = rule.icon,
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = rule.title, fontWeight = FontWeight.Bold)
                Text(
                    text = rule.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
            Switch(checked = rule.enabled, onCheckedChange = { /*TODO*/ })
        }
        Divider()
    }
}

@Preview(showBackground = true)
@Composable
fun LocationRulesScreenPreview() {
    LocationRulesScreen()
}
