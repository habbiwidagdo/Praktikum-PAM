package id.ac.itera.laporkampus

import data.pantauStatus
import model.label
import data.ambilLaporan
import data.ambilRiwayat
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.collect
import kotlin.test.Test
import kotlin.time.measureTime

class StatusLaporanTest {
    @Test
    fun main() = runBlocking {
        val aliran = pantauStatus(7)
        println("Sebelum collect")
        aliran.collect { status ->
            println(status.label())
        }
        aliran.collect { status ->
            println(status.label())
        }
        println("Sesudah collect")
        println(measureTime { aliran.collect( ) }.inWholeMilliseconds)
    }
}