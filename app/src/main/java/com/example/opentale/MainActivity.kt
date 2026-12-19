package com.example.opentale

import android.os.Bundle
import android.widget.TextView
import android.app.Activity

class MainActivity : Activity() 
tv.textSize = 24f {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this)
        tv.text = "OpenTale v2"
        setContentView(tv)
    }
}
