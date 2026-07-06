package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.g3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0317g3 implements ProtobufConverter {
    public final C0265e3 a(C0513nm c0513nm) {
        return new C0265e3(c0513nm.a);
    }

    public final C0513nm a(C0265e3 c0265e3) {
        C0513nm c0513nm = new C0513nm();
        c0513nm.a = c0265e3.a;
        return c0513nm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        C0513nm c0513nm = new C0513nm();
        c0513nm.a = ((C0265e3) obj).a;
        return c0513nm;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new C0265e3(((C0513nm) obj).a);
    }
}
