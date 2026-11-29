package id.ac.itera.laporkampus

import kotlin.test.Test
import kotlin.test.assertEquals

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}

fun warna(s: StatusLaporan): String = when (s) {
    StatusLaporan.Baru -> "abu-abu"
    is StatusLaporan.Diproses -> "kuning"
    is StatusLaporan.Selesai -> "hijau"
    is StatusLaporan.Ditolak -> "merah"
}

class StatusLaporanTest {
    @Test
    fun main() {
        val statusDitolak: StatusLaporan = StatusLaporan.Ditolak("Foto tidak jelas")
        println(warna(statusDitolak))
    }
//    fun example() {
//        assertEquals(3, 1 + 2)
//    }
}