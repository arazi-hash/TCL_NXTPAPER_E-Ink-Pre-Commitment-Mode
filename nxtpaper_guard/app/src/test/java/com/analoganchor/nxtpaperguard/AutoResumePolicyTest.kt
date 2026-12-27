package com.analoganchor.nxtpaperguard

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AutoResumePolicyTest {
    @Test fun resumesOncePerVisitWhenDesiredAndNoTrialActive() {
        val policy = AutoResumePolicy()
        assertTrue(policy.shouldAutoStart(desired = true, trialActive = false))
        assertTrue(policy.attempted)
        // Subsequent 2s polls within the same visit stay read-only STATUS.
        assertFalse(policy.shouldAutoStart(desired = true, trialActive = false))
    }

    @Test fun neverAutoStartsWhenNotDesired() {
        val policy = AutoResumePolicy()
        assertFalse(policy.shouldAutoStart(desired = false, trialActive = false))
        assertFalse(policy.attempted)
        // Once enabled later, the first eligible check still resumes.
        assertTrue(policy.shouldAutoStart(desired = true, trialActive = false))
    }

    @Test fun defersWhileSetupTrialIsActive() {
        val policy = AutoResumePolicy()
        assertFalse(policy.shouldAutoStart(desired = true, trialActive = true))
        assertFalse(policy.attempted)
        assertTrue(policy.shouldAutoStart(desired = true, trialActive = false))
    }

    @Test fun resetAllowsResumeOnNextVisitOrShizukuReconnect() {
        val policy = AutoResumePolicy()
        assertTrue(policy.shouldAutoStart(desired = true, trialActive = false))
        assertFalse(policy.shouldAutoStart(desired = true, trialActive = false))
        policy.reset()
        assertFalse(policy.attempted)
        assertTrue(policy.shouldAutoStart(desired = true, trialActive = false))
    }

    @Test fun restoredAttemptedStateSurvivesConfigurationChange() {
        val policy = AutoResumePolicy(attempted = true)
        assertTrue(policy.attempted)
        assertFalse(policy.shouldAutoStart(desired = true, trialActive = false))
    }
}
