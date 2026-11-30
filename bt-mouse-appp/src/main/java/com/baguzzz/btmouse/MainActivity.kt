package com.baguzzz.btmouse

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.txt_status)

        // Panggil fungsi Rust via NativeBridge
        val resultFromRust = NativeBridge.processMouseInput("MOVE_X_10_Y_20")
        
        // Tampilkan hasil pemrosesan Rust di UI Android
        textView.text = resultFromRust
    }
}
