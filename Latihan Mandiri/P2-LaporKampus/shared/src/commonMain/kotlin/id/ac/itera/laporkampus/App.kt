package id.ac.itera.laporkampus

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import data.PenyimpananLaporan
import kotlinx.serialization.Serializable
import ui.DetailLaporanScreen
import ui.FormLaporanScreen
import ui.LayarUtama

@Serializable
object LayarUtamaRoute

@Serializable
object FormLaporanRoute

@Serializable
data class DetailLaporanRoute(val id: Int)

@Composable
fun App() = MaterialTheme {
    val navController = rememberNavController()
    val daftar by PenyimpananLaporan.daftar.collectAsState()

    NavHost(
        navController = navController,
        startDestination = LayarUtamaRoute,
    ) {
        composable<LayarUtamaRoute> {
            LayarUtama(
                semua = daftar,
                onTambahLaporan = {
                    navController.navigate(FormLaporanRoute)
                },
                onPilihLaporan = { laporan ->
                    navController.navigate(DetailLaporanRoute(laporan.id))
                },
            )
        }
        composable<FormLaporanRoute> {
            FormLaporanScreen(
                onKembali = {
                    navController.popBackStack()
                },
            )
        }
        composable<DetailLaporanRoute> { backStackEntry ->
            val route: DetailLaporanRoute = backStackEntry.toRoute()
            val laporan = daftar.find { it.id == route.id }
            DetailLaporanScreen(
                laporan = laporan,
                onKembali = {
                    navController.popBackStack()
                },
            )
        }
    }
}
