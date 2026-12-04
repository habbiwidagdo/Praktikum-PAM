package ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import data.Sumber
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import model.Laporan

class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>
) : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update { it.copy(judul = teks.take(40), pesan = null) }
    }

    fun ubahLokasi(teks: String) {
        _uiState.update { it.copy(lokasi = teks, pesan = null) }
    }

    fun kirim() {
        val saatIni = _uiState.value
        if (!saatIni.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            _uiState.value = try {
                val terkirim = sumber.kirim(
                    Laporan(
                        id = 0,
                        judul = saatIni.judul,
                        lokasi = saatIni.lokasi,
                        fotoUrl = null
                    )
                )
                FormLaporanUiState(
                    pesan = "Laporan terkirim",
                    idBaru = terkirim.id
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                saatIni.copy(
                    sedangMengirim = false,
                    pesan = "Gagal mengirim laporan. Coba lagi."
                )
            }
        }
    }
}