package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.ec, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0274ec implements InterfaceC0624s9 {
    public final C0446l5 a;

    public C0274ec(InterfaceC0724w9 interfaceC0724w9, M6 m6, Pg pg, C0545p4 c0545p4, R4 r4, Ve ve) {
        C0249dc c0249dc = new C0249dc(m6, pg, this, c0545p4, ve);
        this.a = new C0446l5(interfaceC0724w9, c0249dc.a(), c0249dc.b(), r4);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0624s9
    public final InterfaceC0599r9 a() {
        return this.a;
    }

    public final C0446l5 b() {
        return this.a;
    }
}
