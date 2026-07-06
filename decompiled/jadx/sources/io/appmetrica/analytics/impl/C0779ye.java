package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.ye, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0779ye implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0637sm fromModel(C0754xe c0754xe) {
        C0637sm c0637sm = new C0637sm();
        c0637sm.a = c0754xe.a;
        c0637sm.f11953b = c0754xe.f12168b;
        return c0637sm;
    }

    public final C0754xe a(C0637sm c0637sm) {
        return new C0754xe(c0637sm.a, c0637sm.f11953b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        C0637sm c0637sm = (C0637sm) obj;
        return new C0754xe(c0637sm.a, c0637sm.f11953b);
    }
}
