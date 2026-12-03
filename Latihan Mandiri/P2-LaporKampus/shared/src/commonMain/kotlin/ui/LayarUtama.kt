package ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import model.Laporan

@Composable
fun LayarUtama(
    semua: List<Laporan>,
    onTambahLaporan: () -> Unit = {},
    onPilihLaporan: (Laporan) -> Unit = {},
    onBukaProfil: () -> Unit = {},
    onBukaStatistik: () -> Unit = {},
) {
    val terbaru = semua.sortedByDescending { it.id }
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onTambahLaporan) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        },
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text("LaporKampus", fontSize = 28.sp)
                Row {
                    IconButton(onClick = onBukaStatistik) {
                        Icon(Icons.Default.BarChart, contentDescription = "Statistik")
                    }
                    IconButton(onClick = onBukaProfil) {
                        Icon(Icons.Default.Person, contentDescription = "Profil")
                    }
                }
            }
            DaftarLaporan(terbaru, onPilih = onPilihLaporan)
        }
    }
}
