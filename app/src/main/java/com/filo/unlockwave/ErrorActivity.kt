package com.filo.unlockwave

import android.app.Activity
import android.os.Bundle
import android.widget.ScrollView
import android.widget.TextView

class ErrorActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this)
        tv.text = "CRASH:\n\n" + (intent.getStringExtra("err") ?: "nessun dettaglio")
        tv.setTextIsSelectable(true)
        tv.setPadding(32, 80, 32, 32)
        setContentView(ScrollView(this).apply { addView(tv) })
    }
}
