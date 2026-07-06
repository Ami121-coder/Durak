package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Yn extends B4 {

    /* renamed from: b, reason: collision with root package name */
    public final F6 f10879b;

    public Yn(C0769y4 c0769y4, F6 f6) {
        super(c0769y4);
        this.f10879b = f6;
    }

    @Override // io.appmetrica.analytics.impl.B4
    public final boolean a(Q5 q5, C0694v4 c0694v4) {
        C0545p4 c0545p4 = c0694v4.f12050b.f12210d.a;
        this.f10879b.a(c0545p4.f11817i);
        Lb m4 = C0526oa.I.m();
        if (Boolean.TRUE.equals(c0545p4.f11810b)) {
            m4.a(true);
        } else {
            if (Boolean.FALSE.equals(c0545p4.f11810b)) {
                m4.a(false);
            }
        }
        m4.a(c0545p4.f11811c);
        Boolean bool = c0545p4.f11822n;
        C0526oa.I.c().b(bool != null ? bool.booleanValue() : true);
        return false;
    }
}
