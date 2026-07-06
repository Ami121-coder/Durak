package io.appmetrica.analytics.impl;

import android.location.Location;

/* loaded from: classes4.dex */
public final class Q0 implements Runnable {
    public final /* synthetic */ Location a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0666u1 f10482b;

    public Q0(C0666u1 c0666u1, Location location) {
        this.f10482b = c0666u1;
        this.a = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0790z0 c0790z0 = this.f10482b.a;
        Location location = this.a;
        c0790z0.getClass();
        C0765y0.c().a(location);
    }
}
