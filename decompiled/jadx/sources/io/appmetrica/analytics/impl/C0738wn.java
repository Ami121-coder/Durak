package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.wn, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0738wn implements ProtobufConverter {
    public final Al a;

    public C0738wn() {
        this(new Al());
    }

    public C0738wn(Al al) {
        this.a = al;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0191b6 fromModel(C0713vn c0713vn) {
        C0191b6 c0191b6 = new C0191b6();
        Integer num = c0713vn.f12117e;
        c0191b6.f10972e = num == null ? -1 : num.intValue();
        c0191b6.f10971d = c0713vn.f12116d;
        c0191b6.f10969b = c0713vn.f12114b;
        c0191b6.a = c0713vn.a;
        c0191b6.f10970c = c0713vn.f12115c;
        Al al = this.a;
        List list = c0713vn.f12118f;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Cl((StackTraceElement) it.next()));
        }
        c0191b6.f10973f = al.fromModel(arrayList);
        return c0191b6;
    }

    public final C0713vn a(C0191b6 c0191b6) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
