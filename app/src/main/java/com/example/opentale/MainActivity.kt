package com.example.opentale

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val phoneInput = EditText(this).apply {
            hint = "ফোন নম্বর লিখুন"
        }

        val smsBtn = Button(this).apply {
            text = "SMS পাঠান"
            setOnClickListener {
                val num = phoneInput.text.toString().trim()
                val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$num"))
                intent.putExtra("sms_body", "হ্যালো!")
                startActivity(intent)
            }
        }

        val audioCallBtn = Button(this).apply {
            text = "Audio Call"
            setOnClickListener {
                val num = phoneInput.text.toString().trim()
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$num"))
                startActivity(intent)
            }
        }

        val videoCallBtn = Button(this).apply {
            text = "Video Call (Room)"
            setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://meet.jit.si/OpenTaleRoom1"))
                startActivity(intent)
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(40, 40, 40, 40)
            addView(phoneInput)
            addView(smsBtn)
            addView(audioCallBtn)
            addView(videoCallBtn)
        }

        setContentView(layout)
    }
}
