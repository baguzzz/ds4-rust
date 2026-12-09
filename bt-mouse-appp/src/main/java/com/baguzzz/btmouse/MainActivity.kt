package com.baguzzz.btmouse

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btHidManager: BluetoothHidManager
    private lateinit var statusTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        checkPermissions()

        val rootLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        statusTextView = TextView(this).apply {
            text = "Status: " + NativeBridge.processMouseInput("App Ready")
            textSize = 16f
        }
        rootLayout.addView(statusTextView)

        val touchpad = TouchpadView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                800
            )
            setBackgroundColor(0xFFE0E0E0.toInt())
        }
        rootLayout.addView(touchpad)

        touchpad.onMoveListener = { hidReport ->
            btHidManager.sendReport(hidReport)
        }

        setContentView(rootLayout)

        btHidManager = BluetoothHidManager(this)
        btHidManager.registerHidDevice { device ->
            runOnUiThread {
                statusTextView.text = "Terhubung ke PC: ${device.name ?: device.address}"
                Toast.makeText(this, "Bluetooth Mouse Siap!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun checkPermissions() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val permissions = arrayOf(
                Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.BLUETOOTH_SCAN,
                Manifest.permission.BLUETOOTH_ADVERTISE
            )
            if (permissions.any { ActivityCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED }) {
                ActivityCompat.requestPermissions(this, permissions, 100)
            }
        }
    }
}
