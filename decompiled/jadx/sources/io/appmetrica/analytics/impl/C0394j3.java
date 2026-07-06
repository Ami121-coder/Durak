package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.j3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0394j3 implements InterfaceC0219c8 {
    public final C0419k3 a;

    public C0394j3() {
        this(new C0419k3());
    }

    public C0394j3(C0419k3 c0419k3) {
        this.a = c0419k3;
    }

    public final C0369i3 a(List<Ci> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Ci> fromModel(C0369i3 c0369i3) {
        C0698v8 c0698v8 = new C0698v8();
        c0698v8.f12067e = new C0270e8();
        Ci fromModel = this.a.fromModel(c0369i3.f11410b);
        c0698v8.f12067e.a = (C0296f8) fromModel.a;
        c0698v8.a = c0369i3.a;
        return Collections.singletonList(new Ci(c0698v8, new C0188b3(C0188b3.b(fromModel))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
