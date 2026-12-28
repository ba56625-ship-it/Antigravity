package com.cafeteria.shiftcalculator

import java.net.URI
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

object WhatsAppLinkParser {

    private val WHATSAPP_HOSTS = setOf(
        "api.whatsapp.com",
        "wa.me",
        "chat.whatsapp.com",
        "web.whatsapp.com"
    )

    fun isWhatsAppUri(uriString: String?): Boolean {
        if (uriString.isNullOrBlank()) return false
        return try {
            val uri = URI(uriString)
            val scheme = uri.scheme?.lowercase() ?: return false
            if (scheme == "whatsapp") return true
            val host = uri.host?.lowercase() ?: return false
            host in WHATSAPP_HOSTS
        } catch (_: Exception) {
            false
        }
    }

    fun extractShareText(uriString: String?): String? {
        if (uriString.isNullOrBlank()) return null
        return try {
            val uri = URI(uriString)
            val rawQuery = uri.rawQuery ?: return null
            for (pair in rawQuery.split("&")) {
                val eqIdx = pair.indexOf('=')
                if (eqIdx <= 0) continue
                val key = URLDecoder.decode(pair.substring(0, eqIdx), StandardCharsets.UTF_8.name())
                if (key == "text") {
                    val value = URLDecoder.decode(pair.substring(eqIdx + 1), StandardCharsets.UTF_8.name())
                    if (value.isNotEmpty()) return value
                }
            }
            null
        } catch (_: Exception) {
            null
        }
    }
}
