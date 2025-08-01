package led.server.ui.model

import led.server.data.entity.FavoriteEntity
import led.server.data.util.defaultFavorite

data class ControlUI (
    val showDialog: Boolean = false,
    val showExtraDialog: Boolean = false,
    val showSaveDialog: Boolean = false,
    val LightMode: Int = 0,
    val ExtraLightMode: Int = 0,
    val CurrentScreen: ScreenOption= ScreenOption.LIGHTING,
    val favorite: FavoriteEntity = defaultFavorite(),
    val favNames: List<String> = emptyList(),
    val isOn: Boolean = true
)

enum class ScreenOption {
    LIGHTING, EXTRA, FAVORITES
}