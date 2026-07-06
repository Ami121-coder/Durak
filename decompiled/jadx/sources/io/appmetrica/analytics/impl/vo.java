package io.appmetrica.analytics.impl;

import android.util.Base64;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class vo {
    public final xo a;

    public vo(Ye ye, C0221ca c0221ca) {
        this.a = new xo(ye, c0221ca, new yo() { // from class: io.appmetrica.analytics.impl.ar
            @Override // io.appmetrica.analytics.impl.yo
            public final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
                return vo.a(jSONObject, jSONObject2);
            }
        });
    }

    public static final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        String s4 = Application.s("ﶇ");
        jSONObject3.put(s4, JsonUtils.optStringOrNullable(jSONObject2, s4, JsonUtils.optStringOrNull(jSONObject, s4)));
        String s5 = Application.s("ﶈ");
        jSONObject3.put(s5, JsonUtils.optStringOrNullable(jSONObject2, s5, JsonUtils.optStringOrNull(jSONObject, s5)));
        String s6 = Application.s("ﶉ");
        jSONObject3.put(s6, JsonUtils.optStringOrNullable(jSONObject2, s6, JsonUtils.optStringOrNull(jSONObject, s6)));
        Boolean bool = Boolean.FALSE;
        String s7 = Application.s("ﶊ");
        jSONObject3.put(s7, JsonUtils.optBooleanOrNullable(jSONObject2, s7, JsonUtils.optBooleanOrNullable(jSONObject, s7, bool)));
        String s8 = Application.s("ﶋ");
        jSONObject3.put(s8, AbstractC0351hb.a(jSONObject2, s8, AbstractC0351hb.a(jSONObject, s8, -1)));
        return jSONObject3;
    }

    public final synchronized String a() {
        return JsonUtils.optStringOrNull(this.a.a(), Application.s("ﶈ"));
    }

    public final synchronized void a(C0482mg c0482mg) {
        try {
            xo xoVar = this.a;
            xoVar.a(xoVar.a().put(Application.s("ﶉ"), c0482mg != null ? new String(Base64.encode(c0482mg.a(), 0), t7.a.b) : null));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(String str) {
        xo xoVar = this.a;
        xoVar.a(xoVar.a().put(Application.s("ﶇ"), str));
    }

    public final synchronized C0482mg b() {
        byte[] decode;
        C0482mg c0482mg;
        String optStringOrNull = JsonUtils.optStringOrNull(this.a.a(), Application.s("ﶉ"));
        if (optStringOrNull != null) {
            try {
                decode = Base64.decode(optStringOrNull.getBytes(t7.a.b), 0);
            } catch (Throwable unused) {
            }
            c0482mg = (decode == null || decode.length == 0) ? null : new C0482mg(decode);
        }
        return c0482mg;
    }

    public final synchronized void b(String str) {
        xo xoVar = this.a;
        xoVar.a(xoVar.a().put(Application.s("ﶈ"), str));
    }

    public final synchronized boolean c() {
        return this.a.a().optBoolean(Application.s("ﶊ"), false);
    }

    public final synchronized void d() {
        xo xoVar = this.a;
        xoVar.a(xoVar.a().put(Application.s("ﶊ"), true));
    }
}
