package id.ac.itera.laporkampus

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment


import laporkampus.shared.generated.resources.Res
import laporkampus.shared.generated.resources.compose_multiplatform

@Composable
//@Preview

fun App() = MaterialTheme {
    var tampil by remember { mutableStateOf(false) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("LaporKampus")
        Button(onClick = { tampil = !tampil }) {
            Text("Cek platform")
        }
        AnimatedVisibility(tampil) { Text(sapaan()) }
    }
}