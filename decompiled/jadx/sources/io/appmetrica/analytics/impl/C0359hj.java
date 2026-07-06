package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.hj, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0359hj implements InterfaceC0344h4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0344h4
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0333gj a(Context context, C0267e5 c0267e5, Q3 q32, C0570q4 c0570q4) {
        Ag ag;
        C0528oc c0528oc = new C0528oc(q32.f10485b, q32.a);
        synchronized (c0267e5) {
            ag = (Ag) c0267e5.a.get(c0528oc.toString());
        }
        return new C0333gj(ag);
    }
}
