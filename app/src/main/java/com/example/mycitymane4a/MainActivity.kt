package com.example.mycitymane4a

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mycitymane4a.uiPlaces.HomeScreen
import com.example.mycitymane4a.uiPlaces.ParksScreen
import com.example.mycitymane4a.uiPlaces.RestaurantsScreen
import com.example.mycitymane4a.uiPlaces.MyCityViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyCityApp()
        }
    }
}

@Composable
fun MyCityApp() {
    val navController = rememberNavController()
    val viewModel: MyCityViewModel = viewModel()

    Surface(color = MaterialTheme.colorScheme.background) {
        NavHost(navController = navController, startDestination = "home") {
            composable("home") { HomeScreen(navController) }
            composable("parks") { ParksScreen(viewModel) }
            composable("restaurants") { RestaurantsScreen(viewModel) }
        }
    }
}
