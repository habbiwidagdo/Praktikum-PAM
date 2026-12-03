package data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import model.Laporan
import model.StatusLaporan

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(
        listOf(
            Laporan(1, "Proyektor mati", "GKU 1 R201", null),
            Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
            Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti"))
        )
    )
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String): Int {
        var idTerbaru = 0
        _daftar.update { lama ->
            val nextId = (lama.maxOfOrNull { it.id } ?: 0) + 1
            idTerbaru = nextId
            lama + Laporan(nextId, judul, lokasi, null)
        }
        return idTerbaru
    }

    fun ubahStatus(id: Int, statusBaru: StatusLaporan) {
        _daftar.update { lama ->
            lama.map { item ->
                if (item.id == id) item.copy(status = statusBaru) else item
            }
        }
    }
}