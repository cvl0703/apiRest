import java.net.HttpURLConnection
import java.net.URI

fun main() {
    val r = httpGet("https://6942ab9169b12460f31251fa.mockapi.io/trabajoApiRest")
    print(r)
}

fun httpGet(url: String): String {
    val url = URI.create(url).toURL()
    val conn = url.openConnection() as HttpURLConnection
    val responseCode: String
    try {
        conn.requestMethod = "GET"
        conn.connectTimeout = 1000
        conn.readTimeout = 1000
        conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Android)")
        responseCode = conn.inputStream.bufferedReader().readText()
    } finally {
        conn.disconnect()
    }
    return responseCode
}