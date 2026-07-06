package io.appmetrica.analytics.coreutils.internal.services.frequency;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* loaded from: classes4.dex */
public final class EventFrequencyOverWindowLimitDetector {
    private long a;

    /* renamed from: b, reason: collision with root package name */
    private int f9789b;

    /* renamed from: c, reason: collision with root package name */
    private final EventFrequencyStorage f9790c;

    /* renamed from: d, reason: collision with root package name */
    private final SystemTimeProvider f9791d = new SystemTimeProvider();

    public EventFrequencyOverWindowLimitDetector(long j2, int i4, EventFrequencyStorage eventFrequencyStorage) {
        this.a = j2;
        this.f9789b = i4;
        this.f9790c = eventFrequencyStorage;
    }

    public final boolean detect(String str) {
        long longValue;
        long uptimeMillis = this.f9791d.uptimeMillis();
        EventFrequencyStorage eventFrequencyStorage = this.f9790c;
        Long windowStart = eventFrequencyStorage.getWindowStart(str);
        if (windowStart == null) {
            eventFrequencyStorage.putWindowStart(str, uptimeMillis);
            longValue = uptimeMillis;
        } else {
            longValue = windowStart.longValue();
        }
        long j2 = uptimeMillis - longValue;
        if (j2 < 0 || j2 > this.a) {
            this.f9790c.putWindowStart(str, uptimeMillis);
            this.f9790c.putWindowOccurrencesCount(str, 1);
            return false;
        }
        Integer windowOccurrencesCount = this.f9790c.getWindowOccurrencesCount(str);
        int intValue = (windowOccurrencesCount != null ? windowOccurrencesCount.intValue() : 0) + 1;
        this.f9790c.putWindowOccurrencesCount(str, intValue);
        return intValue > this.f9789b;
    }

    public final synchronized void updateParameters(long j2, int i4) {
        this.a = j2;
        this.f9789b = i4;
    }
}
