package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* loaded from: classes4.dex */
public final class Y0 implements Runnable {
    public final /* synthetic */ AdRevenue a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10807b;

    public Y0(C0666u1 c0666u1, AdRevenue adRevenue) {
        this.f10807b = c0666u1;
        this.a = adRevenue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0666u1.a(this.f10807b).reportAdRevenue(this.a);
    }
}
