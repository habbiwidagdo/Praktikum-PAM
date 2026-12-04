package ui

import data.SumberUji
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
class FormLaporanViewModelTest {

    private lateinit var sumber: SumberUji

    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(StandardTestDispatcher())
        sumber = SumberUji()
    }

    @AfterTest
    fun selesai() {
        Dispatchers.resetMain()
    }

    @Test
    fun kirimBerhasilMengosongkanForm() = runTest {
        // Arrange
        val vm = FormLaporanViewModel(sumber)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")

        // Act
        vm.kirim()
        advanceUntilIdle()

        // Assert
        assertEquals(1, sumber.terkirim.size)
        assertEquals("", vm.uiState.value.judul)
        assertEquals("", vm.uiState.value.lokasi)
        assertEquals("Laporan terkirim", vm.uiState.value.pesan)
    }

    @Test
    fun kirimGagalTidakMenghapusIsian() = runTest {
        // Arrange
        sumber.gagal = true
        val vm = FormLaporanViewModel(sumber)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")

        // Act
        vm.kirim()
        advanceUntilIdle()

        // Assert
        assertEquals(0, sumber.terkirim.size)
        assertEquals("AC mati", vm.uiState.value.judul)
        assertEquals("GKU 1 R201", vm.uiState.value.lokasi)
        assertNotNull(vm.uiState.value.pesan)
    }
}