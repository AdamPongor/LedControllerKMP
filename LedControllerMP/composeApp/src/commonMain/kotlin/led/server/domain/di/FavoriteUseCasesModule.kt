package led.server.domain.di

import led.server.data.datasource.FavoritesRepository
import led.server.data.util.FavoriteStore
import led.server.domain.usecases.favorite.DeleteFavoriteUseCase
import led.server.domain.usecases.favorite.FavoriteUseCases
import led.server.domain.usecases.favorite.GetFavoritesUseCase
import led.server.domain.usecases.favorite.SaveFavoriteUseCase
import org.koin.dsl.module

val favoriteUseCasesModule = module {

    // Use Cases
    single { DeleteFavoriteUseCase(get<FavoritesRepository>()) }
    single { SaveFavoriteUseCase(get<FavoritesRepository>(), get<FavoriteStore>()) }
    single { GetFavoritesUseCase(get<FavoritesRepository>()) }

    // Aggregate UseCases holder
    single {
        FavoriteUseCases(
            favoritesRepository = get(),
            deleteFavorite = get(),
            saveFavorite = get(),
            getFavorites = get()
        )
    }
}