package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* loaded from: classes4.dex */
public final class Y implements Converter {
    public final C0722w7 a;

    /* renamed from: b, reason: collision with root package name */
    public final C0650ta f10806b;

    public Y() {
        this(new C0722w7(), new C0650ta(20));
    }

    public Y(C0722w7 c0722w7, C0650ta c0650ta) {
        this.a = c0722w7;
        this.f10806b = c0650ta;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ci fromModel(Z z4) {
        C0245d8 c0245d8 = new C0245d8();
        c0245d8.f11127b = this.a.fromModel(z4.a);
        Ln a = this.f10806b.a(z4.f10880b);
        c0245d8.a = StringUtils.getUTF8Bytes((String) a.a);
        return new Ci(c0245d8, new C0188b3(C0188b3.b(a)));
    }

    public final Z a(Ci ci) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
