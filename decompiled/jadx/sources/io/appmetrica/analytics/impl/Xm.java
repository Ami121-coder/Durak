package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class Xm extends AbstractC0669u4 {

    /* renamed from: g, reason: collision with root package name */
    public final Kn f10805g;

    public Xm(String str, String str2, Kn kn, ro roVar, K2 k22) {
        super(0, str, str2, roVar, k22);
        this.f10805g = kn;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0669u4
    public final void a(C0286eo c0286eo) {
        String str = (String) this.f10805g.a((String) this.f12027f);
        c0286eo.f11245d.a = str == null ? new byte[0] : str.getBytes();
    }

    public final Kn h() {
        return this.f10805g;
    }
}
