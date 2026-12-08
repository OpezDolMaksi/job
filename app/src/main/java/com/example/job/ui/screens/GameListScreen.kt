package com.example.job.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.job.navigation.Screen
import com.example.job.ui.GameViewModel
import com.example.job.ui.components.GameListItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen(
    navController: NavHostController,
    viewModel: GameViewModel = viewModel(
        factory = GameViewModel.Factory(LocalContext.current.applicationContext as android.app.Application)
    )
) {
    val games by viewModel.games.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Мои игры") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Screen.AddGame.route) }) {
                Icon(Icons.Default.Add, contentDescription = "Добавить игру")
            }
        }
    ) { padding ->
        if (games.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Нет игр. Добавьте первую!")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(games, key = { it.id }) { game ->
                    GameListItem(game = game, onClick = {
                        navController.navigate(Screen.GameDetail.createRoute(game.id))
                    })
                }
            }
        }
    }
}