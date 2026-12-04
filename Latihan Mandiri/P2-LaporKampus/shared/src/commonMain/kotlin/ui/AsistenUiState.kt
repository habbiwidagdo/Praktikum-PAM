package ai

import kotlinx.coroutines.delay

class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        delay(1000)
        return Result.success(
            SaranLaporan(
                kategori = KATEGORI.firstOrNull() ?: "AC",
                gedung = GEDUNG.firstOrNull() ?: "GKU 1",
                urgensi = "Sedang",
                alasan = "Saran tiruan berdasarkan deskripsi: $isi"
            )
        )
    }
}