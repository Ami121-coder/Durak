package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* renamed from: io.appmetrica.analytics.impl.nc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0503nc extends AbstractC0287f {
    public C0503nc(Context context, Ag ag) {
        super(context, ag);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0287f
    public final void b(Q5 q5, C0570q4 c0570q4) {
        boolean booleanValue = ((Boolean) WrapUtils.getOrDefault(c0570q4.f11856b.f11810b, Boolean.FALSE)).booleanValue();
        Lb m4 = C0526oa.I.m();
        m4.a(booleanValue);
        m4.a(c0570q4.f11856b.f11811c);
        Boolean bool = c0570q4.f11856b.f11822n;
        if (bool != null) {
            C0526oa.I.c().b(bool.booleanValue());
        }
        this.f11248b.a(q5, c0570q4);
    }
}
