package platform

class PemberitahuPalsu : Pemberitahu {
    val riwayatPesan = mutableListOf<String>()

    override fun tampilkan(judul: String, isi: String) {
        riwayatPesan.add("$judul: $isi")
    }
}