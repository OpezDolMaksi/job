package com.example.job.data.api

import com.google.gson.annotations.SerializedName

// Ответ на поиск по названию
data class GameSearchResponse(
    @SerializedName("results") val results: List<GameSearchResult>
)

// Игра в результатах поиска
data class GameSearchResult(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("background_image") val backgroundImage: String?
)

// Подробная информация об игре (запрашиваем по ID)
data class GameDetailsResponse(
    @SerializedName("name") val name: String,
    @SerializedName("description_raw") val description: String?,
    @SerializedName("background_image") val backgroundImage: String?
)