package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.k0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0416k0 {
    public final HashMap a = new HashMap();

    public final synchronized C0391j0 a(R4 r4, PublicLogger publicLogger, Ve ve) {
        C0391j0 c0391j0;
        c0391j0 = (C0391j0) this.a.get(r4.toString());
        if (c0391j0 == null) {
            C0366i0 d3 = ve.d();
            c0391j0 = new C0391j0(d3.a, d3.f11405b, new C0587ql(publicLogger, Application.s("ﰷ")));
            this.a.put(r4.toString(), c0391j0);
        }
        return c0391j0;
    }

    public final synchronized void a(C0366i0 c0366i0, Ve ve) {
        ve.a(c0366i0).b();
    }
}
