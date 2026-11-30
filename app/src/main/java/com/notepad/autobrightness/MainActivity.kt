package com.notepad.autobrightness

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.util.Log

class MainActivity : Activity() {

    private var permissionScreenOpened = false
    private var actionCompleted = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()

        if (actionCompleted) return

        if (!Settings.System.canWrite(this)) {
            if (!permissionScreenOpened) {
                permissionScreenOpened = true
                val intent = Intent(
                    Settings.ACTION_MANAGE_WRITE_SETTINGS,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            } else {
                // The user returned without granting the required special access.
                finish()
            }
            return
        }

        actionCompleted = true
        applyBrightnessBehaviour()
        finish()
    }

    private fun applyBrightnessBehaviour() {
        try {
            val resolver = contentResolver
            val currentMode = Settings.System.getInt(
                resolver,
                Settings.System.SCREEN_BRIGHTNESS_MODE,
                Settings.System.SCREEN_BRIGHTNESS_MODE_MANUAL
            )

            if (currentMode != Settings.System.SCREEN_BRIGHTNESS_MODE_AUTOMATIC) {
                val enabled = Settings.System.putInt(
                    resolver,
                    Settings.System.SCREEN_BRIGHTNESS_MODE,
                    Settings.System.SCREEN_BRIGHTNESS_MODE_AUTOMATIC
                )
                Log.i(TAG, "Enabled adaptive brightness: $enabled")
            } else {
                val written = Settings.System.putInt(
                    resolver,
                    Settings.System.SCREEN_BRIGHTNESS,
                    MAX_BRIGHTNESS
                )
                Log.i(TAG, "Adaptive brightness was already enabled; wrote max brightness: $written")
            }
        } catch (exception: Exception) {
            Log.e(TAG, "Unable to update brightness settings", exception)
        }
    }

    companion object {
        private const val TAG = "AutoBrightness"
        private const val MAX_BRIGHTNESS = 255
    }
}
