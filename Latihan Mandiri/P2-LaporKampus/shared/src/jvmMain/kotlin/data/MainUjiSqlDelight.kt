package data

import data.buatDatabase
import data.DriverFactory

fun main() {
    val db = buatDatabase(DriverFactory())
    jalankanUjiSimpanDanBaca(db)
}