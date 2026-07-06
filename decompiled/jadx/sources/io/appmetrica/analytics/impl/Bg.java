package io.appmetrica.analytics.impl;

import android.content.Context;

/* loaded from: classes4.dex */
public final class Bg implements P7 {
    public final Z4 a;

    public Bg(Z4 z4) {
        this.a = z4;
    }

    public final Z4 a() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.impl.P7
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Ag a(Context context, R4 r4, C0570q4 c0570q4) {
        return new Ag(context, r4, c0570q4, this.a, new S4(), Gl.a());
    }
}
