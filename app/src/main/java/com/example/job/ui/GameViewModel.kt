package com.example.job.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.job.data.GameDatabase
import com.example.job.data.GameEntity
import com.example.job.data.GameRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GameViewModel(private val repository: GameRepository) : ViewModel() {

    val games = repository.allGames.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun getGameById(id: Long): Flow<GameEntity?> = repository.getGameById(id)

    fun addGame(title: String, description: String, imageUrl: String) {
        viewModelScope.launch {
            repository.insert(
                GameEntity(title = title, description = description, imageUrl = imageUrl)
            )
        }
    }

    fun updateRatingAndReview(game: GameEntity, rating: Int, review: String) {
        viewModelScope.launch {
            repository.update(game.copy(rating = rating, review = review))
        }
    }

    fun deleteGame(game: GameEntity) {
        viewModelScope.launch { repository.delete(game) }
    }

    // Фабрика для создания ViewModel с доступом к БД
    class Factory(private val application: Application) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            val database = GameDatabase.getDatabase(application)
            val repository = GameRepository(database.gameDao())
            @Suppress("UNCHECKED_CAST")
            return GameViewModel(repository) as T
        }
    }
}