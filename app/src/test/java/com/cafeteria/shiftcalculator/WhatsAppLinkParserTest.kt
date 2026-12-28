package com.cafeteria.shiftcalculator

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WhatsAppLinkParserTest {

    @Test
    fun detectsWhatsAppHostsAndSchemes() {
        assertTrue(WhatsAppLinkParser.isWhatsAppUri("https://api.whatsapp.com/send?text=hello"))
        assertTrue(WhatsAppLinkParser.isWhatsAppUri("https://wa.me/?text=hello"))
        assertTrue(WhatsAppLinkParser.isWhatsAppUri("whatsapp://send?text=hello"))
        assertFalse(WhatsAppLinkParser.isWhatsAppUri("https://appassets.androidplatform.net/assets/www/index.html"))
        assertFalse(WhatsAppLinkParser.isWhatsAppUri("https://example.com"))
        assertFalse(WhatsAppLinkParser.isWhatsAppUri(null))
    }

    @Test
    fun extractsEncodedArabicShareMessage() {
        val url = "https://api.whatsapp.com/send?text=%D8%AA%D8%B3%D9%84%D9%8A%D9%85%20%D8%A7%D9%84%D8%B4%D9%81%D8%AA%0A%D8%B3%D9%8A%D8%B3%D8%AA%D9%85%20%3D%201500"
        val extracted = WhatsAppLinkParser.extractShareText(url)
        assertEquals("تسليم الشفت\nسيستم = 1500", extracted)
    }

    @Test
    fun returnsNullWhenTextParameterMissing() {
        assertNull(WhatsAppLinkParser.extractShareText("https://api.whatsapp.com/send?phone=201000000000"))
        assertNull(WhatsAppLinkParser.extractShareText("not a valid uri :::"))
    }
}
