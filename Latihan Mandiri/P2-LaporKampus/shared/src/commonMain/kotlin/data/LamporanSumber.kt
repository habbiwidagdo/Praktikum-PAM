package data

import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import model.Laporan
import kotlin.system.measureTimeMillis

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000) // pura-pura menunggu server
    return Laporan(id, "Proyektor mati", "GKU 1 R201", null)
}
suspend fun ambilRiwayat(id: Int): List<String> {
    delay(1500)
    return listOf("Dikirim 08.10", "Diterima 08.40")
}

fun main() = runBlocking {
    launch { println("Notifikasi terkirim") }
    val laporan = async { ambilLaporan(7) }
    val riwayat = async { ambilRiwayat(7) }
    println(laporan.await().judul)
    println(riwayat.await())
}