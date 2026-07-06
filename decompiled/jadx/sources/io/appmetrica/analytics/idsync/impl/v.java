package io.appmetrica.analytics.idsync.impl;

import android.util.Base64;
import com.google.android.play.core.common.Application;
import java.util.Collection;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class v {
    public static String a(D d3) {
        String encodeToString;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Application.s("\uf694"), d3.a);
        jSONObject.put(Application.s("\uf695"), d3.f9835c);
        jSONObject.put(Application.s("\uf696"), d3.f9837e);
        byte[] bArr = d3.f9838f;
        try {
            encodeToString = new String(bArr, t7.a.b);
        } catch (Throwable unused) {
            encodeToString = Base64.encodeToString(bArr, 0);
        }
        jSONObject.put(Application.s("\uf697"), encodeToString);
        Map map = d3.f9839g;
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            jSONObject2.putOpt((String) entry.getKey(), new JSONArray((Collection) entry.getValue()));
        }
        jSONObject.put(Application.s("\uf698"), jSONObject2);
        return jSONObject.toString();
    }
}
