package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* renamed from: io.appmetrica.analytics.impl.k3, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0419k3 implements Converter {
    public final Ff a;

    /* renamed from: b, reason: collision with root package name */
    public final C0722w7 f11537b;

    /* renamed from: c, reason: collision with root package name */
    public final C0730wf f11538c;

    /* renamed from: d, reason: collision with root package name */
    public final C0304fg f11539d;

    public C0419k3() {
        this(new Ff(), new C0722w7(), new C0730wf(), new C0304fg());
    }

    public C0419k3(Ff ff, C0722w7 c0722w7, C0730wf c0730wf, C0304fg c0304fg) {
        this.a = ff;
        this.f11537b = c0722w7;
        this.f11538c = c0730wf;
        this.f11539d = c0304fg;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ci fromModel(C0444l3 c0444l3) {
        Ci ci;
        C0296f8 c0296f8 = new C0296f8();
        Ci fromModel = this.a.fromModel(c0444l3.a);
        c0296f8.a = (C0524o8) fromModel.a;
        c0296f8.f11261c = this.f11537b.fromModel(c0444l3.f11591b);
        Ci fromModel2 = this.f11538c.fromModel(c0444l3.f11592c);
        c0296f8.f11262d = (C0499n8) fromModel2.a;
        C0731wg c0731wg = c0444l3.f11593d;
        if (c0731wg != null) {
            ci = this.f11539d.fromModel(c0731wg);
            c0296f8.f11260b = (C0574q8) ci.a;
        } else {
            ci = null;
        }
        return new Ci(c0296f8, new C0188b3(C0188b3.b(fromModel, fromModel2, ci)));
    }

    public final C0444l3 a(Ci ci) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
