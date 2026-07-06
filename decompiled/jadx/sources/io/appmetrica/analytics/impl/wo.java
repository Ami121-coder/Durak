package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class wo {
    public final xo a;

    public wo(Ve ve, Ao ao, String str) {
        this.a = new xo(ve, ao, new yo() { // from class: io.appmetrica.analytics.impl.br
            @Override // io.appmetrica.analytics.impl.yo
            public final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
                return wo.a(jSONObject, jSONObject2);
            }
        });
    }

    public static final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        Boolean bool = Boolean.FALSE;
        String s4 = Application.s("ﶼ");
        jSONObject3.put(s4, JsonUtils.optBooleanOrNullable(jSONObject2, s4, JsonUtils.optBooleanOrNullable(jSONObject, s4, bool)));
        String s5 = Application.s("ﶽ");
        jSONObject3.put(s5, JsonUtils.optBooleanOrNullable(jSONObject2, s5, JsonUtils.optBooleanOrNullable(jSONObject, s5, bool)));
        String s6 = Application.s("ﶾ");
        jSONObject3.put(s6, AbstractC0351hb.a(jSONObject2, s6, AbstractC0351hb.a(jSONObject, s6, -1)));
        String s7 = Application.s("ﶿ");
        jSONObject3.put(s7, JsonUtils.optLongOrDefault(jSONObject2, s7, JsonUtils.optLongOrDefault(jSONObject, s7, 0L)));
        String s8 = Application.s("ﷀ");
        jSONObject3.put(s8, JsonUtils.optLongOrDefault(jSONObject2, s8, JsonUtils.optLongOrDefault(jSONObject, s8, -1L)));
        String s9 = Application.s("ﷁ");
        jSONObject3.put(s9, JsonUtils.optBooleanOrNullable(jSONObject2, s9, JsonUtils.optBooleanOrNullable(jSONObject, s9, bool)));
        String s10 = Application.s("ﷂ");
        jSONObject3.put(s10, JsonUtils.optJsonObjectOrNullable(jSONObject2, s10, JsonUtils.optJsonObjectOrNull(jSONObject, s10)));
        String s11 = Application.s("ﷃ");
        jSONObject3.put(s11, AbstractC0351hb.a(jSONObject2, s11, AbstractC0351hb.a(jSONObject, s11, 1)));
        String s12 = Application.s("ﷄ");
        jSONObject3.put(s12, AbstractC0351hb.a(jSONObject2, s12, AbstractC0351hb.a(jSONObject, s12, 1)));
        String s13 = Application.s("ﷅ");
        jSONObject3.put(s13, AbstractC0351hb.a(jSONObject2, s13, AbstractC0351hb.a(jSONObject, s13, 0)));
        String s14 = Application.s("ﷆ");
        jSONObject3.put(s14, JsonUtils.optLongOrDefault(jSONObject2, s14, JsonUtils.optLongOrDefault(jSONObject, s14, -1L)));
        return jSONObject3;
    }

    public final synchronized int a() {
        return this.a.a().optInt(Application.s("ﷄ"), 1);
    }

    public final synchronized void a(int i4) {
        xo xoVar = this.a;
        xoVar.a(xoVar.a().put(Application.s("ﷄ"), i4));
    }

    public final synchronized void a(long j2) {
        xo xoVar = this.a;
        xoVar.a(xoVar.a().put(Application.s("ﷆ"), j2));
    }

    public final synchronized int b() {
        return this.a.a().optInt(Application.s("ﷃ"), 1);
    }

    public final synchronized void b(int i4) {
        xo xoVar = this.a;
        xoVar.a(xoVar.a().put(Application.s("ﷅ"), i4));
    }

    public final synchronized void b(long j2) {
        xo xoVar = this.a;
        xoVar.a(xoVar.a().put(Application.s("ﷀ"), j2));
    }

    public final synchronized void c(int i4) {
        xo xoVar = this.a;
        xoVar.a(xoVar.a().put(Application.s("ﷃ"), i4));
    }

    public final synchronized boolean c() {
        return this.a.a().optBoolean(Application.s("ﶼ"), false);
    }

    public final synchronized boolean d() {
        return this.a.a().optBoolean(Application.s("ﶽ"), false);
    }
}
