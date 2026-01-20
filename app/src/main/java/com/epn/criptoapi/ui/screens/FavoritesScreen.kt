package com.epn.criptoapi.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.epn.criptoapi.data.model.Crypto

@Composable
fun CryptoList(
    cryptos: List<Crypto>,
    onCryptoClick: (String) -> Unit,
    favoriteIds: Set<String>,
    onFavoriteClick: (String) -> Unit
) {
    if (cryptos.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("No hay criptomonedas para mostrar")
        }
    } else {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            cryptos.forEach { crypto ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onCryptoClick(crypto.id) }
                        ) {
                            Text(
                                text = crypto.name,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = crypto.symbol,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        IconButton(
                            onClick = { onFavoriteClick(crypto.id) }
                        ) {
                            Icon(
                                imageVector = if (favoriteIds.contains(crypto.id))
                                    Icons.Filled.Favorite
                                else
                                    Icons.Filled.FavoriteBorder,
                                contentDescription = "Favorito"
                            )
                        }
                    }
                }
            }
        }
    }
}
