package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* loaded from: classes4.dex */
public final class Gm implements ProtobufConverter {
    public final Fm a(C0687um c0687um) {
        return new Fm(c0687um.a);
    }

    public final C0687um a(Fm fm) {
        C0687um c0687um = new C0687um();
        c0687um.a = fm.a;
        return c0687um;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        C0687um c0687um = new C0687um();
        c0687um.a = ((Fm) obj).a;
        return c0687um;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new Fm(((C0687um) obj).a);
    }
}
