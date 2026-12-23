package com.filo.unlockwave

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            buildUi()
        } catch (e: Throwable) {
            val tv = TextView(this)
            tv.text = "ERRORE UI:\n" + e.javaClass.name + "\n" + e.message + "\n\n" +
                e.stackTraceToString().take(1500)
            tv.setPadding(32, 64, 32, 32)
            setContentView(ScrollView(this).apply { addView(tv) })
        }
    }

    private fun buildUi() {
        val info = TextView(this)
        info.text = "1) Concedi il permesso overlay\n2) Premi Attiva"
        info.textSize = 16f
        info.setPadding(48, 48, 48, 48)

        val perm = Button(this)
        perm.text = "Concedi permesso overlay"
        perm.setOnClickListener {
            try {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:" + packageName)
                    )
                )
            } catch (e: Throwable) {
                info.text = "ERRORE: " + e.javaClass.simpleName + "\n" + e.message
            }
        }

        val start = Button(this)
        start.text = "Attiva effetto sblocco"
        start.setOnClickListener {
            try {
                if (Build.VERSION.SDK_INT >= 33) {
                    requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 0)
                }
                startForegroundService(Intent(this, UnlockService::class.java))
                info.text = "Servizio avviato. Ora blocca e sblocca il telefono."
            } catch (e: Throwable) {
                info.text = "ERRORE: " + e.javaClass.simpleName + "\n" + e.message
            }
        }

        val stop = Button(this)
        stop.text = "Disattiva"
        stop.setOnClickListener {
            stopService(Intent(this, UnlockService::class.java))
            info.text = "Servizio fermato."
        }

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.gravity = Gravity.CENTER
        root.addView(info)
        root.addView(perm)
        root.addView(start)
        root.addView(stop)
        setContentView(root)
    }
}
