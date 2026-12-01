package ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import model.Laporan
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.TextButton
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Upload
import androidx.compose.material.icons.filled.Warning

@Composable
fun Button(laporan: Laporan) {
    Column {
        Text(
            text = laporan.judul,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Button(onClick = { }){Text("Kirim Laporan")}
        OutlinedButton(onClick = { }){Text("Simpan Draf")}
        TextButton(onClick = { }){Text("Batal")}
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = "Prioritas Tinggi",
            tint = Color.Yellow
        )
        Icon(
            imageVector = Icons.Default.Upload,
            contentDescription = "Unggah File",
            tint = Color.Yellow
        )
        Icon(
            imageVector = Icons.Default.Download,
            contentDescription = "Download File",
            tint = Color.Yellow
        )
    }
}