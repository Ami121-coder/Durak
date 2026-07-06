package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* loaded from: classes4.dex */
public final class Hb implements InterfaceC0418k2 {
    public final C0495n4 a;

    public Hb(C0495n4 c0495n4) {
        this.a = c0495n4;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0418k2
    public final C0286eo a(C0235co c0235co, C0286eo c0286eo) {
        int i4 = c0235co.f11098b;
        int i5 = this.a.a;
        if (i4 == i5) {
            if (((C0286eo) ((HashMap) c0235co.a.get(c0286eo.f11243b)).get(new String(c0286eo.a))) != null) {
                ((HashMap) c0235co.a.get(c0286eo.f11243b)).put(new String(c0286eo.a), c0286eo);
            }
        } else if (i4 < i5) {
            ((HashMap) c0235co.a.get(c0286eo.f11243b)).put(new String(c0286eo.a), c0286eo);
            c0235co.f11098b++;
        }
        return c0286eo;
    }
}
