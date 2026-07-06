package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.bc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0197bc implements InterfaceC0344h4 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0344h4
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0694v4 a(Context context, C0267e5 c0267e5, Q3 q32, C0570q4 c0570q4) {
        C0769y4 c0769y4;
        C0719w4 c0719w4 = new C0719w4(q32.f10485b);
        C0794z4 c0794z4 = new C0794z4();
        synchronized (c0267e5) {
            c0769y4 = (C0769y4) c0267e5.a(c0719w4, c0570q4, c0794z4, c0267e5.f11165b);
        }
        return new C0694v4(context, c0769y4, c0570q4);
    }
}
