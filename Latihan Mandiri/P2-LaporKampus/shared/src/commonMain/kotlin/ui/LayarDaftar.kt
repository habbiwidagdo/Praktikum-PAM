package ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import model.Laporan
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import androidx.compose.ui.graphics.Color
import model.StatusLaporan

@Composable
fun LayarDaftar(semua: List<Laporan>) {
    val baru = semua.filter { it.status is StatusLaporan.Baru }
    val judul = semua.map { it.judul }
    val terbaru = semua.sortedByDescending { it.id }
    val perLokasi = semua.groupBy { it.lokasi }
    val adaFoto = semua.count { it.fotoUrl != null }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
//        verticalArrangement = Arrangement.SpaceBetween
//        verticalArrangement = Arrangement.Center
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { Text(it.judul) }

    }
}