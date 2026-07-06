package io.appmetrica.analytics.impl;

import android.os.Bundle;
import com.google.android.play.core.common.Application;

/* renamed from: io.appmetrica.analytics.impl.ha, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0350ha extends B4 {
    public C0350ha(C0769y4 c0769y4) {
        super(c0769y4);
    }

    @Override // io.appmetrica.analytics.impl.B4
    public final boolean a(Q5 q5, C0694v4 c0694v4) {
        Bundle bundle = q5.f10500m;
        Ya ya = bundle != null ? (Ya) bundle.getParcelable(Application.s("﮼")) : null;
        if (ya != null) {
            if (ya.f10851d) {
                C0545p4 c0545p4 = c0694v4.f12050b.f12210d.a;
                Boolean bool = c0545p4.f11822n;
                Boolean bool2 = c0545p4.f11817i;
                C0526oa.I.c().c(bool != null ? bool.booleanValue() : true);
                C0526oa.I.h().b(bool2);
            }
        }
        this.a.a(ya);
        return false;
    }
}
