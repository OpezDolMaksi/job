package com.example.job.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GameApi {
    @GET("games")
    suspend fun searchGames(
        @Query("key") apiKey: String, // Твой ключ
        @Query("search") query: String,
        @Query("page_size") pageSize: Int = 1 // Берем только 1 лучший результат
    ): GameSearchResponse

    @GET("games/{id}")
    suspend fun getGameDetails(
        @Path("id") gameId: Int,
        @Query("key") apiKey: String
    ): GameDetailsResponse
}

object RetrofitInstance {
    private const val BASE_URL = "https://api.rawg.io/api/"

    val api: GameApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GameApi::class.java)
    }
}