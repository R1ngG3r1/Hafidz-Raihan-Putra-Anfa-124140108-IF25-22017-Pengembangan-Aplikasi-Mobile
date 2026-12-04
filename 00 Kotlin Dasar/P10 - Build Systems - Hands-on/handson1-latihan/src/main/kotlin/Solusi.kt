import java.util.Properties

fun main() {
    val inputStream = object {}.javaClass.classLoader.getResourceAsStream("app.properties")

    val properties = Properties()
    properties.load(inputStream)

    println("Nama aplikasi: ${properties.getProperty("app.name")}")
    println("Versi: ${properties.getProperty("app.version")}")
}