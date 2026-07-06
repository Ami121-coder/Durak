package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.d0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0237d0 implements ProtobufConverter {
    public final W a;

    /* renamed from: b, reason: collision with root package name */
    public final C0372i6 f11105b;

    public C0237d0() {
        this(new W(new C0738wn()), new C0372i6());
    }

    public C0237d0(W w2, C0372i6 c0372i6) {
        this.a = w2;
        this.f11105b = c0372i6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final T5 fromModel(C0211c0 c0211c0) {
        T5 t5 = new T5();
        t5.a = this.a.fromModel(c0211c0.a);
        String str = c0211c0.f10996b;
        if (str != null) {
            t5.f10590b = str;
        }
        t5.f10591c = this.f11105b.a(c0211c0.f10997c);
        return t5;
    }

    public final C0211c0 a(T5 t5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
