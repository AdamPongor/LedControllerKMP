package led.server.data.di

import led.server.data.dao.FavoriteDao
import led.server.data.database.FavoriteDatabase
import led.server.data.database.databaseBuilder
import led.server.data.datasource.FavoritesRepository
import led.server.data.datasource.FavoritesRepositoryImpl
import led.server.data.util.FavoriteStore
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

fun FavoritesModule(platformParameters: PlatformParameters): Module = module {
    singleOf(::FavoritesRepositoryImpl) bind FavoritesRepository::class
    includes(
        module {
            single {
                databaseBuilder(platformParameters).build()
            }
        },
        module {
            single<FavoriteDao> {
                get<FavoriteDatabase>().favoriteDao()
            }
        },
        module {
            single<FavoriteStore> {
                FavoriteStore()
            }
        }
    )
}