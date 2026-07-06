package io.appmetrica.analytics.networktasks.internal;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;

/* loaded from: classes4.dex */
public class ExponentialBackoffDataHolder {
    private final TimePassedChecker a;

    /* renamed from: b, reason: collision with root package name */
    private final TimeProvider f12368b;

    /* renamed from: c, reason: collision with root package name */
    private final HostRetryInfoProvider f12369c;

    /* renamed from: d, reason: collision with root package name */
    private long f12370d;

    /* renamed from: e, reason: collision with root package name */
    private int f12371e;

    /* renamed from: f, reason: collision with root package name */
    private final String f12372f;

    ExponentialBackoffDataHolder(HostRetryInfoProvider hostRetryInfoProvider, SystemTimeProvider systemTimeProvider, TimePassedChecker timePassedChecker, String str) {
        this.f12369c = hostRetryInfoProvider;
        this.f12368b = systemTimeProvider;
        this.a = timePassedChecker;
        this.f12370d = hostRetryInfoProvider.getLastAttemptTimeSeconds();
        this.f12371e = hostRetryInfoProvider.getNextSendAttemptNumber();
        this.f12372f = String.format(Application.s("\ufefe"), str);
    }

    public ExponentialBackoffDataHolder(HostRetryInfoProvider hostRetryInfoProvider, String str) {
        this(hostRetryInfoProvider, new SystemTimeProvider(), new TimePassedChecker(), str);
    }

    public void reset() {
        this.f12371e = 1;
        this.f12370d = 0L;
        this.f12369c.saveNextSendAttemptNumber(1);
        this.f12369c.saveLastAttemptTimeSeconds(this.f12370d);
    }

    public void updateLastAttemptInfo() {
        long currentTimeSeconds = this.f12368b.currentTimeSeconds();
        this.f12370d = currentTimeSeconds;
        this.f12371e++;
        this.f12369c.saveLastAttemptTimeSeconds(currentTimeSeconds);
        this.f12369c.saveNextSendAttemptNumber(this.f12371e);
    }

    public boolean wasLastAttemptLongAgoEnough(RetryPolicyConfig retryPolicyConfig) {
        if (retryPolicyConfig != null) {
            long j2 = this.f12370d;
            if (j2 != 0) {
                TimePassedChecker timePassedChecker = this.a;
                int i4 = ((1 << (this.f12371e - 1)) - 1) * retryPolicyConfig.exponentialMultiplier;
                int i5 = retryPolicyConfig.maxIntervalSeconds;
                if (i4 > i5) {
                    i4 = i5;
                }
                return timePassedChecker.didTimePassSeconds(j2, i4, this.f12372f);
            }
        }
        return true;
    }
}
