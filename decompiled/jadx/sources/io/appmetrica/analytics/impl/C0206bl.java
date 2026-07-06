package io.appmetrica.analytics.impl;

import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.bl, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0206bl implements InterfaceC0219c8 {
    public final Xi a;

    /* renamed from: b, reason: collision with root package name */
    public final Ff f10991b;

    public C0206bl() {
        this(new Xi(), new Ff());
    }

    public C0206bl(Xi xi, Ff ff) {
        this.a = xi;
        this.f10991b = ff;
    }

    public final C0180al a(List<Ci> list) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<Ci> fromModel(C0180al c0180al) {
        C0698v8 c0698v8 = new C0698v8();
        c0698v8.a = 2;
        c0698v8.f12065c = new C0623s8();
        Ci fromModel = this.a.fromModel(c0180al.f10939b);
        c0698v8.f12065c.f11948b = (C0598r8) fromModel.a;
        Ci fromModel2 = this.f10991b.fromModel(c0180al.a);
        c0698v8.f12065c.a = (C0524o8) fromModel2.a;
        return Collections.singletonList(new Ci(c0698v8, new C0188b3(C0188b3.b(fromModel, fromModel2))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
