package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* loaded from: classes4.dex */
public final class Hf implements Converter {
    public final C0625sa a;

    public Hf() {
        this(new C0625sa(20, 100));
    }

    public Hf(C0625sa c0625sa) {
        this.a = c0625sa;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ci fromModel(List<String> list) {
        Ln a = this.a.a((List<Object>) list);
        List list2 = (List) a.a;
        C0549p8[] c0549p8Arr = new C0549p8[0];
        if (list2 != null) {
            c0549p8Arr = new C0549p8[list2.size()];
            for (int i4 = 0; i4 < list2.size(); i4++) {
                C0549p8 c0549p8 = new C0549p8();
                c0549p8Arr[i4] = c0549p8;
                c0549p8.a = StringUtils.getUTF8Bytes((String) list2.get(i4));
            }
        }
        a.f10334b.getBytesTruncated();
        return new Ci(c0549p8Arr, a.f10334b);
    }

    public final List<String> a(Ci ci) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
