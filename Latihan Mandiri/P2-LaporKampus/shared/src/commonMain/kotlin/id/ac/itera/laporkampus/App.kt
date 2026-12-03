package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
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
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.List, contentDescription = "Daftar") },
                    label = { Text("Daftar") },
                    selected = currentDestination?.hierarchy?.any { it.route?.contains("Daftar") == true } == true,
                    onClick = {
                        // Navigate polos tanpa popUpTo / restoreState
                        navController.navigate(Rute.Daftar)
                    },
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Add, contentDescription = "Form") },
                    label = { Text("Form") },
                    selected = currentDestination?.hierarchy?.any { it.route?.contains("Form") == true } == true,
                    onClick = {
                        // Navigate polos tanpa popUpTo / restoreState
                        navController.navigate(Rute.Form)
                    },
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profil") },
                    label = { Text("Profil") },
                    selected = currentDestination?.hierarchy?.any { it.route?.contains("Profil") == true } == true,
                    onClick = {
                        // Navigate polos tanpa popUpTo / restoreState
                        navController.navigate(Rute.Profil(nama = "Pelapor Kampus"))
                    },
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Rute.Daftar,
            modifier = Modifier.padding(innerPadding),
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
                    selesai = {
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
}
