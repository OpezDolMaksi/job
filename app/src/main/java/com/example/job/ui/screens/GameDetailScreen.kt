package com.example.job.ui.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

@Composable
fun GameDetailScreen(navController: NavHostController, gameId: Long) {
    Text("Детали игры ID: $gameId (в разработке)")
}