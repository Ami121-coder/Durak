package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.fl, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0309fl implements InterfaceC0219c8 {
    public final Xi a;

    public C0309fl() {
        this(new Xi());
    }

    public C0309fl(Xi xi) {
        this.a = xi;
    }

    public final C0283el a(List<Ci> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Ci> fromModel(C0283el c0283el) {
        C0698v8 c0698v8 = new C0698v8();
        c0698v8.a = 1;
        c0698v8.f12064b = new C0673u8();
        Ci fromModel = this.a.fromModel(c0283el.a);
        c0698v8.f12064b.a = (C0598r8) fromModel.a;
        C0188b3 c0188b3 = new C0188b3(C0188b3.b(fromModel));
        fromModel.f10046b.getBytesTruncated();
        return Collections.singletonList(new Ci(c0698v8, c0188b3));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
