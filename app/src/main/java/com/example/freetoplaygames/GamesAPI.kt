package com.example.freetoplaygames

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface GamesApi {
    @GET("games")
    suspend fun getGamesList(): List<GameItem>

    @GET("game")
    suspend fun getSingleGame(
        @Query("id") id: Int
    ): GameDetail
}

object RetrofitInstance {
    private const val BASE_URL = "https://www.freetogame.com/api/"

    fun createGamesApi(): GamesApi {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GamesApi::class.java)
    }
}