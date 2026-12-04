package id.ac.itera.laporkampus

class JVMPlatform: Platform {
    override val name: String = "Java ${System.getProperty("java.version")}"
}
actual fun vibrate() {
    println("Desktop tidak mendukung getar")
}
actual fun getPlatform(): Platform = JVMPlatform()

actual fun namaPlatform(): String = "Desktop JVM"