package led.server.domain.usecases.favorite

import led.server.data.datasource.FavoritesRepository
import led.server.data.entity.FavoriteEntity

class DeleteFavoriteUseCase(
    private val favoritesRepository: FavoritesRepository
) {
    suspend operator fun invoke(favorite: FavoriteEntity) {
        favoritesRepository.deleteFavorite(favorite)
    }
}