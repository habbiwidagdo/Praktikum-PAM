package data

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow(contoh) // tiga laporan dari Modul 3
    val daftar: StateFlow<List<Laporan>> = _daftar.asStateFlow()
    fun tambah(judul: String, lokasi: String) = _daftar.update { lama ->
        lama + Laporan(lama.size + 1, judul, lokasi, null)
    }
}