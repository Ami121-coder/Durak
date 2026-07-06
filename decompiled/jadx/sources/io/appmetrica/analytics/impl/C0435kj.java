package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.kj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0435kj implements InterfaceC0344h4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0344h4
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0333gj a(Context context, C0267e5 c0267e5, Q3 q32, C0570q4 c0570q4) {
        Ag ag;
        R4 r4 = new R4(q32.f10485b, q32.a);
        synchronized (c0267e5) {
            ag = (Ag) c0267e5.a.get(r4.toString());
        }
        return new C0333gj(ag);
    }
}
