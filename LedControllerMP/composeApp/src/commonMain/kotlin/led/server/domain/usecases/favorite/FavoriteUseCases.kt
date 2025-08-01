package led.server.domain.usecases.favorite

import led.server.data.datasource.FavoritesRepository

class FavoriteUseCases(
    val favoritesRepository: FavoritesRepository,
    val deleteFavorite: DeleteFavoriteUseCase,
    val saveFavorite: SaveFavoriteUseCase,
    val getFavorites: GetFavoritesUseCase
)