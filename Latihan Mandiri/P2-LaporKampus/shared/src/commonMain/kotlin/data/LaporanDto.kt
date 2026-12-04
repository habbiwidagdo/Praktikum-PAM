package data

import kotlinx.serialization.Serializable
import model.Laporan
import model.StatusLaporan

@Serializable
data class LaporanDto(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: String,
    val petugas: String? = null,
    val catatan: String? = null,
    val fotoUrl: String? = null
)

@Serializable
data class LaporanBaruDto(
    val judul: String,
    val lokasi: String
)

fun LaporanDto.keLaporan(): Laporan = Laporan(
    id = id,
    judul = judul,
    lokasi = lokasi,
    fotoUrl = fotoUrl,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty())
        else -> StatusLaporan.Baru
    }
)