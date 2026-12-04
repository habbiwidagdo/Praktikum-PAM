package id.ac.itera.laporkampus

import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun vibrate() {
    // Implementasi getar di Android
}
actual fun getPlatform(): Platform = AndroidPlatform()

actual fun namaPlatform(): String =
    "Android ${Build.VERSION.SDK_INT}"