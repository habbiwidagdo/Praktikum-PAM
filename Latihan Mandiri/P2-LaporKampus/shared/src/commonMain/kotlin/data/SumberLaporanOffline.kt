package data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import id.ac.itera.laporkampus.db.LaporKampusDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import model.Laporan

class SumberLaporanOffline(
    private val db: LaporKampusDatabase,
    private val api: LaporanApi
) : SumberOffline<Laporan> {

    private val queries = db.laporanQueries

    override fun pantauSemua(): Flow<List<Laporan>> =
        queries.semua()
            .asFlow()
            .mapToList(Dispatchers.IO)
            .map { rows -> rows.map { it.keModel() } }

    override suspend fun segarkan() {
        withContext(Dispatchers.IO) {
            val dataDariServer = api.semua().map { it.keLaporan() }
            db.transaction {
                queries.hapusSemua()
                dataDariServer.forEach { laporan ->
                    val baris = laporan.keBaris()
                    queries.simpan(
                        id = baris.id,
                        judul = baris.judul,
                        lokasi = baris.lokasi,
                        fotoUrl = baris.fotoUrl,
                        status = baris.status,
                        petugas = baris.petugas,
                        catatan = baris.catatan
                    )
                }
            }
        }
    }

    override suspend fun kirim(baru: Laporan): Laporan =
        withContext(Dispatchers.IO) {
            val tersimpan = api.kirim(
                LaporanBaruDto(judul = baru.judul, lokasi = baru.lokasi)
            ).keLaporan()
            val baris = tersimpan.keBaris()
            queries.simpan(
                id = baris.id,
                judul = baris.judul,
                lokasi = baris.lokasi,
                fotoUrl = baris.fotoUrl,
                status = baris.status,
                petugas = baris.petugas,
                catatan = baris.catatan
            )
            tersimpan
        }
}