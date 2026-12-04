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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import data.DataDraf
import data.DriverFactory
import data.LaporanApi
import data.PenyimpananDraf
import data.SumberLaporanOffline
import data.buatClient
import data.buatDatabase
import data.pesanUntuk
import kotlinx.coroutines.launch
import nav.RuteAsisten
import nav.RuteBeranda
import nav.RuteDetail
import nav.RuteForm
import nav.RuteProfil
import nav.TAB
import nav.pindahTab
//import ui.DataDraf as UiDataDraf
import ui.DetailUiState
import ui.FormLaporanScreen
import ui.FormLaporanUiState
import ui.LayarDaftar
import ui.LayarDetail
//import ui.StatusLaporan
import model.Laporan
import model.StatusLaporan as ModelStatusLaporan


@Composable
fun LaporKampusApp(driverFactory: DriverFactory) {
    val scope = rememberCoroutineScope()
    val db = remember(driverFactory) { buatDatabase(driverFactory) }
    val sumberOffline = remember(db) {
        SumberLaporanOffline(
            db = db,
            api = LaporanApi(buatClient())
        )
    }
    val penyimpananDraf = remember(db) { PenyimpananDraf(db) }

    val daftarLaporan by sumberOffline.pantauSemua().collectAsState(initial = emptyList())
    val drafTersimpan by penyimpananDraf.pantauDraf().collectAsState(initial = DataDraf())
    var pesanSegar by remember { mutableStateOf<String?>(null) }

    var formState by remember { mutableStateOf(FormLaporanUiState()) }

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
                        daftar = daftarLaporan,
                        pesanInfo = pesanSegar,
                        onSegarkan = {
                            scope.launch {
                                pesanSegar = "Memuat..."
                                pesanSegar = try {
                                    sumberOffline.segarkan()
                                    null
                                } catch (e: kotlinx.coroutines.CancellationException) {
                                    throw e
                                } catch (e: Exception) {
                                    pesanUntuk(e)
                                }
                            }
                        },
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                        bukaForm = { nav.navigate(RuteForm) }
                    )
                }
                composable<RuteDetail> { entry ->
                    val id = entry.toRoute<RuteDetail>().id
                    val ditemukan = daftarLaporan.find { it.id == id }
                    val detailState = if (ditemukan == null) {
                        DetailUiState.TidakDitemukan
                    } else {
                        DetailUiState.Ada(ditemukan)
                    }
                    LayarDetail(
                        state = detailState,
                        kembali = { nav.popBackStack() }
                    )
                }
                composable<RuteForm> {
                    FormLaporanScreen(
                        state = formState,
                        drafAwal = drafTersimpan,
                        onMuatDraf = { draf ->
                            formState = formState.copy(
                                judul = draf.judul,
                                lokasi = draf.lokasi
                            )
                        },
                        onUbahJudul = { teks ->
                            formState = formState.copy(judul = teks.take(40), pesan = null)
                        },
                        onUbahLokasi = { teks ->
                            formState = formState.copy(lokasi = teks, pesan = null)
                        },
                        onSimpanOtomatis = { judul, lokasi ->
                            scope.launch {
                                penyimpananDraf.simpan(judul, lokasi)
                            }
                        },
                        onKirim = {
                            if (!formState.bisaKirim) return@FormLaporanScreen
                            scope.launch {
                                formState = formState.copy(sedangMengirim = true)
                                try {
                                    val terkirim = sumberOffline.kirim(
                                        Laporan(
                                            id = 0,
                                            judul = formState.judul,
                                            lokasi = formState.lokasi,
                                            fotoUrl = null,
                                            status = ModelStatusLaporan.Baru
                                        )
                                    )
                                    penyimpananDraf.hapus()
                                    formState = FormLaporanUiState(
                                        pesan = "Laporan terkirim",
                                        idBaru = terkirim.id
                                    )
                                } catch (e: kotlinx.coroutines.CancellationException) {
                                    throw e
                                } catch (e: Exception) {
                                    formState = formState.copy(
                                        sedangMengirim = false,
                                        pesan = pesanUntuk(e)
                                    )
                                }
                            }
                        },
                        selesai = { idBaru ->
                            formState = FormLaporanUiState()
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