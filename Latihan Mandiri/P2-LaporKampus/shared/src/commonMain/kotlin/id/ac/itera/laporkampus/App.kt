package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import di.dataModule
import di.uiModule
import nav.RuteAsisten
import nav.RuteBeranda
import nav.RuteDetail
import nav.RuteForm
import nav.RuteProfil
import nav.TAB
import nav.pindahTab
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import ui.FormLaporanScreen
import ui.LayarAsisten

@Composable
fun App() {
    KoinApplication(
        application = {
            modules(dataModule, uiModule)
        }
    ) {
        LaporKampusApp()
    }
}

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
                    Text("Beranda / Daftar Laporan")
                }
                composable<RuteDetail> { entry ->
                    val id = entry.toRoute<RuteDetail>().id
                    val vm = koinViewModel<ui.DetailViewModel> { parametersOf(id) }
                    Text("Detail Laporan #$id (${vm.hashCode()})")
                }
                composable<RuteForm> {
                    FormLaporanScreen(
                        selesai = { nav.popBackStack() }
                    )
                }
                composable<RuteAsisten> {
                    LayarAsisten(vm = koinViewModel())
                }
                composable<RuteProfil> {
                    Text("Profil")
                }
            }
        }
    }
}