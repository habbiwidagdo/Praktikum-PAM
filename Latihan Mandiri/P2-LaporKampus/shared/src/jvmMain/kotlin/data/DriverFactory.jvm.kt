package data

import app.cash.sqldelight.db.SqlDriver
import id.ac.itera.laporkampus.db.LaporKampusDatabase
import java.io.File
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        val dbDir = File(System.getProperty("user.home"), ".laporkampus")
        if (!dbDir.exists()) dbDir.mkdirs()
        val dbFile = File(dbDir, "laporkampus.db")
        val driver = JdbcSqliteDriver("jdbc:sqlite:${dbFile.absolutePath}")
        if (!dbFile.exists()) {
            LaporKampusDatabase.Schema.create(driver)
        }
        return driver
    }
}