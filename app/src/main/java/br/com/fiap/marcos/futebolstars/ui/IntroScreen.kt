package br.com.fiap.marcos.futebolstars.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SortByAlpha
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import br.com.fiap.marcos.futebolstars.components.CustomButton

private data class IntroPage(
    val icon: ImageVector,
    val title: String,
    val description: String
)

@Composable
fun IntroScreen(
    onFinish: () -> Unit
) {
    val pages = remember {
        listOf(
            IntroPage(
                icon = Icons.Default.Search,
                title = "Encontre jogadores",
                description = "Pesquise nomes rapidamente e visualize a lista filtrada em tempo real."
            ),
            IntroPage(
                icon = Icons.Default.SortByAlpha,
                title = "Organize a lista",
                description = "Altere a ordenação entre A-Z e Z-A para navegar melhor pelos itens."
            ),
            IntroPage(
                icon = Icons.Default.Favorite,
                title = "Salve favoritos",
                description = "Abra os detalhes de um jogador e marque seus favoritos de forma visual."
            )
        )
    }

    var currentPage by rememberSaveable {
        mutableStateOf(0)
    }

    val page = pages[currentPage]

    Scaffold(
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (currentPage > 0) {
                    OutlinedButton(
                        onClick = {
                            currentPage--
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(text = "Voltar")
                    }
                } else {
                    Spacer(modifier = Modifier.weight(1f))
                }

                CustomButton(
                    text = if (currentPage == pages.lastIndex) "Começar" else "Avançar",
                    onClick = {
                        if (currentPage == pages.lastIndex) {
                            onFinish()
                        } else {
                            currentPage++
                        }
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(130.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = page.icon,
                        contentDescription = null,
                        modifier = Modifier.size(70.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = page.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 24.dp)
            )

            Text(
                text = page.description,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 12.dp)
            )

            PageIndicator(
                totalPages = pages.size,
                currentPage = currentPage,
                modifier = Modifier.padding(top = 32.dp)
            )
        }
    }
}

@Composable
private fun PageIndicator(
    totalPages: Int,
    currentPage: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(totalPages) { index ->
            val isSelected = index == currentPage

            Box(
                modifier = Modifier
                    .size(
                        width = if (isSelected) 28.dp else 10.dp,
                        height = 10.dp
                    )
                    .clip(CircleShape)
                    .background(
                        if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.outlineVariant
                        }
                    )
            )
        }
    }
}