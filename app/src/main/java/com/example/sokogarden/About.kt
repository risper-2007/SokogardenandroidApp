package com.example.sokogarden

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class About : AppCompatActivity() {

//    declare a variable that will hold the text to speech object

    lateinit var tts : TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_about)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        find the textview and button by use of ids

        val textview = findViewById<TextView>(R.id.abouttxt)
        val speakButton = findViewById<Button>(R.id.btnListen)

        tts = TextToSpeech(this){
            if(it== TextToSpeech.SUCCESS)
                tts.language = Locale.US
            tts.setPitch(0.8f)  // deeper voice (more male-like)


        }


        val tts = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) {

                for (voice in tts.voices) {
                    if (voice.name.lowercase().contains("male")) {
                        tts.voice = voice
                        break
                    }
                }
            }
        }

        speakButton.setOnClickListener {
            val text = textview.text.toString()
            tts.speak(text, TextToSpeech.QUEUE_FLUSH,null,null)

        }
    }

    override fun onDestroy() {
        tts.stop()
        tts.shutdown()
        super.onDestroy()
    }
}