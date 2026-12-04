package ai

fun susunPrompt(deskripsi: String): String = buildString {
    // 1. Peran
    appendLine("Kamu membantu admin fasilitas kampus ITERA.")

    // 2. Konteks
    appendLine("Gedung: " + GEDUNG.joinToString())
    appendLine("Kategori: " + KATEGORI.joinToString())
    appendLine("Urgensi Tinggi bila membahayakan orang atau merusak fasilitas penting.")

    // 3. Format
    appendLine("Jawab hanya dengan JSON sesuai skema.")

    // 4. Contoh
    appendLine("Contoh: lampu R305 GKU 2 kedip berarti kategori Listrik, gedung GKU 2, urgensi Rendah.")

    // Masukan pengguna diletakkan paling akhir setelah semua aturan
    append("Deskripsi pelapor: $deskripsi")
}