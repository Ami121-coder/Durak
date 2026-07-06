package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* renamed from: io.appmetrica.analytics.impl.lk, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0461lk {
    public final SystemTimeProvider a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11634b;

    public C0461lk() {
        SystemTimeProvider systemTimeProvider = new SystemTimeProvider();
        this.a = systemTimeProvider;
        this.f11634b = systemTimeProvider.currentTimeMillis();
    }
}
