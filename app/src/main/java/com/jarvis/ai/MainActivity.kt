button.setOnClickListenerbutton.textstatus.gravitystatus.textSizestatus.texttitle.gravitytitle.textSizetitle.textGravity.CENTERlayout.gravityLinearLayout.VERTICALlayout.orientationLocale.USjava.util.Localeandroid.widget.TextViewandroid.widget.LinearLayoutandroid.widget.Buttonandroid.view.Gravityandroid.graphics.Colorandroid.speech.tts.TextToSpeechandroid.os.Bundleandroid.app.Activitycom.jarvis.ai
package com.jarvis.ai

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity() {

    private var tts: TextToSpeech? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tts = TextToSpeech(this) {
            if (it == TextToSpeech.SUCCESS) {
                tts?.language = Locale.US
            }
        }

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(25, 25, 25, 25)
        layout.setBackgroundColor(Color.rgb(5, 12, 28))

        val title = TextView(this)
        title.text = "J.A.R.V.I.S AI"
        title.textSize = 32f
        title.setTextColor(Color.CYAN)
        title.gravity = Gravity.CENTER

        val status = TextView(this)
        status.text = "SYSTEM ONLINE"
        status.textSize = 18f
        status.setTextColor(Color.WHITE)
        status.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "START JARVIS"

        button.setOnClickListener {
            status.text = "JARVIS IS READY"
            tts?.speak(
                "Hello. JARVIS system is online.",
                TextToSpeech.QUEUE_FLUSH,
                null,
                "jarvis"
            )
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
