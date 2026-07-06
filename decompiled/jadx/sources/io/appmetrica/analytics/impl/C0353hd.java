package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* renamed from: io.appmetrica.analytics.impl.hd, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0353hd extends SafeRunnable {
    public final /* synthetic */ C0504nd a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdRevenue f11367b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f11368c;

    public C0353hd(C0504nd c0504nd, AdRevenue adRevenue, boolean z4) {
        this.a = c0504nd;
        this.f11367b = adRevenue;
        this.f11368c = z4;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        C0504nd.a(this.a).reportAdRevenue(this.f11367b, this.f11368c);
    }
}
