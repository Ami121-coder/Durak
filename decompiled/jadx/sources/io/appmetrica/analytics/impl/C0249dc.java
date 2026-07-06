package io.appmetrica.analytics.impl;

import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.dc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0249dc {
    public final Pg a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0624s9 f11130b;

    /* renamed from: c, reason: collision with root package name */
    public final C0545p4 f11131c;

    /* renamed from: d, reason: collision with root package name */
    public final Ve f11132d;

    /* renamed from: e, reason: collision with root package name */
    public final O4 f11133e;

    /* renamed from: f, reason: collision with root package name */
    public final C0727wc f11134f = new C0727wc();

    /* renamed from: g, reason: collision with root package name */
    public final z6.f f11135g = kotlin.d.b(new C0223cc(this));

    public C0249dc(M6 m6, Pg pg, InterfaceC0624s9 interfaceC0624s9, C0545p4 c0545p4, Ve ve) {
        this.a = pg;
        this.f11130b = interfaceC0624s9;
        this.f11131c = c0545p4;
        this.f11132d = ve;
        this.f11133e = new O4(m6, pg);
    }

    public final List<G8> a() {
        return this.f11133e.a();
    }

    public final List<G8> b() {
        return a7.r.r0(a7.r.e(this.f11133e.f10426c), a7.r.e((G8) this.f11135g.getValue()));
    }
}
