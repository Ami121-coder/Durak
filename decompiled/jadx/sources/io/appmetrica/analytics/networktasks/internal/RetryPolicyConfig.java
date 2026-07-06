package io.appmetrica.analytics.networktasks.internal;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public class RetryPolicyConfig {
    public final int exponentialMultiplier;
    public final int maxIntervalSeconds;

    public RetryPolicyConfig(int i4, int i5) {
        this.maxIntervalSeconds = i4;
        this.exponentialMultiplier = i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RetryPolicyConfig retryPolicyConfig = (RetryPolicyConfig) obj;
        return this.maxIntervalSeconds == retryPolicyConfig.maxIntervalSeconds && this.exponentialMultiplier == retryPolicyConfig.exponentialMultiplier;
    }

    public int hashCode() {
        return (this.maxIntervalSeconds * 31) + this.exponentialMultiplier;
    }

    public String toString() {
        return Application.s("＇") + this.maxIntervalSeconds + Application.s("（") + this.exponentialMultiplier + '}';
    }
}
