package io.appmetrica.analytics.impl;

import java.util.List;

/* loaded from: classes4.dex */
public final class O4 {
    public final C0770y5 a;

    /* renamed from: b, reason: collision with root package name */
    public final Fc f10425b;

    /* renamed from: c, reason: collision with root package name */
    public final Fc f10426c;

    public O4(M6 m6, Pg pg) {
        C0654te c0654te = new C0654te(m6);
        this.a = new C0770y5(m6);
        this.f10425b = new Fc(c0654te, new N4(pg));
        this.f10426c = new Fc(c0654te, M4.a);
    }

    public final List<G8> a() {
        return a7.r.m(new G8[]{this.a, this.f10425b});
    }

    public final List<G8> b() {
        return a7.r.e(this.f10426c);
    }
}
