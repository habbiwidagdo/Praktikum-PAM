package ai

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}