package data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToOneOrNull
import id.ac.itera.laporkampus.db.LaporKampusDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.map

data class DataDraf(
    val judul: String = "",
    val lokasi: String = ""
)

class PenyimpananDraf(private val db: LaporKampusDatabase) {
    private val queries = db.drafQueries

    fun pantauDraf(): Flow<DataDraf> =
        queries.ambilDraf()
            .asFlow()
            .mapToOneOrNull(Dispatchers.IO)
            .map { row ->
                if (row == null) DataDraf()
                else DataDraf(judul = row.judul, lokasi = row.lokasi)
            }

    suspend fun simpan(judul: String, lokasi: String) {
        withContext(Dispatchers.IO) {
            queries.simpanDraf(judul = judul, lokasi = lokasi)
        }
    }

    suspend fun hapus() {
        withContext(Dispatchers.IO) {
            queries.hapusDraf()
        }
    }
}