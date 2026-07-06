package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Xi implements Converter {
    public final C0629se a;

    /* renamed from: b, reason: collision with root package name */
    public final C0469m3 f10790b;

    /* renamed from: c, reason: collision with root package name */
    public final C0650ta f10791c;

    /* renamed from: d, reason: collision with root package name */
    public final C0650ta f10792d;

    public Xi() {
        this(new C0629se(), new C0469m3(), new C0650ta(100), new C0650ta(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT));
    }

    public Xi(C0629se c0629se, C0469m3 c0469m3, C0650ta c0650ta, C0650ta c0650ta2) {
        this.a = c0629se;
        this.f10790b = c0469m3;
        this.f10791c = c0650ta;
        this.f10792d = c0650ta2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ci fromModel(C0204bj c0204bj) {
        Ci ci;
        C0598r8 c0598r8 = new C0598r8();
        Ln a = this.f10791c.a(c0204bj.a);
        c0598r8.a = StringUtils.getUTF8Bytes((String) a.a);
        List<String> list = c0204bj.f10982b;
        Ci ci2 = null;
        if (list != null) {
            ci = this.f10790b.fromModel(list);
            c0598r8.f11906b = (C0322g8) ci.a;
        } else {
            ci = null;
        }
        Ln a3 = this.f10792d.a(c0204bj.f10983c);
        c0598r8.f11907c = StringUtils.getUTF8Bytes((String) a3.a);
        Map<String, String> map = c0204bj.f10984d;
        if (map != null) {
            ci2 = this.a.fromModel(map);
            c0598r8.f11908d = (C0474m8) ci2.a;
        }
        return new Ci(c0598r8, new C0188b3(C0188b3.b(a, ci, a3, ci2)));
    }

    public final C0204bj a(Ci ci) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
