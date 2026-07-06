package io.appmetrica.analytics.impl;

import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.e0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0262e0 implements Bn {
    public final /* synthetic */ C0288f0 a;

    public C0262e0(C0288f0 c0288f0) {
        this.a = c0288f0;
    }

    @Override // io.appmetrica.analytics.impl.Bn
    public final Thread a() {
        return this.a.f11249b;
    }

    @Override // io.appmetrica.analytics.impl.Bn
    public final StackTraceElement[] b() {
        C0288f0 c0288f0 = this.a;
        return (StackTraceElement[]) c0288f0.a.get(c0288f0.f11249b);
    }

    @Override // io.appmetrica.analytics.impl.Bn
    public final Map<Thread, StackTraceElement[]> c() {
        return this.a.a;
    }
}
