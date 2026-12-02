package id.ac.itera.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import ui.LayarDaftar
import model.Laporan
import model.StatusLaporan
import ui.BarisLokasi
import ui.FotoLaporan
import ui.DaftarLaporan
import ui.FormLaporan
import data.PenyimpananLaporan
import ui.FormLaporanScreen
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.*

//val contoh = listOf(
//    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
//    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
//    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti"))
//)

val banyak = List(200) { i ->
    Laporan(i, "Laporan ke-$i", "GKU ${i % 3 + 1}", null)
}

@Composable
fun App() = MaterialTheme {
//    DaftarLaporan(banyak, onPilih = { println("Dipilih #${it.id}") })
//    FormLaporan()
    var diForm by remember { mutableStateOf(false) }
    val daftar by PenyimpananLaporan.daftar.collectAsState()
    Column {
        Button(onClick = { diForm = !diForm }) {
            Text(if (diForm) "Lihat daftar" else "Lapor")
        }
        if (diForm) FormLaporanScreen() else DaftarLaporan(daftar, onPilih = { })
    }
}