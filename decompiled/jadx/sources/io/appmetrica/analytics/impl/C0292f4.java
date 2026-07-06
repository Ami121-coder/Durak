package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* renamed from: io.appmetrica.analytics.impl.f4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0292f4 {
    public final SystemTimeProvider a;

    public C0292f4() {
        this(new SystemTimeProvider());
    }

    public C0292f4(SystemTimeProvider systemTimeProvider) {
        this.a = systemTimeProvider;
    }

    public final void a() {
        this.a.elapsedRealtime();
    }
}
