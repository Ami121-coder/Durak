package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* loaded from: classes4.dex */
public final class D9 implements ProtobufConverter {
    public final C9 a(C0563pm c0563pm) {
        return new C9(c0563pm.a);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0563pm fromModel(C9 c9) {
        C0563pm c0563pm = new C0563pm();
        if (c9 != null) {
            c0563pm.a = c9.a;
        }
        return c0563pm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new C9(((C0563pm) obj).a);
    }
}
