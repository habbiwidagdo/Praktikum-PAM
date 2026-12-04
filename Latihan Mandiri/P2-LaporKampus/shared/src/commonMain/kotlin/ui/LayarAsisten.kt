package ui

import ai.SaranLaporan
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LayarAsisten(
    vm: AsistenViewModel = koinViewModel(),
    onPakaiSaran: (ai.SaranLaporan) -> Unit = {}
) {
    val state by vm.ui.collectAsState()
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi kerusakan") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = state != AsistenUiState.Memuat
        ) {
            Text("Minta saran")
        }

        when (val s = state) {
            AsistenUiState.Kosong -> {
                Text("Tulis deskripsi laporan lalu tekan Minta saran.")
            }
            AsistenUiState.Memuat -> {
                CircularProgressIndicator()
            }
            is AsistenUiState.Saran -> {
                KartuSaran(
                    saran = s.isi,
                    onPakai = { onPakaiSaran(s.isi) },
                    onAbaikan = { vm.abaikan() }
                )
            }
            is AsistenUiState.Gagal -> {
                Text(s.pesan)
            }
        }
    }
}