package com.example.opentale

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val bgDarkGreen = Color.parseColor("#0B1A12")
        val cardGreen = Color.parseColor("#132A1E")
        val accentMint = Color.parseColor("#7CF29C")
        val textWhite = Color.parseColor("#EAF7EE")
        val hintGreen = Color.parseColor("#8FA898")

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setBackgroundColor(bgDarkGreen)
            setPadding(40, 60, 40, 40)
        }

        val title = TextView(this).apply {
            text = "OpenTale"
            textSize = 26f
            setTextColor(textWhite)
        }

        val statusText = TextView(this).apply {
            text = "Tab: Chat & Calls"
            setTextColor(accentMint)
            setPadding(0, 16, 0, 24)
        }

        val tabBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 28)
        }

        fun makeTab(label: String) = Button(this).apply {
            text = label
            setBackgroundColor(cardGreen)
            setTextColor(textWhite)
            setOnClickListener { statusText.text = "Tab: $label" }
        }

        tabBar.addView(makeTab("Feed"))
        tabBar.addView(makeTab("Chat"))
        tabBar.addView(makeTab("Account"))

        val phoneInput = EditText(this).apply {
            hint = "ফোন নম্বর লিখুন"
            inputType = InputType.TYPE_CLASS_PHONE
            setHintTextColor(hintGreen)
            setTextColor(textWhite)
            setBackgroundColor(cardGreen)
            setPadding(30, 24, 30, 24)
        }

        val smsBtn = Button(this).apply {
            text = "SMS পাঠান"
            setBackgroundColor(accentMint)
            setTextColor(Color.parseColor("#062111"))
            setOnClickListener {
                val num = phoneInput.text.toString().trim()
                val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$num"))
                intent.putExtra("sms_body", "হ্যালো!")
                startActivity(intent)
            }
        }

        val audioCallBtn = Button(this).apply {
            text = "Audio Call"
            setBackgroundColor(cardGreen)
            setTextColor(textWhite)
            setOnClickListener {
                val num = phoneInput.text.toString().trim()
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$num"))
                startActivity(intent)
            }
        }

        val videoCallBtn = Button(this).apply {
            text = "Video Call (Room)"
            setBackgroundColor(cardGreen)
            setTextColor(accentMint)
            setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://meet.jit.si/OpenTaleRoom1"))
                startActivity(intent)
            }
        }

        val loginNoteBtn = Button(this).apply {
            text = "Sign In / Account (Step 2)"
            setBackgroundColor(bgDarkGreen)
            setTextColor(hintGreen)
            setOnClickListener {
                Toast.makeText(this@MainActivity, "Firebase Auth ধাপ ২-এ যুক্ত হবে", Toast.LENGTH_SHORT).show()
            }
        }

        fun spacer() = TextView(this).apply { height = 20 }

        root.addView(title)
        root.addView(statusText)
        root.addView(tabBar)
        root.addView(phoneInput)
        root.addView(spacer())
        root.addView(smsBtn)
        root.addView(spacer())
        root.addView(audioCallBtn)
        root.addView(spacer())
        root.addView(videoCallBtn)
        root.addView(spacer())
        root.addView(loginNoteBtn)

        setContentView(root)
    }
}
