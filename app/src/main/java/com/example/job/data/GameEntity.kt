package com.example.job.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class GameEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val description: String,
    val imageUrl: String,
    val rating: Int = 0,
    val review: String = "",
    val createdAt: Long = System.currentTimeMillis()
)