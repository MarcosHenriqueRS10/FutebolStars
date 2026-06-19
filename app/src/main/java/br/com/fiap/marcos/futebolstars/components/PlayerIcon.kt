package br.com.fiap.marcos.futebolstars.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector

@Composable
fun PlayerIcon(
    image: String,
    modifier: Modifier = Modifier
) {
    val icon = getPlayerIcon(image)

    Icon(
        imageVector = icon,
        contentDescription = "Imagem do item",
        modifier = modifier
    )
}

private fun getPlayerIcon(image: String): ImageVector {
    return when (image) {
        "trophy" -> Icons.Default.EmojiEvents
        "star" -> Icons.Default.Star
        "goalkeeper" -> Icons.Default.Person
        else -> Icons.Default.SportsSoccer
    }
}