package led.server.domain.usecases.favorite

import kotlinx.coroutines.flow.first
import led.server.data.datasource.FavoritesRepository
import led.server.data.util.FavoriteStore

class SaveFavoriteUseCase(
    private val favoritesRepository: FavoritesRepository,
    private val favoriteStore: FavoriteStore
) {
    suspend operator fun invoke() {
        favoritesRepository.saveFavorite(favoriteStore.favorite.first())
    }
}