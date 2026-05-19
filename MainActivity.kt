package com.example.ev_radar

import android.os.*
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val text = TextView(this).apply {
            text = "Radar EV activo"
            textSize = 20f
        }
        setContentView(text)
        simulate()
    }

    private fun simulate() {
        Handler(Looper.getMainLooper()).postDelayed(object : Runnable {
            override fun run() {
                val distance = (0..20).random()
                if (distance <= 10) vibrate()
                Handler(Looper.getMainLooper()).postDelayed(this, 1000)
            }
        }, 1000)
    }

    private fun vibrate() {
        val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
        vibrator.vibrate(VibrationEffect.createOneShot(300, 255))
    }
}
