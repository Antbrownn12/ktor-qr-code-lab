package com.example

import io.ktor.http.HttpHeaders
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    saveQRCode("Antoine.Brown@lc.lehman.edu", "my_email.png")

    routing {
        get("/") {
            call.respondText("Server is online at Lehman College.")
        }

        get("/qr") {
            val text = call.request.queryParameters["text"]

            if (text.isNullOrBlank()) {
                call.respondText("Please provide text in the query parameter, like /qr?text=Hello")
            } else {
                val qrStream = generateQRCodeStream(text)
                call.response.header(HttpHeaders.ContentType, "image/png")
                call.respondBytes(qrStream.toByteArray())
            }
        }
    }
}