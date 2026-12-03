package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import nav.RuteAsisten
import nav.RuteBeranda
import nav.RuteDetail
import nav.RuteForm
import nav.RuteProfil
import nav.TAB
import nav.pindahTab
import ui.DetailViewModel
import ui.FormLaporanScreen
import ui.LayarDaftar
import ui.LayarDetail
import data.PenyimpananLaporan

@Composable
fun LaporKampusApp() {
    val nav = rememberNavController()

    MaterialTheme {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    val entry by nav.currentBackStackEntryAsState()
                    TAB.forEach { tab ->
                        NavigationBarItem(
                            selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                            onClick = { pindahTab(nav, tab.rute) },
                            icon = { Icon(tab.ikon, contentDescription = null) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        ) { padding ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(padding)
            ) {
                composable<RuteBeranda> {
                    LayarDaftar(
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                        bukaForm = { nav.navigate(RuteForm) }
                    )
                }
//                composable<RuteDetail> { entry ->
//                    val id = entry.toRoute<RuteDetail>().id
//                    val vm = viewModel(key = "detail_$id") { DetailViewModel(id) }
//                    val state by vm.uiState.collectAsState()
//                    LayarDetail(
//                        state = state,
//                        kembali = { nav.popBackStack() }
//                    )
//                }
                composable<RuteDetail> { entry ->
                    val id = entry.toRoute<RuteDetail>().id
                    val vm = viewModel(key = "detail_$id") { DetailViewModel(id) }
                    val state by vm.uiState.collectAsState()
                    LayarDetail(
                        state = state,
                        kembali = { nav.popBackStack() },
                        onUbahStatus = { statusBaru ->
                            PenyimpananLaporan.ubahStatus(id, statusBaru)
                        }
                    )
                }
                composable<RuteForm> {
                    FormLaporanScreen(
                        selesai = { idBaru ->
                            if (idBaru != null) {
                                nav.navigate(RuteDetail(idBaru)) {
                                    popUpTo<RuteBeranda>()
                                    launchSingleTop = true
                                }
                            } else {
                                nav.popBackStack()
                            }
                        }
                    )
                }
                composable<RuteAsisten> {
                    Text("Asisten AI, diisi di Modul 9")
                }
                composable<RuteProfil> {
                    Text("Profil")
                }
            }
        }
    }
}