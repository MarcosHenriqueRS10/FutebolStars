package br.com.fiap.marcos.futebolstars.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.SortByAlpha
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.fiap.marcos.futebolstars.components.AppTopBar
import br.com.fiap.marcos.futebolstars.components.EmptyState
import br.com.fiap.marcos.futebolstars.components.PlayerCard
import br.com.fiap.marcos.futebolstars.components.SearchField
import br.com.fiap.marcos.futebolstars.data.PlayerMock

@Composable
fun HomeScreen(
    favoriteIds: List<Int>,
    onItemClick: (Int) -> Unit
) {
    var searchText by rememberSaveable {
        mutableStateOf("")
    }

    var ascending by rememberSaveable {
        mutableStateOf(true)
    }

    val filteredPlayers = remember(searchText, ascending) {
        val filtered = PlayerMock.players.filter { player ->
            player.title.contains(searchText, ignoreCase = true)
        }

        val sorted = filtered.sortedBy { player ->
            player.title.lowercase()
        }

        if (ascending) {
            sorted
        } else {
            sorted.reversed()
        }
    }

    Scaffold(
        topBar = {
            AppTopBar(title = "Futebol Stars")
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    searchText = ""
                    ascending = true
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Clear,
                    contentDescription = "Limpar filtros"
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            SearchField(
                value = searchText,
                onValueChange = { newValue ->
                    searchText = newValue
                },
                onClear = {
                    searchText = ""
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${filteredPlayers.size} itens encontrados",
                    style = MaterialTheme.typography.bodyMedium
                )

                OutlinedButton(
                    onClick = {
                        ascending = !ascending
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.SortByAlpha,
                        contentDescription = "Ordenar"
                    )

                    Text(
                        text = if (ascending) "A-Z" else "Z-A",
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (filteredPlayers.isEmpty()) {
                EmptyState(message = "Nenhum jogador encontrado.")
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = filteredPlayers,
                        key = { player -> player.id }
                    ) { player ->
                        PlayerCard(
                            player = player,
                            isFavorite = player.id in favoriteIds,
                            onClick = {
                                onItemClick(player.id)
                            }
                        )
                    }
                }
            }
        }
    }
}