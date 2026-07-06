package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ListConverter;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class Al implements ListConverter {
    public final Bl a = new Bl();

    public final List<Cl> a(C0165a6[] c0165a6Arr) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0165a6[] fromModel(List<Cl> list) {
        C0165a6[] c0165a6Arr = new C0165a6[list.size()];
        Iterator<Cl> it = list.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            c0165a6Arr[i4] = this.a.fromModel(it.next());
            i4++;
        }
        return c0165a6Arr;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
