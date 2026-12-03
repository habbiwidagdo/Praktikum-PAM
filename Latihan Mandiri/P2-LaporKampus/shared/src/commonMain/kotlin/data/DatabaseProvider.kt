package data

import id.ac.itera.laporkampus.db.LaporKampusDatabase

fun buatDatabase(driverFactory: DriverFactory): LaporKampusDatabase {
    return LaporKampusDatabase(driverFactory.createDriver())
}