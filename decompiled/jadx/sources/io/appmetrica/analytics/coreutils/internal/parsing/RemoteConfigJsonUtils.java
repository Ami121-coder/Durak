package io.appmetrica.analytics.coreutils.internal.parsing;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.p;
import org.json.JSONArray;
import org.json.JSONObject;
import t7.a;

/* loaded from: classes4.dex */
public final class RemoteConfigJsonUtils {
    public static final RemoteConfigJsonUtils INSTANCE = new RemoteConfigJsonUtils();

    private RemoteConfigJsonUtils() {
    }

    public static final boolean extractFeature(JSONObject jSONObject, String str, boolean z4) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        try {
            JSONObject optJSONObject3 = jSONObject.optJSONObject(Application.s("\uf5dc"));
            if (optJSONObject3 != null && (optJSONObject = optJSONObject3.optJSONObject(Application.s("\uf5dd"))) != null && (optJSONObject2 = optJSONObject.optJSONObject(str)) != null) {
                return optJSONObject2.optBoolean(Application.s("\uf5de"), z4);
            }
        } catch (Throwable unused) {
        }
        return z4;
    }

    public static final byte[][] extractHosts(JSONObject jSONObject, String str) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONArray optJSONArray;
        JSONObject optJSONObject3 = jSONObject.optJSONObject(Application.s("\uf5df"));
        if (optJSONObject3 == null || (optJSONObject = optJSONObject3.optJSONObject(Application.s("\uf5dd"))) == null || (optJSONObject2 = optJSONObject.optJSONObject(str)) == null || (optJSONArray = optJSONObject2.optJSONArray(Application.s("\uf5e0"))) == null) {
            return new byte[0];
        }
        int length = optJSONArray.length();
        byte[][] bArr = new byte[length];
        for (int i4 = 0; i4 < length; i4++) {
            bArr[i4] = optJSONArray.optString(i4).getBytes(a.b);
        }
        return bArr;
    }

    public static final long extractMillisFromSecondsOrDefault(JSONObject jSONObject, String str, long j2) {
        return extractMillisOrDefault(jSONObject, str, TimeUnit.SECONDS, j2);
    }

    public static final long extractMillisOrDefault(JSONObject jSONObject, String str, TimeUnit timeUnit, long j2) {
        return WrapUtils.getMillisOrDefault(JsonUtils.optLongOrNull(jSONObject, str), timeUnit, j2);
    }

    public static final String extractQuery(JSONObject jSONObject, String str) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        try {
            JSONObject optJSONObject3 = jSONObject.optJSONObject(Application.s("\uf5e1"));
            if (optJSONObject3 == null || (optJSONObject = optJSONObject3.optJSONObject(Application.s("\uf5dd"))) == null || (optJSONObject2 = optJSONObject.optJSONObject(str)) == null) {
                return null;
            }
            RemoteConfigJsonUtils remoteConfigJsonUtils = INSTANCE;
            String optString = optJSONObject2.optString(Application.s("\uf5e2"), "");
            remoteConfigJsonUtils.getClass();
            if (p.e(optString, "")) {
                return null;
            }
            return optString;
        } catch (Throwable unused) {
            return null;
        }
    }
}
