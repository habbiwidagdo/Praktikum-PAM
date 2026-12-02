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


@Composable

fun FormLaporan() {
//    var judul by remember { mutableStateOf("") }
    var judul by rememberSaveable { mutableStateOf("") }
//    val judul = remember { mutableStateOf("") }
//    val (judul, setJudul) = remember { mutableStateOf("") }
    Column {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}