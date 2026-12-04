package data

import id.ac.itera.laporkampus.db.Laporan as LaporanRow
import model.Laporan
import model.StatusLaporan

fun LaporanRow.keModel(): Laporan {
    val statusModel = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(catatan.orEmpty())
        else -> StatusLaporan.Baru
    }
    return Laporan(
        id = id.toInt(),
        judul = judul,
        lokasi = lokasi,
        fotoUrl = fotoUrl,
        status = statusModel
    )
}

fun Laporan.keBaris(): LaporanRow {
    val (kodeStatus, namaPetugas, catatanSelesai) = when (val s = status) {
        StatusLaporan.Baru -> Triple("Baru", null, null)
        is StatusLaporan.Diproses -> Triple("Diproses", s.petugas, null)
        is StatusLaporan.Selesai -> Triple("Selesai", null, s.catatan)
    }
    return LaporanRow(
        id = id.toLong(),
        judul = judul,
        lokasi = lokasi,
        fotoUrl = fotoUrl,
        status = kodeStatus,
        petugas = namaPetugas,
        catatan = catatanSelesai
    )
}