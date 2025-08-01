package led.server.data.datasource

import kotlinx.coroutines.flow.Flow
import led.server.data.dao.FavoriteDao
import led.server.data.entity.FavoriteEntity

class FavoritesRepositoryImpl(
    private val favDao: FavoriteDao
): FavoritesRepository {
    override suspend fun getFavorites(): Flow<List<FavoriteEntity>> {
        return favDao.getAll()
    }

    override suspend fun saveFavorite(fav: FavoriteEntity) {
        favDao.insertOrUpdate(fav)
    }

    override suspend fun deleteFavorite(fav: FavoriteEntity) {
        favDao.delete(fav)
    }
}