package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.qf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0581qf implements ProtobufConverter {
    public final C0531of a = new C0531of();

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0431kf fromModel(C0556pf c0556pf) {
        C0431kf c0431kf = new C0431kf();
        if (!TextUtils.isEmpty(c0556pf.a)) {
            c0431kf.a = c0556pf.a;
        }
        c0431kf.f11569b = c0556pf.f11835b.toString();
        c0431kf.f11570c = c0556pf.f11836c;
        c0431kf.f11571d = c0556pf.f11837d;
        c0431kf.f11572e = this.a.fromModel(c0556pf.f11838e).intValue();
        return c0431kf;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0556pf toModel(C0431kf c0431kf) {
        JSONObject jSONObject;
        String str = c0431kf.a;
        String str2 = c0431kf.f11569b;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
            }
            return new C0556pf(str, jSONObject, c0431kf.f11570c, c0431kf.f11571d, this.a.toModel(Integer.valueOf(c0431kf.f11572e)));
        }
        jSONObject = new JSONObject();
        return new C0556pf(str, jSONObject, c0431kf.f11570c, c0431kf.f11571d, this.a.toModel(Integer.valueOf(c0431kf.f11572e)));
    }
}
