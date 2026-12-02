package id.ac.itera.laporkampus

import data.pantauStatus
import model.label
import model.StatusLaporan
import data.ambilLaporan
import data.ambilRiwayat
import data.muatAman
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.catch
import kotlin.test.Test
import kotlin.time.measureTime

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) aksi(i)
}

class StatusLaporanTest {
    @Test
    fun main() = runBlocking {
        ulangi(3) { println("Laporan ke-$it") }
//        println(muatAman(7))
//        println(muatAman(0))
//        pantauStatus(7)
//            .onEach { if (it is StatusLaporan.Selesai) error("Koneksi putus") }
//            .map { it.label() }
//            .catch { emit("Status tidak bisa dimuat") }
//            .filter { it !is StatusLaporan.Baru }
//            .collect { println(it) }
    }
}