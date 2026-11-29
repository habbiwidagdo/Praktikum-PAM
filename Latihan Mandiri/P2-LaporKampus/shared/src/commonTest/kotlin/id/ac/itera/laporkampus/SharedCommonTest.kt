package id.ac.itera.laporkampus

import data.ambilLaporan
import data.ambilRiwayat
import kotlinx.coroutines.*
//import kotlinx.coroutines.async
//import kotlinx.coroutines.launch
//import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.time.measureTime

class StatusLaporanTest {
    @Test
    fun main() = runBlocking {
        launch { println("Notifikasi terkirim") }
        val bersamaan = measureTime {
            val a = async { ambilLaporan(7) }
            val b = async { ambilRiwayat(7) }
            a.await()
            b.await()
//            println(a.await().judul)
//            println(b.await())
        }
        val berurutan = measureTime {
            ambilLaporan(7)
            ambilRiwayat(7)
        }
        println("Bersamaan: ${bersamaan.inWholeMilliseconds} ms")
        println("Berurutan: ${berurutan.inWholeMilliseconds} ms")
    }
}