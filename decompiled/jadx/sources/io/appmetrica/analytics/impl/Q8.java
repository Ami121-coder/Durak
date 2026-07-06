package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class Q8 implements ProtobufConverter {
    public static C0699v9 a(P8 p8) {
        C0699v9 c0699v9 = new C0699v9();
        c0699v9.f12072d = new int[p8.f10469b.size()];
        Iterator it = p8.f10469b.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            c0699v9.f12072d[i4] = ((Integer) it.next()).intValue();
            i4++;
        }
        c0699v9.f12071c = p8.f10471d;
        c0699v9.f12070b = p8.f10470c;
        c0699v9.a = p8.a;
        return c0699v9;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final /* bridge */ /* synthetic */ Object fromModel(Object obj) {
        return a((P8) obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        C0699v9 c0699v9 = (C0699v9) obj;
        return new P8(c0699v9.a, c0699v9.f12070b, c0699v9.f12071c, CollectionUtils.hashSetFromIntArray(c0699v9.f12072d));
    }
}
