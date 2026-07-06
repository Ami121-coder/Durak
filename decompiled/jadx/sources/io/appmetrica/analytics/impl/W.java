package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class W implements ProtobufConverter {
    public final C0738wn a;

    public W(C0738wn c0738wn) {
        this.a = c0738wn;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final S5 fromModel(V v4) {
        S5 s5 = new S5();
        C0713vn c0713vn = v4.a;
        if (c0713vn != null) {
            s5.a = this.a.fromModel(c0713vn);
        }
        s5.f10550b = new C0191b6[v4.f10678b.size()];
        Iterator it = v4.f10678b.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            s5.f10550b[i4] = this.a.fromModel((C0713vn) it.next());
            i4++;
        }
        String str = v4.f10679c;
        if (str != null) {
            s5.f10551c = str;
        }
        return s5;
    }

    public final V a(S5 s5) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
