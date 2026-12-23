package com.aura.assistant

import android.content.Context
import android.content.Intent
import android.media.AudioManager
import android.net.Uri
import android.os.BatteryManager
import android.provider.Settings
import java.net.URLEncoder
import kotlin.math.*

/** AURA feature modules — har feature alag function, naya feature yahan jodo. */
object Features {
    /** Return reply text agar command handle hua, warna null. */
    fun handle(ctx: Context, raw: String): String? {
        val t = raw.lowercase()
        val prefs = ctx.getSharedPreferences("aura_memory", Context.MODE_PRIVATE)
        return when {
            // Battery
            t.contains("battery") -> {
                val bm = ctx.getSystemService(Context.BATTERY_SERVICE) as BatteryManager
                val pct = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)
                "Battery $pct percent hai."
            }
            // Volume
            t.contains("volume") && (t.contains("badha") || t.contains("tez") || t.contains("up")) -> {
                val am = ctx.getSystemService(Context.AUDIO_SERVICE) as AudioManager
                am.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_RAISE, AudioManager.FLAG_SHOW_UI)
                "Volume badha diya."
            }
            t.contains("volume") && (t.contains("kam") || t.contains("down") || t.contains("dhire")) -> {
                val am = ctx.getSystemService(Context.AUDIO_SERVICE) as AudioManager
                am.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_LOWER, AudioManager.FLAG_SHOW_UI)
                "Volume kam kar diya."
            }
            t.contains("silent") || t.contains("mute") -> {
                val am = ctx.getSystemService(Context.AUDIO_SERVICE) as AudioManager
                am.setStreamVolume(AudioManager.STREAM_MUSIC, 0, AudioManager.FLAG_SHOW_UI)
                "Sound band kar diya."
            }
            // Call (dial screen, khud call nahi lagati — safety)
            t.contains("call karo") || t.contains("phone karo") -> {
                val num = Regex("[0-9]{10}").find(t)?.value
                if (num != null) {
                    ctx.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$num")))
                    "Number $num par call screen khol di, call button tum dabao."
                } else "Number bolo, 10 digit ka. Jaise: call karo 9876543210"
            }
            // SMS draft
            t.contains("sms") || t.contains("message bhejo") -> {
                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("sms:")))
                "Message app khol diya, likh ke bhej do."
            }
            // Web search
            t.startsWith("search karo") || t.contains("google karo") || t.contains("search kar") -> {
                val q = raw.substringAfter("karo", "").substringAfter("kar", "").trim()
                if (q.isEmpty()) "Kya search karun? Bolo: search karo …"
                else {
                    ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=" + URLEncoder.encode(q, "UTF-8"))))
                    "$q search kar rahi hoon."
                }
            }
            // YouTube search
            t.contains("youtube par") || t.contains("youtube me") -> {
                val q = raw.substringAfter("par", "").substringAfter("me", "").trim()
                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/results?search_query=" + URLEncoder.encode(q.ifEmpty { "trending" }, "UTF-8"))))
                "YouTube par $q dhoondh rahi hoon."
            }
            // Maps
            t.contains("map") || t.contains("rasta") || t.contains("location") -> {
                val q = raw.replace(Regex("(?i)map|rasta|location|kholo|dikhao|ka"), "").trim()
                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=" + URLEncoder.encode(q.ifEmpty { "nearby" }, "UTF-8"))))
                "Map khol rahi hoon."
            }
            // WiFi / Bluetooth settings
            t.contains("wifi") -> { ctx.startActivity(Intent(Settings.ACTION_WIFI_SETTINGS)); "WiFi settings khol di." }
            t.contains("bluetooth") -> { ctx.startActivity(Intent(Settings.ACTION_BLUETOOTH_SETTINGS)); "Bluetooth settings khol di." }
            t.contains("brightness") -> { ctx.startActivity(Intent(Settings.ACTION_DISPLAY_SETTINGS)); "Brightness settings khol di, wahan se badlo." }
            // Calculator
            t.contains("plus") || t.contains("minus") || t.contains("guna") || t.contains("divide") ||
            Regex("\\d+\\s*[+\\-x*/]\\s*\\d+").containsMatchIn(t) -> calc(t) ?: "Hisaab samajh nahi aaya. Jaise bolo: 25 plus 17"
            // Notes
            t.contains("note likho") || t.contains("note karo") -> {
                val note = raw.substringAfter("likho", "").substringAfter("karo", "").trim()
                if (note.isEmpty()) "Kya note karun?"
                else {
                    val old = prefs.getString("notes", "") ?: ""
                    prefs.edit().putString("notes", (old + "\n• " + note).trim()).apply()
                    "Note kar liya: $note"
                }
            }
            t.contains("notes") || t.contains("note dikhao") -> {
                val n = prefs.getString("notes", "") ?: ""
                if (n.isEmpty()) "Koi note nahi hai." else "Tumhare notes:\n$n"
            }
            // Joke
            t.contains("joke") || t.contains("chutkula") -> listOf(
                "Teacher: Homework kahan hai? Student: Sir, wo to sapne me kiya tha, abhi yaad nahi!",
                "Doctor: Tumhe araam ki sakht zaroorat hai. Patient: To bill bhi araam se bharunga!",
                "Pappu: Meri ghadi 2 ghante peeche hai. Dost: To aage kar le. Pappu: Phir office jaldi pahunch jaunga!"
            ).random()
            // Storage
            t.contains("storage") || t.contains("space kitna") -> {
                val stat = android.os.StatFs(android.os.Environment.getDataDirectory().path)
                val freeGb = stat.availableBytes / (1024 * 1024 * 1024)
                "Phone me lagbhag $freeGb GB jagah khaali hai."
            }
            // WhatsApp draft (bhejna tumhare haath me)
            t.contains("whatsapp par likho") || t.contains("whatsapp message") -> {
                val msg = raw.substringAfter("likho", "").trim()
                val i = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"; setPackage("com.whatsapp")
                    putExtra(Intent.EXTRA_TEXT, msg.ifEmpty { "Namaste" })
                }
                try { ctx.startActivity(i); "WhatsApp me message taiyaar kar diya, bhejna tum dabao." }
                catch (e: Exception) { "WhatsApp nahi mila is phone me." }
            }
            // Gaana / video
            t.contains("gaana") || t.contains("song") || t.contains("video chalao") -> {
                val q = raw.replace(Regex("(?i)gaana|song|video|chalao|lagao|sunao"), "").trim()
                ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/results?search_query=" + URLEncoder.encode(q.ifEmpty { "hindi song" }, "UTF-8"))))
                "YouTube par ${q.ifEmpty { "gaana" }} chala rahi hoon."
            }
            // Shopping / kaam list
            t.contains("list me") || t.contains("list add") -> {
                val item = raw.substringAfter("me", "").substringAfter("add", "").trim()
                if (item.isEmpty()) "List me kya jodun?"
                else {
                    val old = prefs.getString("list", "") ?: ""
                    prefs.edit().putString("list", (old + "\n• " + item).trim()).apply()
                    "List me jod diya: $item"
                }
            }
            t.contains("list dikhao") || t.contains("meri list") -> {
                val l = prefs.getString("list", "") ?: ""
                if (l.isEmpty()) "List khaali hai." else "Tumhari list:\n$l"
            }
            // Mausam — sheher ka naam bolo, Open-Meteo free bina key
            t.contains("mausam") || t.contains("weather") -> {
                val city = raw.replace(Regex("(?i)mausam|weather|kaisa hai|ka|batao|aaj"), "").trim()
                if (city.isEmpty()) "Kis sheher ka mausam? Bolo: mausam Delhi"
                else weather(ctx, city)
            }
            // Motivation
            t.contains("motivat") || t.contains("himmat") || t.contains("thak gaya") ->
                "Thakna mana nahi hai, rukna mana hai. Ek chhota step aaj, bada sapna kal. Main saath hoon."
            else -> null
        }
    }

    private fun weather(ctx: Context, city: String): String {
        // Network call background me, jawab notification jaisa toast + chat me baad me
        Thread {
            try {
                val geo = java.net.URL("https://geocoding-api.open-meteo.com/v1/search?name=" + URLEncoder.encode(city, "UTF-8") + "&count=1").readText()
                val lat = Regex("\"latitude\":([0-9.\\-]+)").find(geo)?.groupValues?.get(1)
                val lon = Regex("\"longitude\":([0-9.\\-]+)").find(geo)?.groupValues?.get(1)
                if (lat == null || lon == null) throw Exception("sheher nahi mila")
                val w = java.net.URL("https://api.open-meteo.com/v1/forecast?latitude=$lat&longitude=$lon&current=temperature_2m,relative_humidity_2m").readText()
                val temp = Regex("\"temperature_2m\":([0-9.\\-]+)").find(w)?.groupValues?.get(1)
                val hum = Regex("\"relative_humidity_2m\":([0-9.]+)").find(w)?.groupValues?.get(1)
                android.os.Handler(android.os.Looper.getMainLooper()).post {
                    android.widget.Toast.makeText(ctx, "$city mausam: $temp°C, nami $hum%", android.widget.Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                android.os.Handler(android.os.Looper.getMainLooper()).post {
                    android.widget.Toast.makeText(ctx, "Mausam nahi mila, net check karo", android.widget.Toast.LENGTH_LONG).show()
                }
            }
        }.start()
        return "$city ka mausam dekh rahi hoon, ek second…"
    }

    private fun calc(t: String): String? {
        val nums = Regex("\\d+(\\.\\d+)?").findAll(t).map { it.value.toDouble() }.toList()
        if (nums.size < 2) return null
        val (a, b) = nums[0] to nums[1]
        val r = when {
            t.contains("plus") || t.contains("+") -> a + b
            t.contains("minus") || t.contains("-") -> a - b
            t.contains("guna") || t.contains("x") || t.contains("*") -> a * b
            t.contains("divide") || t.contains("/") -> if (b == 0.0) return "Zero se divide nahi hota." else a / b
            else -> return null
        }
        val rs = if (r == floor(r)) r.toLong().toString() else r.toString()
        return "Jawab hai $rs."
    }
}
