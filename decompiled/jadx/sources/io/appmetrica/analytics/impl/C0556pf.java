package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.pf, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0556pf implements U7 {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONObject f11835b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11836c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11837d;

    /* renamed from: e, reason: collision with root package name */
    public final T7 f11838e;

    public C0556pf(String str, JSONObject jSONObject, boolean z4, boolean z5, T7 t7) {
        this.a = str;
        this.f11835b = jSONObject;
        this.f11836c = z4;
        this.f11837d = z5;
        this.f11838e = t7;
    }

    public static C0556pf a(JSONObject jSONObject) {
        T7 t7;
        String optStringOrNull = JsonUtils.optStringOrNull(jSONObject, Application.s("ﳓ"));
        JSONObject optJsonObjectOrDefault = JsonUtils.optJsonObjectOrDefault(jSONObject, Application.s("ﳔ"), new JSONObject());
        int i4 = 0;
        boolean optBooleanOrDefault = JsonUtils.optBooleanOrDefault(jSONObject, Application.s("ﳕ"), false);
        boolean optBooleanOrDefault2 = JsonUtils.optBooleanOrDefault(jSONObject, Application.s("ﳖ"), false);
        String optStringOrNull2 = JsonUtils.optStringOrNull(jSONObject, Application.s("ﳗ"));
        T7[] values = T7.values();
        int length = values.length;
        while (true) {
            if (i4 >= length) {
                t7 = null;
                break;
            }
            t7 = values[i4];
            if (kotlin.jvm.internal.p.e(t7.a, optStringOrNull2)) {
                break;
            }
            i4++;
        }
        return new C0556pf(optStringOrNull, optJsonObjectOrDefault, optBooleanOrDefault, optBooleanOrDefault2, t7 == null ? T7.f10592b : t7);
    }

    @Override // io.appmetrica.analytics.impl.U7
    public final T7 a() {
        return this.f11838e;
    }

    public final JSONObject b() {
        if (!this.f11836c) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Application.s("ﳓ"), this.a);
            if (this.f11835b.length() <= 0) {
                return jSONObject;
            }
            jSONObject.put(Application.s("ﳔ"), this.f11835b);
            return jSONObject;
        } catch (Throwable unused) {
            return jSONObject;
        }
    }

    public final JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Application.s("ﳓ"), this.a);
            jSONObject.put(Application.s("ﳔ"), this.f11835b);
            jSONObject.put(Application.s("ﳕ"), this.f11836c);
            jSONObject.put(Application.s("ﳖ"), this.f11837d);
            jSONObject.put(Application.s("ﳗ"), this.f11838e.a);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public final String toString() {
        return Application.s("ﳘ") + this.a + Application.s("ﳙ") + this.f11835b + Application.s("ﳚ") + this.f11836c + Application.s("ﳛ") + this.f11837d + Application.s("ﳜ") + this.f11838e + '}';
    }
}
