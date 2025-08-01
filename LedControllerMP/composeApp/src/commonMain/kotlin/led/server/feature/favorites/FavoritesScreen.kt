package led.server.feature.favorites

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import led.server.data.entity.FavoriteEntity
import led.server.ui.common.FavoriteCard
import led.server.ui.common.TransparentElevatedCard
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FavoritesScreen(
    onLoad: (FavoriteEntity) -> Unit,
    gridLayout: Boolean = false,
    viewModel: FavoritesViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    if (gridLayout){
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
        ) {
            item(span = { GridItemSpan(2) }) {
                TransparentElevatedCard {
                    Text(
                        text = "Favorites",
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(vertical = 20.dp)
                            .fillMaxWidth(),
                        fontWeight = FontWeight.Medium,
                        fontSize = 25.sp,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
            items(state.favorites.favoriteEntities.size) {
                    index ->
                val fav = state.favorites.favoriteEntities[index]
                FavoriteCard(
                    fav,
                    onClick = { onLoad(fav) },
                    onDelete = { viewModel.onEvent(FavoriteEvent.RemoveFavorite(fav))}
                )
            }
        }
    } else {
        LazyColumn {
            item{
                TransparentElevatedCard {
                    Text(
                        text = "Favorites",
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 20.dp).fillMaxWidth(),
                        fontWeight = FontWeight.Medium,
                        fontSize = 25.sp,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
            items(state.favorites.favoriteEntities.size) {
                    index ->
                val fav = state.favorites.favoriteEntities[index]
                FavoriteCard(
                    fav,
                    onClick = { onLoad(fav) },
                    onDelete = { viewModel.onEvent(FavoriteEvent.RemoveFavorite(fav))}
                )
            }
        }
    }
}