package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ValidationException;

/* loaded from: classes4.dex */
public class Dn implements ro {
    public final ro a;

    public Dn(ro roVar) {
        this.a = roVar;
    }

    @Override // io.appmetrica.analytics.impl.ro
    public final po a(Object obj) {
        po a = this.a.a(obj);
        if (a.a) {
            return a;
        }
        throw new ValidationException(a.f11844b);
    }

    public final ro a() {
        return this.a;
    }
}
