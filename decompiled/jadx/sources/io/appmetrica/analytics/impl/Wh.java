package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* loaded from: classes4.dex */
public final class Wh implements Runnable {
    public final /* synthetic */ AdRevenue a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f10771b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10772c;

    public Wh(C0306fi c0306fi, AdRevenue adRevenue, boolean z4) {
        this.f10772c = c0306fi;
        this.a = adRevenue;
        this.f10771b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10772c;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportAdRevenue(this.a, this.f10771b);
    }
}
