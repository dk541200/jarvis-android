package com.aura.assistant

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.hardware.camera2.CameraManager
import android.os.Bundle
import android.provider.AlarmClock
import android.provider.MediaStore
import android.provider.Settings
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity(), TextToSpeech.OnInitListener {
    private lateinit var avatar: TextView
    private lateinit var status: TextView
    private lateinit var chat: TextView
    private lateinit var input: EditText
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var mode = "ON"
    private var torchOn = false
    private val prefs by lazy { getSharedPreferences("aura_memory", Context.MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#0B0F1A"))
            setPadding(40, 60, 40, 40)
        }
        val title = TextView(this).apply {
            text = "AURA"; textSize = 34f; setTextColor(Color.parseColor("#22D3EE"))
            gravity = Gravity.CENTER; setTypeface(typeface, android.graphics.Typeface.BOLD)
        }
        avatar = TextView(this).apply {
            text = "😊"; textSize = 64f; gravity = Gravity.CENTER
            layoutParams = LinearLayout.LayoutParams(320, 320).apply {
                gravity = Gravity.CENTER_HORIZONTAL; topMargin = 30; bottomMargin = 20
            }
            background = GradientDrawable().apply {
                shape = GradientDrawable.OVAL
                setColor(Color.parseColor("#12303A"))
                setStroke(6, Color.parseColor("#22D3EE"))
            }
        }
        status = TextView(this).apply {
            text = "AURA ACTIVE — mic dabao aur bolo"; textSize = 16f
            setTextColor(Color.parseColor("#A5F3FC")); gravity = Gravity.CENTER
        }
        val modeRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER
            setPadding(0, 24, 0, 8)
        }
        listOf("ON", "SLEEP", "OFF").forEach { m ->
            modeRow.addView(Button(this).apply {
                text = m
                setOnClickListener { setMode(m) }
            })
        }
        chat = TextView(this).apply {
            text = "AURA: Namaste! Main AURA hoon. Bolo, kya karna hai?\n(Try: YouTube kholo / Torch on karo / Time kya hai / Yaad rakho mera naam dost hai)"
            textSize = 16f; setTextColor(Color.WHITE); setPadding(10, 30, 10, 30)
        }
        val scroll = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(-1, 0, 1f)
            addView(chat)
        }
        val mic = Button(this).apply {
            text = "🎤  BOLO (Mic)"
            textSize = 20f
            setOnClickListener { startListening() }
        }
        val inputRow = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        input = EditText(this).apply {
            hint = "Ya yahan likho…"; setTextColor(Color.WHITE)
            setHintTextColor(Color.GRAY)
            layoutParams = LinearLayout.LayoutParams(0, -2, 1f)
        }
        val send = Button(this).apply {
            text = "Bhejo"
            setOnClickListener {
                val t = input.text.toString().trim()
                if (t.isNotEmpty()) { input.setText(""); handle(t) }
            }
        }
        inputRow.addView(input); inputRow.addView(send)
        root.addView(title); root.addView(avatar); root.addView(status)
        root.addView(modeRow); root.addView(scroll); root.addView(mic); root.addView(inputRow)
        setContentView(root)
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.RECORD_AUDIO), 1)
        }
    }

    private fun setMode(m: String) {
        mode = m
        when (m) {
            "ON" -> { avatar.text = "😊"; status.text = "AURA ACTIVE — mic dabao aur bolo"; speak("Main jaag gayi hoon. Bolo, kya karna hai?") }
            "SLEEP" -> { avatar.text = "😴"; status.text = "AURA SLEEPING — ON dabao jagane ke liye"; speak("Theek hai, main so rahi hoon.") }
            "OFF" -> { avatar.text = "⚫"; status.text = "AURA OFF"; tts?.stop() }
        }
    }

    override fun onInit(s: Int) {
        if (s == TextToSpeech.SUCCESS) {
            val r = tts?.setLanguage(Locale("hi", "IN"))
            if (r == TextToSpeech.LANG_MISSING_DATA || r == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.language = Locale.ENGLISH
            }
            ttsReady = true
        }
    }

    private fun speak(text: String) {
        avatar.text = "🗣️"
        if (ttsReady) tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "aura")
        avatar.postDelayed({ if (mode == "ON") avatar.text = "😊" }, 2500)
    }

    private fun reply(userText: String, auraText: String) {
        chat.text = "Tum: $userText\n\nAURA: $auraText\n\n" + chat.text
        speak(auraText)
    }

    private fun startListening() {
        if (mode != "ON") { Toast.makeText(this, "Pehle ON dabao", Toast.LENGTH_SHORT).show(); return }
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            Toast.makeText(this, "Is phone me voice recognition nahi hai, likh ke bhejo", Toast.LENGTH_LONG).show(); return
        }
        val sr = SpeechRecognizer.createSpeechRecognizer(this)
        avatar.text = "👂"; status.text = "Sun rahi hoon… bolo"
        sr.setRecognitionListener(object : RecognitionListener {
            override fun onResults(b: Bundle) {
                val list = b.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                status.text = "AURA ACTIVE — mic dabao aur bolo"
                if (!list.isNullOrEmpty()) handle(list[0]) else reply("", "Kuch suna nahi, dobara bolo.")
                sr.destroy()
            }
            override fun onError(e: Int) {
                status.text = "AURA ACTIVE — mic dabao aur bolo"; avatar.text = "😕"
                Toast.makeText(this@MainActivity, "Suna nahi, dobara try karo", Toast.LENGTH_SHORT).show()
                sr.destroy()
            }
            override fun onReadyForSpeech(p: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(v: Float) {}
            override fun onBufferReceived(b: ByteArray?) {}
            override fun onEndOfSpeech() { avatar.text = "🤔" }
            override fun onPartialResults(b: Bundle?) {}
            override fun onEvent(t: Int, b: Bundle?) {}
        })
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN")
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
        }
        sr.startListening(intent)
    }

    private fun openApp(pkg: String, name: String, userText: String) {
        val intent = packageManager.getLaunchIntentForPackage(pkg)
        if (intent != null) {
            reply(userText, "$name khol rahi hoon.")
            startActivity(intent)
        } else reply(userText, "$name is phone me installed nahi hai.")
    }

    private fun setTorch(on: Boolean, userText: String) {
        try {
            val cm = getSystemService(Context.CAMERA_SERVICE) as CameraManager
            val id = cm.cameraIdList.firstOrNull { cm.getCameraCharacteristics(it).get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE) == true }
            if (id == null) { reply(userText, "Is phone me torch nahi mili."); return }
            cm.setTorchMode(id, on); torchOn = on
            reply(userText, if (on) "Torch on kar di." else "Torch band kar di.")
        } catch (e: Exception) { reply(userText, "Torch nahi chali: ${e.message}") }
    }

    private fun handle(raw: String) {
        if (mode != "ON") { Toast.makeText(this, "Pehle ON dabao", Toast.LENGTH_SHORT).show(); return }
        val t = raw.lowercase(Locale.ROOT)
        avatar.text = "🤔"
        when {
            t.contains("youtube") -> openApp("com.google.android.youtube", "YouTube", raw)
            t.contains("whatsapp") -> openApp("com.whatsapp", "WhatsApp", raw)
            t.contains("instagram") -> openApp("com.instagram.android", "Instagram", raw)
            t.contains("camera") -> { reply(raw, "Camera khol rahi hoon."); startActivity(Intent(MediaStore.ACTION_IMAGE_CAPTURE)) }
            t.contains("setting") -> { reply(raw, "Settings khol rahi hoon."); startActivity(Intent(Settings.ACTION_SETTINGS)) }
            t.contains("torch") && (t.contains("off") || t.contains("band")) -> setTorch(false, raw)
            t.contains("torch") -> setTorch(true, raw)
            t.contains("alarm") -> {
                val hour = Regex("(\\d{1,2})").find(t)?.groupValues?.get(1)?.toIntOrNull() ?: 7
                val i = Intent(AlarmClock.ACTION_SET_ALARM).apply {
                    putExtra(AlarmClock.EXTRA_HOUR, hour % 24)
                    putExtra(AlarmClock.EXTRA_MINUTES, 0)
                    putExtra(AlarmClock.EXTRA_MESSAGE, "AURA Alarm")
                    putExtra(AlarmClock.EXTRA_SKIP_UI, false)
                }
                reply(raw, "$hour baje ka alarm lagane ke liye clock khol rahi hoon, wahan confirm kar do.")
                startActivity(i)
            }
            t.contains("timer") -> {
                val min = Regex("(\\d+)").find(t)?.groupValues?.get(1)?.toIntOrNull() ?: 5
                val i = Intent(AlarmClock.ACTION_SET_TIMER).apply {
                    putExtra(AlarmClock.EXTRA_LENGTH, min * 60)
                    putExtra(AlarmClock.EXTRA_MESSAGE, "AURA Timer")
                    putExtra(AlarmClock.EXTRA_SKIP_UI, false)
                }
                reply(raw, "$min minute ka timer lagane ke liye clock khol rahi hoon.")
                startActivity(i)
            }
            t.contains("time") || t.contains("samay") || t.contains("baje hain") -> {
                val now = SimpleDateFormat("hh:mm a", Locale.ENGLISH).format(Date())
                reply(raw, "Abhi time hai $now.")
            }
            t.contains("date") || t.contains("tarikh") || t.contains("aaj kya") -> {
                val d = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale.ENGLISH).format(Date())
                reply(raw, "Aaj hai $d.")
            }
            t.contains("yaad rakho") || t.contains("remember") -> {
                val fact = raw.substringAfter("rakho", raw).trim().trimStart(':', ' ')
                if (fact.lowercase().contains("password") || fact.lowercase().contains("otp") || fact.lowercase().contains("pin hai")) {
                    reply(raw, "Password ya OTP main yaad nahi rakhti, ye suraksha ke liye hai.")
                } else if (fact.isNotEmpty()) {
                    val old = prefs.getString("facts", "") ?: ""
                    prefs.edit().putString("facts", (old + "\n" + fact).trim()).apply()
                    reply(raw, "Yaad kar liya: $fact")
                } else reply(raw, "Kya yaad rakhun? Poori baat bolo.")
            }
            t.contains("kya yaad") || t.contains("meri yaad") || t.contains("kya kya yaad") -> {
                val facts = prefs.getString("facts", "") ?: ""
                reply(raw, if (facts.isEmpty()) "Abhi kuch yaad nahi hai. Bolo: yaad rakho …" else "Mujhe ye yaad hai:\n$facts")
            }
            t.contains("naam kya") || t.contains("tum kaun") || t.contains("who are you") ->
                reply(raw, "Main AURA hoon, tumhari personal voice assistant.")
            t.contains("hello") || t.contains("namaste") || t.contains("hi aura") || t == "hi" ->
                reply(raw, "Namaste! Main AURA hoon. Bolo, kya karna hai?")
            t.contains("so jao") || t.contains("sleep") -> { reply(raw, "Theek hai, so rahi hoon."); setMode("SLEEP") }
            t.contains("shukriya") || t.contains("thank") -> reply(raw, "Dil se welcome! Aur kuch karna hai?")
            else -> {
                val f = Features.handle(this, raw)
                if (f != null) reply(raw, f)
                else reply(raw, "Ye command abhi samajh nahi aayi. Main ye kar sakti hoon: apps kholna, torch, alarm, timer, time, date, battery, volume, call screen, search, map, hisaab, notes, joke, aur baatein yaad rakhna.")
            }
        }
    }

    override fun onDestroy() { tts?.shutdown(); super.onDestroy() }
}
