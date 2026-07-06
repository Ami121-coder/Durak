package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class Ff implements Converter {
    public final C0629se a;

    /* renamed from: b, reason: collision with root package name */
    public final C0730wf f10119b;

    /* renamed from: c, reason: collision with root package name */
    public final C0469m3 f10120c;

    /* renamed from: d, reason: collision with root package name */
    public final Hf f10121d;

    /* renamed from: e, reason: collision with root package name */
    public final C0650ta f10122e;

    /* renamed from: f, reason: collision with root package name */
    public final C0650ta f10123f;

    public Ff() {
        this(new C0629se(), new C0730wf(), new C0469m3(), new Hf(), new C0650ta(100), new C0650ta(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT));
    }

    public Ff(C0629se c0629se, C0730wf c0730wf, C0469m3 c0469m3, Hf hf, C0650ta c0650ta, C0650ta c0650ta2) {
        this.a = c0629se;
        this.f10119b = c0730wf;
        this.f10120c = c0469m3;
        this.f10121d = hf;
        this.f10122e = c0650ta;
        this.f10123f = c0650ta2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Ci fromModel(Gf gf) {
        Ci ci;
        Ci ci2;
        Ci ci3;
        Ci ci4;
        C0524o8 c0524o8 = new C0524o8();
        Ln a = this.f10122e.a(gf.a);
        c0524o8.a = StringUtils.getUTF8Bytes((String) a.a);
        Ln a3 = this.f10123f.a(gf.f10153b);
        c0524o8.f11754b = StringUtils.getUTF8Bytes((String) a3.a);
        List<String> list = gf.f10154c;
        Ci ci5 = null;
        if (list != null) {
            ci = this.f10120c.fromModel(list);
            c0524o8.f11755c = (C0322g8) ci.a;
        } else {
            ci = null;
        }
        Map<String, String> map = gf.f10155d;
        if (map != null) {
            ci2 = this.a.fromModel(map);
            c0524o8.f11756d = (C0474m8) ci2.a;
        } else {
            ci2 = null;
        }
        C0780yf c0780yf = gf.f10156e;
        if (c0780yf != null) {
            ci3 = this.f10119b.fromModel(c0780yf);
            c0524o8.f11757e = (C0499n8) ci3.a;
        } else {
            ci3 = null;
        }
        C0780yf c0780yf2 = gf.f10157f;
        if (c0780yf2 != null) {
            ci4 = this.f10119b.fromModel(c0780yf2);
            c0524o8.f11758f = (C0499n8) ci4.a;
        } else {
            ci4 = null;
        }
        List<String> list2 = gf.f10158g;
        if (list2 != null) {
            ci5 = this.f10121d.fromModel(list2);
            c0524o8.f11759g = (C0549p8[]) ci5.a;
        }
        return new Ci(c0524o8, new C0188b3(C0188b3.b(a, a3, ci, ci2, ci3, ci4, ci5)));
    }

    public final Gf a(Ci ci) {
        throw new UnsupportedOperationException();
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }
}
