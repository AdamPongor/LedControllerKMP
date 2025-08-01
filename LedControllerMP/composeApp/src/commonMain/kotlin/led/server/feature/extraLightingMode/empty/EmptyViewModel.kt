package led.server.feature.extraLightingMode.empty

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import led.server.data.util.ExtraFunctions
import led.server.data.util.FavoriteStore

class EmptyViewModel(
    val favStore: FavoriteStore
): ViewModel() {

    val extra = ExtraFunctions[0]

    init {
        viewModelScope.launch {
            favStore.favoriteSyncEvent.collect { event ->
                updateFavStore(event.extraId)
            }
        }
    }

    fun updateFavStore(id: Int){
        if (id == extra.ID){
            favStore.setExtra(extra.ID, Color.Black, "")
        }
    }
}