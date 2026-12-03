package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import data.PenyimpananLaporan
import ui.DetailLaporanScreen
import ui.FormLaporanScreen
import ui.LayarUtama
import ui.SapaanPelapor

@Composable
fun App() = MaterialTheme {
    val navController = rememberNavController()
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Rute.Daftar,
    ) {
        composable<Rute.Daftar> {
            LayarUtama(
                semua = daftar,
                onTambahLaporan = {
                    navController.navigate(Rute.Form)
                },
                onPilihLaporan = { laporan ->
                    navController.navigate(Rute.Detail(laporan.id))
                },
                onBukaProfil = {
                    navController.navigate(Rute.Profil(nama = "Pelapor Kampus"))
                },
                onBukaStatistik = {
                    navController.navigate(Rute.Statistik)
                },
            )
        }
        composable<Rute.Form> {
            FormLaporanScreen(
                onKembali = {
                    navController.popBackStack()
                },
            )
        }
        composable<Rute.Detail> { backStackEntry ->
            val route: Rute.Detail = backStackEntry.toRoute()
            val laporan = daftar.find { it.id == route.id }
            DetailLaporanScreen(
                laporan = laporan,
                onKembali = {
                    navController.popBackStack()
                },
            )
        }
        composable<Rute.Profil> { backStackEntry ->
            val route: Rute.Profil = backStackEntry.toRoute()
            Column(Modifier.padding(16.dp)) {
                OutlinedButton(onClick = { navController.popBackStack() }) {
                    Text("Kembali")
                }
                Spacer(Modifier.height(16.dp))
                SapaanPelapor(nama = route.nama)
            }
        }
        composable<Rute.Statistik> {
            Column(Modifier.padding(16.dp)) {
                OutlinedButton(onClick = { navController.popBackStack() }) {
                    Text("Kembali")
                }
                Spacer(Modifier.height(16.dp))
                Text("Statistik Laporan", fontSize = 24.sp)
                Text("Total Laporan Aktif: ${daftar.size}", fontSize = 16.sp)
            }
        }
    }
}
