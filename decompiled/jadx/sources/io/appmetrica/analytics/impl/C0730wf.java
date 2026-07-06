package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.wf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0730wf implements Converter {
    public final Y a;

    /* renamed from: b, reason: collision with root package name */
    public final C0755xf f12139b;

    public C0730wf() {
        this(new Y(), new C0755xf(30));
    }

    public C0730wf(Y y4, C0755xf c0755xf) {
        this.a = y4;
        this.f12139b = c0755xf;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ci fromModel(C0780yf c0780yf) {
        int i4;
        C0499n8 c0499n8 = new C0499n8();
        Ci fromModel = this.a.fromModel(c0780yf.a);
        c0499n8.a = (C0245d8) fromModel.a;
        Ln a = this.f12139b.a(c0780yf.f12226b);
        if (ko.a((Collection) a.a)) {
            i4 = 0;
        } else {
            c0499n8.f11712b = new C0245d8[((List) a.a).size()];
            i4 = 0;
            for (int i5 = 0; i5 < ((List) a.a).size(); i5++) {
                Ci fromModel2 = this.a.fromModel((Z) ((List) a.a).get(i5));
                c0499n8.f11712b[i5] = (C0245d8) fromModel2.a;
                i4 += fromModel2.f10046b.getBytesTruncated();
            }
        }
        return new Ci(c0499n8, new C0188b3(C0188b3.b(fromModel, a, new C0188b3(i4))));
    }

    public final C0780yf a(Ci ci) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
