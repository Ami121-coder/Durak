package io.appmetrica.analytics.impl;

import android.location.Location;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.PreloadInfo;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class H3 {
    public volatile D7 a = new D7();

    public static String a(Location location) {
        if (location == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Application.s("\uf777"), location.getProvider());
            jSONObject.put(Application.s("\uf778"), location.getTime());
            jSONObject.put(Application.s("\uf779"), location.getAccuracy());
            jSONObject.put(Application.s("\uf77a"), location.getAltitude());
            jSONObject.put(Application.s("\uf77b"), location.getLongitude());
            jSONObject.put(Application.s("\uf77c"), location.getLatitude());
            return jSONObject.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Location b(String str) {
        String s4 = Application.s("\uf777");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Location location = new Location(jSONObject.has(s4) ? jSONObject.optString(s4) : null);
            location.setLongitude(jSONObject.getDouble(Application.s("\uf77b")));
            location.setLatitude(jSONObject.getDouble(Application.s("\uf77c")));
            location.setTime(jSONObject.optLong(Application.s("\uf778")));
            location.setAccuracy((float) jSONObject.optDouble(Application.s("\uf779")));
            location.setAltitude((float) jSONObject.optDouble(Application.s("\uf77a")));
            return location;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static PreloadInfo c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String s4 = Application.s("\uf77d");
        PreloadInfo.Builder newBuilder = PreloadInfo.newBuilder(jSONObject.has(s4) ? jSONObject.optString(s4) : null);
        HashMap c2 = AbstractC0351hb.c(jSONObject.optString(Application.s("\uf77e")));
        if (c2 != null && c2.size() > 0) {
            for (Map.Entry entry : c2.entrySet()) {
                newBuilder.setAdditionalParams((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return newBuilder.build();
    }

    public final AppMetricaConfig.Builder a(String str) {
        HashMap c2;
        HashMap c4;
        String s4 = Application.s("\uf77f");
        String s5 = Application.s("\uf780");
        String s6 = Application.s("\uf781");
        String s7 = Application.s("\uf782");
        String s8 = Application.s("\uf783");
        String s9 = Application.s("\uf784");
        String s10 = Application.s("\uf785");
        String s11 = Application.s("\uf786");
        String s12 = Application.s("\uf787");
        String s13 = Application.s("\uf788");
        String s14 = Application.s("\uf789");
        String s15 = Application.s("\uf78a");
        String s16 = Application.s("\uf78b");
        String s17 = Application.s("\uf78c");
        String s18 = Application.s("\uf78d");
        String s19 = Application.s("\uf78e");
        String s20 = Application.s("\uf78f");
        String s21 = Application.s("\uf790");
        String s22 = Application.s("\uf791");
        String s23 = Application.s("\uf792");
        String s24 = Application.s("\uf793");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            AppMetricaConfig.Builder newConfigBuilder = AppMetricaConfig.newConfigBuilder(jSONObject.getString(Application.s("\uf794")));
            if (jSONObject.has(s24)) {
                newConfigBuilder.withAppVersion(jSONObject.optString(s24));
            }
            if (jSONObject.has(s23)) {
                newConfigBuilder.withSessionTimeout(jSONObject.getInt(s23));
            }
            newConfigBuilder.withLocation(b(jSONObject.optString(Application.s("\uf795"))));
            newConfigBuilder.withPreloadInfo(c(jSONObject.optString(Application.s("\uf796"))));
            if (jSONObject.has(s22) && jSONObject.optBoolean(s22)) {
                newConfigBuilder.withLogs();
            }
            if (jSONObject.has(s21)) {
                newConfigBuilder.withCrashReporting(jSONObject.optBoolean(s21));
            }
            if (jSONObject.has(s20)) {
                newConfigBuilder.withNativeCrashReporting(jSONObject.optBoolean(s20));
            }
            if (jSONObject.has(s19)) {
                newConfigBuilder.withLocationTracking(jSONObject.optBoolean(s19));
            }
            if (jSONObject.has(s18)) {
                newConfigBuilder.withAdvIdentifiersTracking(jSONObject.optBoolean(s18, true));
            }
            if (jSONObject.has(s17)) {
                newConfigBuilder.withMaxReportsInDatabaseCount(jSONObject.optInt(s17));
            }
            if (jSONObject.has(s16) && (c4 = AbstractC0351hb.c(jSONObject.optString(s16))) != null) {
                for (Map.Entry entry : c4.entrySet()) {
                    newConfigBuilder.withErrorEnvironmentValue((String) entry.getKey(), (String) entry.getValue());
                }
            }
            if (jSONObject.has(s15)) {
                newConfigBuilder.handleFirstActivationAsUpdate(jSONObject.optBoolean(s15));
            }
            if (jSONObject.has(s14)) {
                newConfigBuilder.withDataSendingEnabled(jSONObject.optBoolean(s14));
            }
            if (jSONObject.has(s13)) {
                try {
                    newConfigBuilder.withUserProfileID(jSONObject.optString(s13, null));
                } catch (Throwable unused) {
                    return null;
                }
            }
            if (jSONObject.has(s12)) {
                newConfigBuilder.withRevenueAutoTrackingEnabled(jSONObject.optBoolean(s12));
            }
            if (jSONObject.has(s11)) {
                newConfigBuilder.withSessionsAutoTrackingEnabled(jSONObject.optBoolean(s11));
            }
            if (jSONObject.has(s10)) {
                newConfigBuilder.withAppOpenTrackingEnabled(jSONObject.optBoolean(s10));
            }
            if (jSONObject.has(s9)) {
                newConfigBuilder.withDeviceType(jSONObject.optString(s9));
            }
            if (jSONObject.has(s8)) {
                newConfigBuilder.withAppBuildNumber(jSONObject.optInt(s8));
            }
            if (jSONObject.has(s7)) {
                newConfigBuilder.withDispatchPeriodSeconds(jSONObject.optInt(s7));
            }
            if (jSONObject.has(s6)) {
                newConfigBuilder.withMaxReportsCount(jSONObject.optInt(s6));
            }
            if (jSONObject.has(s5) && (c2 = AbstractC0351hb.c(jSONObject.optString(s5))) != null) {
                for (Map.Entry entry2 : c2.entrySet()) {
                    newConfigBuilder.withAppEnvironmentValue((String) entry2.getKey(), (String) entry2.getValue());
                }
            }
            if (jSONObject.has(s4)) {
                newConfigBuilder.withAnrMonitoring(jSONObject.optBoolean(s4));
            }
            if (jSONObject.has(Application.s("\uf797"))) {
                newConfigBuilder.withAnrMonitoringTimeout(jSONObject.optInt(Application.s("\uf797")));
            }
            if (jSONObject.has(Application.s("\uf798"))) {
                newConfigBuilder.withCustomHosts(AbstractC0351hb.a(jSONObject.optJSONArray(Application.s("\uf798"))));
            }
            if (jSONObject.has(Application.s("\uf799"))) {
                try {
                    D7 d7 = this.a;
                    jSONObject.optJSONObject(Application.s("\uf799"));
                    d7.getClass();
                } catch (Throwable unused2) {
                    return null;
                }
            }
            return newConfigBuilder;
        } catch (Throwable unused3) {
        }
    }
}
