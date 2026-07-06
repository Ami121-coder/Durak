package io.appmetrica.analytics.impl;

import android.util.Base64;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.kb, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0427kb {
    public final byte[] a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11557b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11558c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f11559d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11560e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f11561f;

    /* renamed from: g, reason: collision with root package name */
    public final String f11562g;

    /* renamed from: h, reason: collision with root package name */
    public final String f11563h;

    /* renamed from: i, reason: collision with root package name */
    public final CounterConfigurationReporterType f11564i;

    /* renamed from: j, reason: collision with root package name */
    public final String f11565j;

    public C0427kb(Q5 q5, I3 i32, HashMap<M3, Integer> hashMap) {
        this.a = q5.getValueBytes();
        this.f11557b = q5.getName();
        this.f11558c = q5.getBytesTruncated();
        if (hashMap != null) {
            this.f11559d = hashMap;
        } else {
            this.f11559d = new HashMap();
        }
        Af a = i32.a();
        this.f11560e = a.e();
        this.f11561f = a.f();
        this.f11562g = a.g();
        CounterConfiguration b2 = i32.b();
        this.f11563h = b2.getApiKey();
        this.f11564i = b2.getReporterType();
        this.f11565j = q5.f();
    }

    public C0427kb(String str) {
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = jSONObject.getJSONObject(Application.s("ﰻ"));
        this.a = Base64.decode(jSONObject2.getString(Application.s("ﰼ")), 0);
        this.f11557b = jSONObject2.getString(Application.s("ﰽ"));
        this.f11558c = jSONObject2.getInt(Application.s("ﰾ"));
        this.f11565j = JsonUtils.optStringOrNull(jSONObject2, Application.s("ﰿ"));
        String optString = jSONObject2.optString(Application.s("ﱀ"));
        this.f11559d = new HashMap();
        if (optString != null) {
            try {
                HashMap c2 = AbstractC0351hb.c(optString);
                if (c2 != null) {
                    for (Map.Entry entry : c2.entrySet()) {
                        this.f11559d.put(M3.valueOf((String) entry.getKey()), Integer.valueOf(Integer.parseInt((String) entry.getValue())));
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject(Application.s("ﱁ"));
        this.f11560e = jSONObject3.getString(Application.s("ﱂ"));
        this.f11561f = Integer.valueOf(jSONObject3.getInt(Application.s("ﱃ")));
        this.f11562g = jSONObject3.getString(Application.s("ﱄ"));
        JSONObject jSONObject4 = jSONObject.getJSONObject(Application.s("ﱅ"));
        this.f11563h = jSONObject4.getString(Application.s("ﱆ"));
        this.f11564i = a(jSONObject4);
    }

    public static CounterConfigurationReporterType a(JSONObject jSONObject) {
        String s4 = Application.s("ﱇ");
        return jSONObject.has(s4) ? CounterConfigurationReporterType.fromStringValue(jSONObject.getString(s4)) : CounterConfigurationReporterType.MAIN;
    }

    public final String a() {
        return this.f11563h;
    }

    public final int b() {
        return this.f11558c;
    }

    public final byte[] c() {
        return this.a;
    }

    public final String d() {
        return this.f11565j;
    }

    public final String e() {
        return this.f11557b;
    }

    public final String f() {
        return this.f11560e;
    }

    public final Integer g() {
        return this.f11561f;
    }

    public final String h() {
        return this.f11562g;
    }

    public final CounterConfigurationReporterType i() {
        return this.f11564i;
    }

    public final HashMap<M3, Integer> j() {
        return this.f11559d;
    }

    public final String k() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f11559d.entrySet()) {
            hashMap.put(((M3) entry.getKey()).name(), (Integer) entry.getValue());
        }
        return new JSONObject().put(Application.s("ﱁ"), new JSONObject().put(Application.s("ﱃ"), this.f11561f).put(Application.s("ﱄ"), this.f11562g).put(Application.s("ﱂ"), this.f11560e)).put(Application.s("ﱅ"), new JSONObject().put(Application.s("ﱆ"), this.f11563h).put(Application.s("ﱇ"), this.f11564i.getStringValue())).put(Application.s("ﰻ"), new JSONObject().put(Application.s("ﰼ"), Base64.encodeToString(this.a, 0)).put(Application.s("ﰽ"), this.f11557b).put(Application.s("ﰾ"), this.f11558c).put(Application.s("ﱀ"), AbstractC0351hb.b(hashMap)).putOpt(Application.s("ﰿ"), this.f11565j)).toString();
    }
}
