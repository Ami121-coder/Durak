package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.og, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C0532og {
    public final Oa a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0407jg f11789b;

    /* renamed from: c, reason: collision with root package name */
    public final Ma f11790c;

    public C0532og(Oa oa, InterfaceC0407jg interfaceC0407jg, Ma ma) {
        this.a = oa;
        this.f11789b = interfaceC0407jg;
        this.f11790c = ma;
    }

    public final Oa a() {
        return this.a;
    }

    public final void a(C0482mg c0482mg) {
        if (this.a.a(c0482mg)) {
            this.f11789b.a(c0482mg);
            this.f11790c.a();
        }
    }

    public final InterfaceC0407jg b() {
        return this.f11789b;
    }

    public final Ma c() {
        return this.f11790c;
    }
}
