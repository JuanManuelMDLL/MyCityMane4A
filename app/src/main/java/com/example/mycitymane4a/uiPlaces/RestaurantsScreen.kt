package com.example.mycitymane4a.uiPlaces

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RestaurantsScreen(viewModel: MyCityViewModel) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Restaurantes") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {
            items(viewModel.restaurants.size) { index ->
                val restaurant = viewModel.restaurants[index]
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(restaurant.name, style = MaterialTheme.typography.titleLarge)
                        Text(restaurant.description, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

