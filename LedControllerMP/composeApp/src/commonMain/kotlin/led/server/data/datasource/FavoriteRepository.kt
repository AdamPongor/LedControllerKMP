package led.server.data.datasource

import kotlinx.coroutines.flow.Flow
import led.server.data.entity.FavoriteEntity

interface FavoritesRepository {
    suspend fun getFavorites(): Flow<List<FavoriteEntity>>

    suspend fun saveFavorite(fav: FavoriteEntity)

    suspend fun deleteFavorite(fav: FavoriteEntity)
}