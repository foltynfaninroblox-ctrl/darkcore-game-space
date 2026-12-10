package com.darkcore.gamespace

import android.app.Service
import android.content.Intent
import android.os.IBinder

/**
 * Prepared service stub for a future in-game companion overlay.
 * This revision intentionally does not create a floating button or window.
 */
class OverlayService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null
}
