package ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun FormLaporanScreen(
    selesai: () -> Unit = {},
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() },
) {
    val state by vm.uiState.collectAsState()

    LaunchedEffect(state.pesan) {
        if (state.pesan != null) {
            selesai()
        }
    }

    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        OutlinedButton(onClick = selesai) {
            Text("Kembali")
        }
        KolomTeks("Judul", state.judul, vm::ubahJudul)
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)
        Button(
            onClick = vm::kirim,
            enabled = state.bisaKirim,
        ) {
            Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
        }
        state.pesan?.let { Text(it) }
    }
}
