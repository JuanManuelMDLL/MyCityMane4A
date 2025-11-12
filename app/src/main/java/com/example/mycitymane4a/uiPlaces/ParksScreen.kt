package com.example.mycitymane4a.uiPlaces

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ParksScreen(viewModel: MyCityViewModel) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Parques") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            items(viewModel.parks.size) { index ->
                val park = viewModel.parks[index]
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(park.name, style = MaterialTheme.typography.titleLarge)
                        Text(park.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
