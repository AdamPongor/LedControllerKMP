package led.server.feature.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import led.server.data.entity.FavoriteEntity
import led.server.domain.usecases.favorite.FavoriteUseCases
import led.server.ui.model.FavoriteUI
import led.server.ui.util.UiEvent

class FavoritesViewModel(
    private val favoritesUseCases: FavoriteUseCases
) : ViewModel() {
    private val _state = MutableStateFlow(FavoriteState())
    val state = _state.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        viewModelScope.launch {
            favoritesUseCases.getFavorites().collect { allFavorites ->
                _state.update {
                    it.copy(favorites = it.favorites.copy(
                        favoriteEntities = allFavorites
                    ))
                }
            }
        }
    }

    fun onEvent(event: FavoriteEvent){
        when (event) {
            is FavoriteEvent.RemoveFavorite -> {
                viewModelScope.launch {
                    favoritesUseCases.deleteFavorite(event.fav)
                }
            }
        }
    }
}

data class FavoriteState(
    val favorites: FavoriteUI = FavoriteUI()
)

sealed class FavoriteEvent {
    data class RemoveFavorite(val fav: FavoriteEntity): FavoriteEvent()
}