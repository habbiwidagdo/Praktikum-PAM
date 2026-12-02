package ui

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*


@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel() }
) {
    val state by vm.uiState.collectAsState()
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        KolomTeks("Judul", state.judul, vm::ubahJudul)
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)
        Button(onClick = vm::kirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }
        state.pesan?.let { Text(it) }
    }
}