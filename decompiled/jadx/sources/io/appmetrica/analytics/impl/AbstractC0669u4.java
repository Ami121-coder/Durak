package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.u4, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0669u4 extends Ad {

    /* renamed from: f, reason: collision with root package name */
    public final Object f12027f;

    public AbstractC0669u4(int i4, String str, Object obj, ro roVar, K2 k22) {
        super(i4, str, roVar, k22);
        this.f12027f = obj;
    }

    @Override // io.appmetrica.analytics.impl.Ad, io.appmetrica.analytics.impl.Cdo
    public final void a(C0235co c0235co) {
        if (f()) {
            K2 k22 = this.f9930d;
            int i4 = this.f9928b;
            C0286eo a = k22.a(c0235co, (C0286eo) ((HashMap) c0235co.a.get(i4)).get(this.a), this);
            if (a != null) {
                a(a);
            }
        }
    }

    public abstract void a(C0286eo c0286eo);

    public final Object g() {
        return this.f12027f;
    }
}
