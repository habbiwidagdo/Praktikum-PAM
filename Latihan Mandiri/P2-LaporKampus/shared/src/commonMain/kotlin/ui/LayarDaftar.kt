package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import model.Laporan

@Composable
fun LayarDaftar(
    daftar: List<Laporan>,
    pesanInfo: String? = null,
    onSegarkan: () -> Unit = {},
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = bukaForm) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = pesanInfo ?: "Daftar Laporan")
                Button(onClick = onSegarkan) {
                    Text("Segarkan")
                }
            }
            Box(modifier = Modifier.weight(1f)) {
                DaftarLaporan(
                    semua = daftar,
                    onPilih = { bukaDetail(it.id) }
                )
            }
        }
    }
}