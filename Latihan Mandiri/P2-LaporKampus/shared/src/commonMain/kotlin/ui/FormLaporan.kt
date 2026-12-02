package ui

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.*
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material3.Button

@Composable

fun FormLaporan() {
//    var judul by remember { mutableStateOf("") }
    var judul by rememberSaveable { mutableStateOf("") }
//    val judul = remember { mutableStateOf("") }
//    val (judul, setJudul) = remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    val galatJudul = if (judul.length in 1..2) "Minimal 3 Huruf" else null
    Column {
        KolomTeks("Judul", judul, { judul = it }, pesanGalat = galatJudul)
        KolomTeks("Lokasi", lokasi, { lokasi = it })
        Text("Pratinjau: $judul di $lokasi")
        Button(
            onClick = {judul =""; lokasi = ""}) {
            Text("Kosongkan")
        }
    }
}