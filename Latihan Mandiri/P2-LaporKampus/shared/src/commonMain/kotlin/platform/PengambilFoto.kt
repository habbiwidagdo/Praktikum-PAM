package platform

interface PengambilFoto {
    suspend fun ambilFotoBukti(): ByteArray?
}