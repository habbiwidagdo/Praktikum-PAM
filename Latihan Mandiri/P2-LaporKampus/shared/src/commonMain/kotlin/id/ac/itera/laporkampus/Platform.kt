package id.ac.itera.laporkampus

interface Platform {
    val name: String
}
expect fun vibrate()
expect fun getPlatform(): Platform

expect fun namaPlatform(): String

fun sapaan(): String =
    "LaporKampus berjalan di ${namaPlatform()}"