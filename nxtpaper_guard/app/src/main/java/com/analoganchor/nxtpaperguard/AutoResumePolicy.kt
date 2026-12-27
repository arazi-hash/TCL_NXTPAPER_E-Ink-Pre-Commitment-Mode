package com.analoganchor.nxtpaperguard

/**
 * Decides whether a foreground visit or Shizuku reconnect should automatically
 * resume an enabled guard. Runs at most once per visit/reconnect so persistent
 * configuration or firmware failures never trigger a retry loop.
 */
internal class AutoResumePolicy(attempted: Boolean = false) {
    var attempted: Boolean = attempted
        private set

    fun shouldAutoStart(desired: Boolean, trialActive: Boolean): Boolean {
        if (!desired || trialActive || attempted) return false
        attempted = true
        return true
    }

    fun reset() {
        attempted = false
    }
}
