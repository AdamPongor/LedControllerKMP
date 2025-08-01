package led.server.ui.model

import led.server.data.entity.FavoriteEntity

data class FavoriteUI (
    val favoriteEntities: List<FavoriteEntity> = emptyList()
)