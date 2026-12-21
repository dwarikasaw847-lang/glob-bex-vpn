package com.globbex.vpn

import android.net.VpnService
import android.content.Intent

// Safe starter placeholder. A production implementation must establish a real,
// audited VPN tunnel to a server you operate (for example, using WireGuard).
class GlobBexVpnService : VpnService() {
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        stopSelf()
        return START_NOT_STICKY
    }
}
