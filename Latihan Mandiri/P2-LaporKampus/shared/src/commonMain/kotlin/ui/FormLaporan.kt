package ui

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import androidx.compose.material3.Text
import androidx.compose.material3.TextField

@Composable
fun FormLaporan() {
    var judul = "" // variabel biasa
    Column {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}