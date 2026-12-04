package ui

import ai.AsistenLaporan
import ai.AsistenPalsu
import ai.SaranLaporan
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
import kotlin.test.assertIs

private class AsistenGagalUji : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException("kuota habis"))
}

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {

    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(StandardTestDispatcher())
    }

    @AfterTest
    fun selesai() {
        Dispatchers.resetMain()
    }

    @Test
    fun awalnyaKosong() {
        // Arrange & Act
        val vm = AsistenViewModel(AsistenPalsu())

        // Assert
        assertEquals(AsistenUiState.Kosong, vm.ui.value)
    }

    @Test
    fun asistenBerhasilMenampilkanSaran() = runTest {
        // Arrange
        val vm = AsistenViewModel(AsistenPalsu())

        // Act
        vm.minta("AC di GKU 1 R201 netes ke meja")
        advanceUntilIdle()

        // Assert
        assertIs<AsistenUiState.Saran>(vm.ui.value)
    }

    @Test
    fun asistenGagalMenampilkanPesan() = runTest {
        // Arrange
        val vm = AsistenViewModel(AsistenGagalUji())

        // Act
        vm.minta("AC di GKU 1 R201 netes ke meja")
        advanceUntilIdle()

        // Assert
        assertIs<AsistenUiState.Gagal>(vm.ui.value)
    }
}