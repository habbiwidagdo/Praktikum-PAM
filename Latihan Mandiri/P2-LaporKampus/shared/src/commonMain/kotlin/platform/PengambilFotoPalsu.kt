package platform

class PengambilFotoPalsu(
    private val hasilContoh: ByteArray? = byteArrayOf(0xFF.toByte(), 0xD8.toByte(), 0xFF.toByte())
) : PengambilFoto {
    var jumlahDipanggil: Int = 0
        private set

    override suspend fun ambilFotoBukti(): ByteArray? {
        jumlahDipanggil++
        return hasilContoh
    }
}