package ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import model.Laporan

@Composable
fun DetailLaporanScreen(
    laporan: Laporan?,
    onKembali: () -> Unit = {}
) {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(onClick = onKembali) {
                Text("Kembali")
            }
            if (laporan != null) {
                Text(laporan.judul, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Lokasi: ${laporan.lokasi}", color = Color.Gray, fontSize = 16.sp)
                LabelStatus(laporan.status)
            } else {
                Text("Laporan tidak ditemukan", fontSize = 18.sp, color = Color.Red)
            }
        }
    }
}
