package com.example.job.data

import kotlinx.coroutines.flow.Flow

class `GameRepository.kt`(private val gameDao: GameDao) {
    val allGames: Flow<List<GameEntity>> = gameDao.getAllGames()

    fun getGameById(id: Long): Flow<GameEntity?> = gameDao.getGameById(id)

    suspend fun insert(game: GameEntity) = gameDao.insertGame(game)

    suspend fun update(game: GameEntity) = gameDao.updateGame(game)

    suspend fun delete(game: GameEntity) = gameDao.deleteGame(game)
}