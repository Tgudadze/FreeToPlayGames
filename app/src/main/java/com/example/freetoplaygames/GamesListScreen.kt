package com.example.freetoplaygames

data class GameItem(
    val id: Int,
    val title: String,
    val thumbnail: String,
    val short_description: String,
    val genre: String,
    val platform: String
)

data class GameDetail(
    val id: Int,
    val title: String,
    val description: String,
    val thumbnail: String,
    val genre: String,
    val platform: String,
    val publisher: String,
    val developer: String,
    val release_date: String,
    val minimum_system_requirements: MinimumSystemRequirements?,
    val screenshots: List<Screenshot>?
)

data class MinimumSystemRequirements(
    val os: String?,
    val processor: String?,
    val memory: String?,
    val graphics: String?,
    val storage: String?
)

data class Screenshot(
    val id: Int,
    val image: String
)