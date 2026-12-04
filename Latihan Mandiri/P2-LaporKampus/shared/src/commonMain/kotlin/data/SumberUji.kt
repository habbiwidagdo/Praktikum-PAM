package data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import model.Laporan

class SumberUji(
    awal: List<Laporan> = emptyList()
) : Sumber<Laporan> {

    private val aliran = MutableStateFlow(awal)
    val terkirim = mutableListOf<Laporan>()
    var gagal: Boolean = false

    override suspend fun semua(): List<Laporan> {
        if (gagal) error("internet kampus mati")
        return aliran.value.toList()
    }

    override suspend fun ambil(id: Int): Laporan {
        if (gagal) error("internet kampus mati")
        return aliran.value.first { it.id == id }
    }

    override fun pantau(id: Int): Flow<Laporan> =
        aliran.map { daftar -> daftar.first { it.id == id } }

    override suspend fun kirim(baru: Laporan): Laporan {
        if (gagal) error("internet kampus mati")
        val tersimpan = baru.copy(id = terkirim.size + 1)
        terkirim += tersimpan
        aliran.update { it + tersimpan }
        return tersimpan
    }
}