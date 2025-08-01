package led.server.domain.usecases.favorite

import kotlinx.coroutines.flow.Flow
import led.server.data.datasource.FavoritesRepository
import led.server.data.entity.FavoriteEntity

class GetFavoritesUseCase(
    private val favoritesRepository: FavoritesRepository
) {
    suspend operator fun invoke(): Flow<List<FavoriteEntity>> {
        return favoritesRepository.getFavorites()
    }
}