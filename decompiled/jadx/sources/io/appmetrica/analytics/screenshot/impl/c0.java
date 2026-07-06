package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* loaded from: classes4.dex */
public final class c0 implements Converter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final P fromModel(a0 a0Var) {
        P p4 = new P();
        p4.a = a0Var.a;
        p4.f12447b = a0Var.f12462b;
        return p4;
    }

    public final a0 a(P p4) {
        return new a0(p4.a, p4.f12447b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        P p4 = (P) obj;
        return new a0(p4.a, p4.f12447b);
    }
}
