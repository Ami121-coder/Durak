package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.se, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0629se implements Converter {
    public final C0725wa a;

    public C0629se() {
        this(new C0725wa(20480, 100, AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT));
    }

    public C0629se(C0725wa c0725wa) {
        this.a = c0725wa;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ci fromModel(Map<String, String> map) {
        Ln a = this.a.a(map);
        C0474m8 c0474m8 = new C0474m8();
        c0474m8.f11662b = ((C0520o4) a.f10334b).f11739b;
        Map map2 = (Map) a.a;
        if (map2 != null) {
            c0474m8.a = new C0449l8[map2.size()];
            int i4 = 0;
            for (Map.Entry entry : map2.entrySet()) {
                c0474m8.a[i4] = new C0449l8();
                c0474m8.a[i4].a = StringUtils.getUTF8Bytes((String) entry.getKey());
                c0474m8.a[i4].f11602b = StringUtils.getUTF8Bytes((String) entry.getValue());
                i4++;
            }
        }
        InterfaceC0214c3 interfaceC0214c3 = a.f10334b;
        int i5 = ((C0520o4) interfaceC0214c3).a;
        return new Ci(c0474m8, interfaceC0214c3);
    }

    public final Map<String, String> a(Ci ci) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
