package ui

import androidx.compose.runtime.Composable
import model.Laporan
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.*
import androidx.compose.foundation.layout.*

@Composable
fun FotoLaporan(laporan: Laporan) {
    Box(
        modifier = Modifier.fillMaxWidth().height(160.dp),
        contentAlignment = Alignment.TopStart
    ) {
        FotoAtauKosong(laporan.fotoUrl)
        LabelStatus(laporan.status)
    }
}