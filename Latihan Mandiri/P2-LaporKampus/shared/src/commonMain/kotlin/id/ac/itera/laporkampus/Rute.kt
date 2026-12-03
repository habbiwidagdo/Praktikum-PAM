package id.ac.itera.laporkampus

import kotlinx.serialization.Serializable

sealed interface Rute {
    @Serializable
    data object Daftar : Rute

    @Serializable
    data object Form : Rute

    @Serializable
    data class Detail(val id: Int) : Rute

    @Serializable
    data class Profil(val nama: String = "Mahasiswa") : Rute

    @Serializable
    data object Statistik : Rute
}
