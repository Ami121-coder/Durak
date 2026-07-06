package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class Ze implements ProtobufConverter {
    public final C0531of a;

    public Ze() {
        this(new C0531of());
    }

    public Ze(C0531of c0531of) {
        this.a = c0531of;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0200bf toModel(C0456lf c0456lf) {
        JSONObject jSONObject;
        String str = c0456lf.a;
        String str2 = c0456lf.f11621b;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObject = new JSONObject(str2);
            } catch (Throwable unused) {
            }
            return new C0200bf(str, jSONObject, this.a.toModel(Integer.valueOf(c0456lf.f11622c)));
        }
        jSONObject = new JSONObject();
        return new C0200bf(str, jSONObject, this.a.toModel(Integer.valueOf(c0456lf.f11622c)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C0456lf fromModel(C0200bf c0200bf) {
        C0456lf c0456lf = new C0456lf();
        if (!TextUtils.isEmpty(c0200bf.a)) {
            c0456lf.a = c0200bf.a;
        }
        c0456lf.f11621b = c0200bf.f10978b.toString();
        c0456lf.f11622c = this.a.fromModel(c0200bf.f10979c).intValue();
        return c0456lf;
    }
}
