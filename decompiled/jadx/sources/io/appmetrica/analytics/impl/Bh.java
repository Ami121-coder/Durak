package io.appmetrica.analytics.impl;

import android.content.Context;

/* loaded from: classes4.dex */
public final class Bh implements InterfaceC0344h4 {
    public final Z4 a;

    public Bh(Z4 z4) {
        this.a = z4;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0344h4
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0806zg a(Context context, C0267e5 c0267e5, Q3 q32, C0570q4 c0570q4) {
        Ag ag;
        R4 r4 = new R4(q32.f10485b, q32.a);
        Bg bg = new Bg(this.a);
        synchronized (c0267e5) {
            ag = (Ag) c0267e5.a(r4, c0570q4, bg, c0267e5.a);
        }
        return new C0806zg(context, ag);
    }
}
