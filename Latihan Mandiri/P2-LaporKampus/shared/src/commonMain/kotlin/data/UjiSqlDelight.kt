package data

import id.ac.itera.laporkampus.db.LaporKampusDatabase
import model.Laporan
import model.StatusLaporan

fun jalankanUjiSimpanDanBaca(db: LaporKampusDatabase): List<Laporan> {
    val queries = db.laporanQueries

    val laporanPertama = Laporan(
        id = 1,
        judul = "Proyektor mati",
        lokasi = "GKU 1 R201",
        fotoUrl = null,
        status = StatusLaporan.Baru
    )
    val laporanKedua = Laporan(
        id = 2,
        judul = "AC bocor",
        lokasi = "GKU 2 R305",
        fotoUrl = null,
        status = StatusLaporan.Diproses("Pak Joko")
    )

    val barisPertama = laporanPertama.keBaris()
    queries.simpan(
        id = barisPertama.id,
        judul = barisPertama.judul,
        lokasi = barisPertama.lokasi,
        fotoUrl = barisPertama.fotoUrl,
        status = barisPertama.status,
        petugas = barisPertama.petugas,
        catatan = barisPertama.catatan
    )

    val barisKedua = laporanKedua.keBaris()
    queries.simpan(
        id = barisKedua.id,
        judul = barisKedua.judul,
        lokasi = barisKedua.lokasi,
        fotoUrl = barisKedua.fotoUrl,
        status = barisKedua.status,
        petugas = barisKedua.petugas,
        catatan = barisKedua.catatan
    )

    val hasilBaris = queries.semua().executeAsList()
    val hasilModel = hasilBaris.map { it.keModel() }

    println("Jumlah baris tersimpan: ${hasilModel.size}")
    hasilModel.forEach { println(it) }

    return hasilModel
}