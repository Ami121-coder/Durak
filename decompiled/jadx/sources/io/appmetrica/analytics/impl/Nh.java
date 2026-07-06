package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* loaded from: classes4.dex */
public final class Nh implements Runnable {
    public final /* synthetic */ Revenue a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10406b;

    public Nh(C0306fi c0306fi, Revenue revenue) {
        this.f10406b = c0306fi;
        this.a = revenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10406b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportRevenue(this.a);
    }
}
