package id.ac.itera.laporkampus

import data.pantauStatus
import model.label
import model.StatusLaporan
import data.ambilLaporan
import data.ambilRiwayat
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlin.test.Test
import kotlin.time.measureTime

class StatusLaporanTest {
    @Test
    fun main() = runBlocking {
        pantauStatus(7)
            .filter { it !is StatusLaporan.Baru }
            .map { it.label() }
            .onEach { println(it) }
            .collect { println(it) }
    }
}