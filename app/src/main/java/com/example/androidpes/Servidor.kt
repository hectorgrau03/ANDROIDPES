package com.example.androidpes

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

object Servidor {
    suspend fun obtenirDades(): String {
        return withContext(Dispatchers.IO) {
            try {
                val url = URL("http://192.168.1.124:9000/android")
                val connection = url.openConnection() as HttpURLConnection

                try {
                    connection.requestMethod = "GET"
                    connection.connectTimeout = 5000
                    connection.readTimeout = 5000

                    val responseCode = connection.responseCode

                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader(
                            InputStreamReader(connection.inputStream)
                        ).use { reader ->
                            reader.readText()
                        }
                    } else {
                        "Error HTTP: $responseCode"
                    }
                } finally {
                    connection.disconnect()
                }
            } catch (e: Exception) {
                "Error de red: ${e.localizedMessage}"
            }
        }
    }

    suspend fun enviarUsuari(n: String, p: String, c: String = ""): String {
        return withContext(Dispatchers.IO) {
            try {
                val nEnc = URLEncoder.encode(n, "UTF-8")
                val pEnc = URLEncoder.encode(p, "UTF-8")
                val cEnc = URLEncoder.encode(c, "UTF-8")

                val url = URL("http://10.192.113.200:9000/android/registre")
                val connection = url.openConnection() as HttpURLConnection

                try {
                    connection.requestMethod = "POST"
                    connection.doOutput = true
                    connection.connectTimeout = 5000
                    connection.readTimeout = 5000

                    connection.setRequestProperty(
                        "Content-Type",
                        "application/x-www-form-urlencoded"
                    )

                    val parametres = "n=$nEnc&p=$pEnc&c=$cEnc"
                    connection.outputStream.use { output ->
                        output.write(parametres.toByteArray(Charsets.UTF_8))
                        output.flush()
                    }
                    val responseCode = connection.responseCode
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader(
                            InputStreamReader(connection.inputStream)
                        ).use { reader ->
                            reader.readText()
                        }
                    } else {
                        "Error HTTP: $responseCode"
                    }
                } finally {
                    connection.disconnect()
                }
            } catch (e: Exception) {
                "Error de red: ${e.localizedMessage}"
            }
        }
    }
}
