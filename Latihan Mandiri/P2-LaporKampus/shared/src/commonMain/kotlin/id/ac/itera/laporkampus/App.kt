package id.ac.itera.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import ui.LayarDaftar
import model.Laporan
import model.StatusLaporan
import ui.BarisLokasi

val contoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti"))
)

@Composable
fun App() = MaterialTheme {
    BarisLokasi(contoh[1].lokasi, contoh[1].judul)
}