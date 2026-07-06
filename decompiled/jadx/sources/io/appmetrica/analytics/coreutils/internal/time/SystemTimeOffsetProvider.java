package io.appmetrica.analytics.coreutils.internal.time;

import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class SystemTimeOffsetProvider {
    private final SystemTimeProvider a;

    public SystemTimeOffsetProvider() {
        this(new SystemTimeProvider());
    }

    public SystemTimeOffsetProvider(SystemTimeProvider systemTimeProvider) {
        this.a = systemTimeProvider;
    }

    public final long elapsedRealtimeOffset(long j2, TimeUnit timeUnit) {
        return this.a.elapsedRealtime() - timeUnit.toMillis(j2);
    }

    public final long elapsedRealtimeOffsetInSeconds(long j2, TimeUnit timeUnit) {
        return TimeUnit.MILLISECONDS.toSeconds(elapsedRealtimeOffset(j2, timeUnit));
    }

    public final long offsetInSecondsIfNotZero(long j2, TimeUnit timeUnit) {
        if (j2 == 0) {
            return 0L;
        }
        return this.a.currentTimeSeconds() - timeUnit.toSeconds(j2);
    }

    public final long systemNanoTimeOffsetInNanos(long j2, TimeUnit timeUnit) {
        return this.a.systemNanoTime() - timeUnit.toNanos(j2);
    }

    public final long systemNanoTimeOffsetInSeconds(long j2, TimeUnit timeUnit) {
        return TimeUnit.NANOSECONDS.toSeconds(systemNanoTimeOffsetInNanos(j2, timeUnit));
    }
}
