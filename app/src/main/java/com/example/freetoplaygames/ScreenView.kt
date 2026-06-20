package com.example.freetoplaygames

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamesListScreen(
    onGameClicked: (Int) -> Unit
) {
    var gamesList by remember { mutableStateOf<List<GameItem>>(emptyList()) }
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        val gamesApi = RetrofitInstance.createGamesApi()
        try {
            gamesList = gamesApi.getGamesList()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    val filteredGames = remember(searchQuery, gamesList) {
        if (searchQuery.isEmpty()) {
            gamesList
        } else {
            gamesList.filter { it.title.contains(searchQuery, ignoreCase = true) }
        }
    }

    Scaffold(
        containerColor = Color.Black,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "GAMES",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.ExtraBold
                        )
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.Yellow
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search games...", color = Color.Yellow) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color.Black,
                    unfocusedContainerColor = Color.Black,
                    focusedBorderColor = Color.Yellow,
                    unfocusedBorderColor = Color.Yellow,
                    focusedLabelColor = Color.Yellow,
                    unfocusedLabelColor = Color.Yellow,
                    focusedTextColor = Color.Yellow,
                    unfocusedTextColor = Color.Yellow
                )
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(filteredGames) { game ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onGameClicked(game.id) },
                        border = BorderStroke(2.dp, Color.Yellow),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.DarkGray
                        )
                    ) {
                        Column {
                            AsyncImage(
                                model = game.thumbnail,
                                contentDescription = game.title,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp),
                                contentScale = ContentScale.Crop
                            )
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = game.title,
                                    style = MaterialTheme.typography.titleLarge.copy(
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = Color.Yellow
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = game.short_description,
                                    maxLines = 2,
                                    color = Color.Yellow
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GameDetailsScreen(gameId: Int) {
    var gameDetail by remember { mutableStateOf<GameDetail?>(null) }

    LaunchedEffect(gameId) {
        val gamesApi = RetrofitInstance.createGamesApi()
        try {
            gameDetail = gamesApi.getSingleGame(gameId)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    gameDetail?.let { detail ->
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color.Black,
            border = BorderStroke(4.dp, Color.Yellow)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                AsyncImage(
                    model = detail.thumbnail,
                    contentDescription = detail.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = detail.title,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color.Yellow
                )
                Text(
                    text = "Developer: ${detail.developer}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Yellow
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = detail.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Yellow
                )

                detail.minimum_system_requirements?.let { req ->
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Requirements:",
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.Yellow
                    )
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        border = BorderStroke(2.dp, Color.Yellow),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.DarkGray
                        )
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text("OS: ${req.os ?: "N/A"}", color = Color.Yellow)
                            Text("Processor: ${req.processor ?: "N/A"}", color = Color.Yellow)
                            Text("Memory: ${req.memory ?: "N/A"}", color = Color.Yellow)
                            Text("Graphics: ${req.graphics ?: "N/A"}", color = Color.Yellow)
                            Text("Storage: ${req.storage ?: "N/A"}", color = Color.Yellow)
                        }
                    }
                }

                detail.screenshots?.let { screenshotsList ->
                    if (screenshotsList.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Screenshots:",
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.Yellow
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        screenshotsList.forEach { screenshot ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp),
                                border = BorderStroke(2.dp, Color.Yellow)
                            ) {
                                AsyncImage(
                                    model = screenshot.image,
                                    contentDescription = "Screenshot",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(200.dp),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                    }
                }
            }
        }
    } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
        CircularProgressIndicator(color = Color.Yellow)
    }
}