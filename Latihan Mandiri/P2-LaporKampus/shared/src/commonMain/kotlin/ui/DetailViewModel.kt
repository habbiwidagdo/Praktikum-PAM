package ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.Sumber
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import model.Laporan

sealed interface DetailUiState {
    data object Memuat : DetailUiState
    data object TidakDitemukan : DetailUiState
    data class Ada(val laporan: Laporan) : DetailUiState
}

class DetailViewModel(
    private val id: Int,
    private val sumber: Sumber<Laporan>
) : ViewModel() {

    val uiState: StateFlow<DetailUiState> = flow {
        emit(DetailUiState.Memuat)
        val item = runCatching { sumber.ambil(id) }.getOrNull()
        emit(if (item != null) DetailUiState.Ada(item) else DetailUiState.TidakDitemukan)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DetailUiState.Memuat
    )
}