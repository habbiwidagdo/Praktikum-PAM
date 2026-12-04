package data

import kotlinx.coroutines.flow.Flow
import model.Laporan

interface Sumber<T> {
    suspend fun semua(): List<T>
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
    suspend fun kirim(baru: T): T
}

interface SumberOffline<T> {
    fun pantauSemua(): Flow<List<T>>
    suspend fun segarkan()
    suspend fun kirim(baru: T): T
}