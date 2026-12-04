package data

fun artiStatus(kode: Int): String = when (kode) {
    in 200..299 -> "Berhasil ($kode): permintaan diterima."
    in 300..399 -> "Pengalihan ($kode): alamat sumber daya dialihkan."
    in 400..499 -> "Kesalahan klien ($kode): periksa permintaan atau data."
    in 500..599 -> "Kesalahan server ($kode): server sedang bermasalah."
    else -> "Status tidak dikenal ($kode)."
}