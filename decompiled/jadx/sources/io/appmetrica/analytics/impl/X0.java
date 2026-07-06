package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* loaded from: classes4.dex */
public final class X0 implements Runnable {
    public final /* synthetic */ Revenue a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10777b;

    public X0(C0666u1 c0666u1, Revenue revenue) {
        this.f10777b = c0666u1;
        this.a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f10777b).reportRevenue(this.a);
    }
}
