package com.joehxblog.qrreader

import java.net.HttpURLConnection
import java.net.URL

interface IRequestMaker {
    fun request(url: String, method: String): Pair<Int, String?>
}

class RequestMaker: IRequestMaker {
    override fun request(url: String, method: String): Pair<Int, String?> {
        val connection = URL(url).openConnection() as HttpURLConnection

        try {
            connection.requestMethod = method
            connection.instanceFollowRedirects = false
            connection.connectTimeout = 10_000
            connection.readTimeout = 10_000
            connection.setRequestProperty("User-Agent", "QRReader")
            connection.setRequestProperty("Range", "bytes=0-0")

            val status = connection.responseCode
            val location = connection.getHeaderField("Location")

            return status to location
        } finally {
            connection.disconnect()
        }
    }
}