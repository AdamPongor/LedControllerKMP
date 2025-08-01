package led.server.data.util

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.update
import led.server.data.entity.FavoriteEntity

class FavoriteStore() {

    private val _favorite = MutableStateFlow(defaultFavorite())
    val favorite: StateFlow<FavoriteEntity> = _favorite

    private val _onFavoriteLoaded = MutableSharedFlow<Unit>(replay = 0)
    val onFavoriteLoaded = _onFavoriteLoaded.asSharedFlow()

    private val _favoriteSyncEvent = MutableSharedFlow<FavoriteSyncEvent>(replay = 0)
    val favoriteSyncEvent = _favoriteSyncEvent.asSharedFlow()

    var functionLoaded = true
    var extraLoaded = true

    fun setName(name: String) {
        _favorite.update { it.copy(name = name) }
    }

    fun setEffect(effectId: Int, color: Color, paramsJson: String) {
        _favorite.update {
            it.copy(
                effect = effectId,
                effectColor = color.toArgb(),
                params = paramsJson
            )
        }
    }

    fun setId(id: Long?){
        _favorite.update {
            it.copy(
                id = id
            )
        }
    }

    fun setExtra(extraId: Int, color: Color, extraParamsJson: String) {
        _favorite.update {
            it.copy(
                extra = extraId,
                extraColor = color.toArgb(),
                extraParams = extraParamsJson
            )
        }
    }

    fun loadFavorite(favoriteEntity: FavoriteEntity) {
        _favorite.value = favoriteEntity
    }

    suspend fun notifyFavoriteLoaded() {
        _onFavoriteLoaded.emit(Unit)
    }

    suspend fun triggerFavoriteSync(lightingId: Int, extraId: Int) {
        _favoriteSyncEvent.emit(FavoriteSyncEvent(lightingId, extraId))
    }

}

fun defaultFavorite(): FavoriteEntity = FavoriteEntity(
    id = null,
    name = "",
    effect = 0,
    effectColor = Color.White.toArgb(),
    extra = 0,
    extraColor = Color.White.toArgb(),
    params = "",
    extraParams = ""
)

data class FavoriteSyncEvent(
    val lightingId: Int,
    val extraId: Int
)