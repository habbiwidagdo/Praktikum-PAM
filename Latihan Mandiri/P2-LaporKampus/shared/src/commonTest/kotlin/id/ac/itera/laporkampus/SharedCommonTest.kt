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

class StatusLaporanTest {
    @Test
    fun main() = runBlocking {
        println(muatAman(7))
//        println(muatAman(0))
        pantauStatus(7)
            .onEach { if (it is StatusLaporan.Selesai) error("Koneksi putus") }
            .map { it.label() }
            .catch { emit("Status tidak bisa dimuat") }
//            .filter { it !is StatusLaporan.Baru }
            .collect { println(it) }
    }
}