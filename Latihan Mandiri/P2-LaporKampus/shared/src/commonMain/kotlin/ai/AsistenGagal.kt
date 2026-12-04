package ai

class AsistenGagal(
    private val pesanError: String = "Koneksi atau layanan AI gagal"
) : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> {
        return Result.failure(IllegalStateException(pesanError))
    }
}