package com.example.job.ui

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.job.data.GameDatabase
import com.example.job.data.GameEntity
import com.example.job.data.GameRepository
import com.example.job.data.api.RetrofitInstance
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GameViewModel(private val repository: GameRepository) : ViewModel() {
    // ВСТАВЬ СВОЙ API КЛЮЧ СЮДА (вместо "ТВОЙ_КЛЮЧ")
    private val apiKey = "6515b62f44154fbf877300a265e64d22"

    // Функция для поиска игры в интернете
    suspend fun fetchGameFromApi(query: String): GameEntity? {
        return try {
            // 1. Ищем игру по названию
            val searchResult = RetrofitInstance.api.searchGames(apiKey, query)
            val bestMatch = searchResult.results.firstOrNull() ?: return null

            // 2. Запрашиваем детали по её ID (чтобы получить описание)
            val details = RetrofitInstance.api.getGameDetails(bestMatch.id, apiKey)

            // 3. Возвращаем готовую сущность для сохранения
            GameEntity(
                title = details.name,
                description = details.description ?: "Описание отсутствует",
                imageUrl = details.backgroundImage ?: "",
                rating = 0, // Оценку ставим 0, пользователь поставит сам
                review = ""
            )
        } catch (e: Exception) {
            e.printStackTrace()
            null // Если произошла ошибка (нет интернета), возвращаем null
        }
    }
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