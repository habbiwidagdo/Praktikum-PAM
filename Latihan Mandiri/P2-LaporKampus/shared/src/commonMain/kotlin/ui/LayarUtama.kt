package ui

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import model.Laporan
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.material.icons.filled.Add

@Composable
fun LayarUtama(semua: List<Laporan>) {
    val terbaru = semua.sortedByDescending { it.id }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Modul 5 */ }) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text("LaporKampus", fontSize = 28.sp, modifier = Modifier.padding(16.dp))
            DaftarLaporan(terbaru, onPilih = { })
        }
    }
}