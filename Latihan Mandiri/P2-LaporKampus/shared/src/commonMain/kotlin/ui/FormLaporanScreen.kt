package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import data.DataDraf

@Composable
fun FormLaporanScreen(
    state: FormLaporanUiState,
    drafAwal: DataDraf = DataDraf(),
    onMuatDraf: (DataDraf) -> Unit = {},
    onUbahJudul: (String) -> Unit,
    onUbahLokasi: (String) -> Unit,
    onSimpanOtomatis: (String, String) -> Unit = { _, _ -> },
    onKirim: () -> Unit,
    selesai: (Int?) -> Unit
) {
    LaunchedEffect(drafAwal) {
        if (state.judul.isEmpty() && state.lokasi.isEmpty() &&
            (drafAwal.judul.isNotEmpty() || drafAwal.lokasi.isNotEmpty())
        ) {
            onMuatDraf(drafAwal)
        }
    }

    LaunchedEffect(state.judul, state.lokasi) {
        if (state.judul.isNotEmpty() || state.lokasi.isNotEmpty()) {
            onSimpanOtomatis(state.judul, state.lokasi)
        }
    }

    LaunchedEffect(state.pesan) {
        if (state.pesan == "Laporan terkirim") {
            selesai(state.idBaru)
        }
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KolomTeks("Judul", state.judul, onUbahJudul)
        KolomTeks("Lokasi", state.lokasi, onUbahLokasi)
        Button(onClick = onKirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }
        state.pesan?.let { Text(it) }
    }
}