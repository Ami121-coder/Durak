package io.appmetrica.analytics;

import io.appmetrica.analytics.impl.Bc;
import io.appmetrica.analytics.impl.C0276ee;
import io.appmetrica.analytics.impl.C0299fb;
import io.appmetrica.analytics.impl.C0380ie;
import io.appmetrica.analytics.impl.K9;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ExternalAttributions {
    public static ExternalAttribution adjust(Object obj) {
        return obj == null ? new C0276ee(K9.f10278b) : new C0380ie(K9.f10278b, obj);
    }

    public static ExternalAttribution airbridge(Map<String, String> map) {
        return map == null ? new C0276ee(K9.f10281e) : new Bc(K9.f10281e, map);
    }

    public static ExternalAttribution appsflyer(Map<String, Object> map) {
        return map == null ? new C0276ee(K9.a) : new Bc(K9.a, map);
    }

    public static ExternalAttribution kochava(JSONObject jSONObject) {
        return jSONObject == null ? new C0276ee(K9.f10279c) : new C0299fb(K9.f10279c, jSONObject);
    }

    public static ExternalAttribution singular(Map<String, Object> map) {
        return map == null ? new C0276ee(K9.f10282f) : new Bc(K9.f10282f, map);
    }

    public static ExternalAttribution tenjin(Map<String, String> map) {
        return map == null ? new C0276ee(K9.f10280d) : new Bc(K9.f10280d, map);
    }
}
