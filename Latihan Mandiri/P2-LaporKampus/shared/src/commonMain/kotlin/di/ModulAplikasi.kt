package di

import ai.AsistenGemini
import ai.AsistenLaporan
import ai.AsistenPalsu
import ai.GEMINI_MODEL
import data.LaporanApi
import data.Sumber
import data.SumberLaporanJaringan
import data.buatClient
import kotlinx.serialization.json.Json
import model.Laporan
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import ui.AsistenViewModel
import ui.DetailViewModel
import ui.FormLaporanViewModel

val dataModule = module {
    single { buatClient() }
    single { LaporanApi(get()) }
    single<Sumber<Laporan>> { SumberLaporanJaringan(get()) }
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { FormLaporanViewModel(get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id, get()) }
}