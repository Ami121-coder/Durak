package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* loaded from: classes4.dex */
public final class Gj implements Ra {
    public final /* synthetic */ AdRevenue a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f10163b;

    public Gj(AdRevenue adRevenue, boolean z4) {
        this.a = adRevenue;
        this.f10163b = z4;
    }

    @Override // io.appmetrica.analytics.impl.Ra
    public final void a(Sa sa) {
        sa.reportAdRevenue(this.a, this.f10163b);
    }
}
