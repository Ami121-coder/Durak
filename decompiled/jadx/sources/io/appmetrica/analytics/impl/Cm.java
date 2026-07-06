package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* loaded from: classes4.dex */
public final class Cm implements ProtobufConverter {
    public final Bm a(C0662tm c0662tm) {
        return new Bm(c0662tm.a);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0662tm fromModel(Bm bm) {
        C0662tm c0662tm = new C0662tm();
        c0662tm.a = bm.a;
        return c0662tm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new Bm(((C0662tm) obj).a);
    }
}
