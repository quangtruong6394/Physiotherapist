package com.example.physiotherapy.website

import com.sun.net.httpserver.HttpServer
import java.io.File
import java.net.InetSocketAddress
import java.util.concurrent.Executors

private val contentTypes = mapOf(
    "html" to "text/html; charset=utf-8",
    "css" to "text/css; charset=utf-8",
    "js" to "text/javascript; charset=utf-8",
    "svg" to "image/svg+xml",
    "webp" to "image/webp",
    "jpg" to "image/jpeg",
    "png" to "image/png",
    "woff2" to "font/woff2",
)

/** Where to send /fees, /fees.html or /fees/index.html: always /fees/. Null if the address is fine as it is. */
private fun addressWithoutHtml(root: File, path: String): String? {
    val slug = path.removeSuffix(".html").removeSuffix("index").trim('/')
    val isPage = slug.isEmpty() || slug.all { it.isLetterOrDigit() || it in "-/" } && File(root, "$slug/index.html").isFile
    val address = if (slug.isEmpty()) "/" else "/$slug/"
    return address.takeIf { isPage && "/$path" != address }
}

/** Serves the built site to this computer only, for checking it before upload. */
fun main(args: Array<String>) {
    val root = File(args[0]).canonicalFile
    val server = HttpServer.create(InetSocketAddress("127.0.0.1", 8080), 256)
    server.executor = Executors.newFixedThreadPool(16)
    server.createContext("/") { exchange ->
        exchange.use {
            val path = it.requestURI.path.trimStart('/')
            val file = File(root, path).canonicalFile.let { f -> if (f.isDirectory) File(f, "index.html") else f }
            val newAddress = addressWithoutHtml(root, path)
            if (newAddress != null) {
                it.responseHeaders["Location"] = newAddress
                it.sendResponseHeaders(302, -1)
            } else if (file.isFile && file.startsWith(root)) {
                val bytes = file.readBytes()
                it.responseHeaders["Content-Type"] = contentTypes[file.extension] ?: "application/octet-stream"
                it.responseHeaders["Cache-Control"] = "no-cache"
                if (it.requestMethod == "HEAD") {
                    it.sendResponseHeaders(200, -1)
                } else {
                    it.sendResponseHeaders(200, bytes.size.toLong())
                    it.responseBody.write(bytes)
                }
            } else {
                it.sendResponseHeaders(404, -1)
            }
        }
    }
    server.start()
    println("Serving $root at http://127.0.0.1:8080/  (Ctrl+C to stop)")
}
