package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* loaded from: classes4.dex */
public final class Oh implements Runnable {
    public final /* synthetic */ AdRevenue a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0306fi f10456b;

    public Oh(C0306fi c0306fi, AdRevenue adRevenue) {
        this.f10456b = c0306fi;
        this.a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0306fi c0306fi = this.f10456b;
        C0306fi.a(c0306fi.a, c0306fi.f11299d, c0306fi.f11300e).reportAdRevenue(this.a);
    }
}
