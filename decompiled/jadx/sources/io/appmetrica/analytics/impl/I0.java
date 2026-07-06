package io.appmetrica.analytics.impl;

import android.util.Base64;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.parsing.JsonUtils;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class I0 {
    public static H0 a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(str, 0), t7.a.b));
            return new H0(jSONObject.getString(Application.s("\uf7a9")), jSONObject.getString(Application.s("\uf7aa")), CounterConfigurationReporterType.Companion.fromStringValue(jSONObject.getString(Application.s("\uf7ab"))), jSONObject.getInt(Application.s("\uf7ac")), jSONObject.getString(Application.s("\uf7ad")), JsonUtils.optStringOrNull(jSONObject, Application.s("\uf7ae")));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(H0 h02) {
        try {
            return Base64.encodeToString(new JSONObject().put(Application.s("\uf7a9"), h02.a).put(Application.s("\uf7aa"), h02.f10168b).put(Application.s("\uf7ab"), h02.f10169c.getStringValue()).put(Application.s("\uf7ac"), h02.f10170d).put(Application.s("\uf7ad"), h02.f10171e).put(Application.s("\uf7ae"), h02.f10172f).toString().getBytes(t7.a.b), 0);
        } catch (Throwable unused) {
            return "";
        }
    }
}
