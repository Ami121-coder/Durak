package io.appmetrica.analytics.impl;

import android.location.Location;
import io.appmetrica.analytics.AppMetricaConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class E7 implements Ic {
    public Location a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f10081b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f10082c;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f10084e;

    /* renamed from: h, reason: collision with root package name */
    public boolean f10087h;

    /* renamed from: i, reason: collision with root package name */
    public String f10088i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f10090k;

    /* renamed from: l, reason: collision with root package name */
    public C0708vi f10091l;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f10083d = Boolean.FALSE;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f10085f = new LinkedHashMap();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedHashMap f10086g = new LinkedHashMap();

    /* renamed from: j, reason: collision with root package name */
    public List<String> f10089j = new ArrayList();

    public final AppMetricaConfig a(AppMetricaConfig appMetricaConfig) {
        if (this.f10090k) {
            return appMetricaConfig;
        }
        AppMetricaConfig.Builder newConfigBuilder = AppMetricaConfig.newConfigBuilder(appMetricaConfig.apiKey);
        newConfigBuilder.withDeviceType(appMetricaConfig.deviceType);
        newConfigBuilder.withPreloadInfo(appMetricaConfig.preloadInfo);
        newConfigBuilder.withLocation(appMetricaConfig.location);
        if (ko.a(appMetricaConfig.appVersion)) {
            newConfigBuilder.withAppVersion(appMetricaConfig.appVersion);
        }
        if (ko.a(appMetricaConfig.dispatchPeriodSeconds)) {
            newConfigBuilder.withDispatchPeriodSeconds(appMetricaConfig.dispatchPeriodSeconds.intValue());
        }
        if (ko.a(appMetricaConfig.appBuildNumber)) {
            newConfigBuilder.withAppBuildNumber(appMetricaConfig.appBuildNumber.intValue());
        }
        if (ko.a(appMetricaConfig.maxReportsCount)) {
            newConfigBuilder.withMaxReportsCount(appMetricaConfig.maxReportsCount.intValue());
        }
        if (ko.a(appMetricaConfig.logs) && appMetricaConfig.logs.booleanValue()) {
            newConfigBuilder.withLogs();
        }
        if (ko.a(appMetricaConfig.sessionTimeout)) {
            newConfigBuilder.withSessionTimeout(appMetricaConfig.sessionTimeout.intValue());
        }
        if (ko.a(appMetricaConfig.sessionsAutoTrackingEnabled)) {
            newConfigBuilder.withSessionsAutoTrackingEnabled(appMetricaConfig.sessionsAutoTrackingEnabled.booleanValue());
        }
        if (ko.a(appMetricaConfig.crashReporting)) {
            newConfigBuilder.withCrashReporting(appMetricaConfig.crashReporting.booleanValue());
        }
        if (ko.a(appMetricaConfig.nativeCrashReporting)) {
            newConfigBuilder.withNativeCrashReporting(appMetricaConfig.nativeCrashReporting.booleanValue());
        }
        if (ko.a(appMetricaConfig.locationTracking)) {
            newConfigBuilder.withLocationTracking(appMetricaConfig.locationTracking.booleanValue());
        }
        if (ko.a(appMetricaConfig.advIdentifiersTracking)) {
            newConfigBuilder.withAdvIdentifiersTracking(appMetricaConfig.advIdentifiersTracking.booleanValue());
        }
        if (ko.a(appMetricaConfig.firstActivationAsUpdate)) {
            newConfigBuilder.handleFirstActivationAsUpdate(appMetricaConfig.firstActivationAsUpdate.booleanValue());
        }
        if (ko.a(appMetricaConfig.dataSendingEnabled)) {
            newConfigBuilder.withDataSendingEnabled(appMetricaConfig.dataSendingEnabled.booleanValue());
        }
        if (ko.a(appMetricaConfig.anrMonitoring)) {
            newConfigBuilder.withAnrMonitoring(appMetricaConfig.anrMonitoring.booleanValue());
        }
        if (ko.a(appMetricaConfig.anrMonitoringTimeout)) {
            newConfigBuilder.withAnrMonitoringTimeout(appMetricaConfig.anrMonitoringTimeout.intValue());
        }
        if (ko.a(appMetricaConfig.maxReportsInDatabaseCount)) {
            newConfigBuilder.withMaxReportsInDatabaseCount(appMetricaConfig.maxReportsInDatabaseCount.intValue());
        }
        if (ko.a(appMetricaConfig.crashTransformer)) {
            newConfigBuilder.withCrashTransformer(appMetricaConfig.crashTransformer);
        }
        if (ko.a(appMetricaConfig.userProfileID)) {
            newConfigBuilder.withUserProfileID(appMetricaConfig.userProfileID);
        }
        if (ko.a(appMetricaConfig.revenueAutoTrackingEnabled)) {
            newConfigBuilder.withRevenueAutoTrackingEnabled(appMetricaConfig.revenueAutoTrackingEnabled.booleanValue());
        }
        if (ko.a(appMetricaConfig.appOpenTrackingEnabled)) {
            newConfigBuilder.withAppOpenTrackingEnabled(appMetricaConfig.appOpenTrackingEnabled.booleanValue());
        }
        if (ko.a((Object) appMetricaConfig.customHosts)) {
            newConfigBuilder.withCustomHosts(appMetricaConfig.customHosts);
        }
        LinkedHashMap linkedHashMap = this.f10085f;
        if (!ko.a((Map) linkedHashMap)) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                newConfigBuilder.withAppEnvironmentValue((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Map<String, String> map = appMetricaConfig.appEnvironment;
        if (!ko.a((Map) map)) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                newConfigBuilder.withAppEnvironmentValue(entry2.getKey(), entry2.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = this.f10086g;
        if (!ko.a((Map) linkedHashMap2)) {
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                newConfigBuilder.withErrorEnvironmentValue((String) entry3.getKey(), (String) entry3.getValue());
            }
        }
        Map<String, String> map2 = appMetricaConfig.errorEnvironment;
        if (!ko.a((Map) map2)) {
            for (Map.Entry<String, String> entry4 : map2.entrySet()) {
                newConfigBuilder.withErrorEnvironmentValue(entry4.getKey(), entry4.getValue());
            }
        }
        Map<String, Object> map3 = appMetricaConfig.additionalConfig;
        if (!ko.a((Map) map3)) {
            for (Map.Entry<String, Object> entry5 : map3.entrySet()) {
                newConfigBuilder.withAdditionalConfig(entry5.getKey(), entry5.getValue());
            }
        }
        Boolean bool = this.f10081b;
        if (appMetricaConfig.locationTracking == null && ko.a(bool)) {
            newConfigBuilder.withLocationTracking(bool.booleanValue());
        }
        Location location = this.a;
        if (appMetricaConfig.location == null && ko.a(location)) {
            newConfigBuilder.withLocation(location);
        }
        Boolean bool2 = this.f10084e;
        if (appMetricaConfig.dataSendingEnabled == null && ko.a(bool2)) {
            newConfigBuilder.withDataSendingEnabled(bool2.booleanValue());
        }
        if (!ko.a(appMetricaConfig.userProfileID) && ko.a(this.f10088i)) {
            newConfigBuilder.withUserProfileID(this.f10088i);
        }
        Boolean bool3 = this.f10082c;
        if (appMetricaConfig.advIdentifiersTracking == null && ko.a(bool3)) {
            newConfigBuilder.withAdvIdentifiersTracking(bool3.booleanValue());
        }
        this.f10090k = true;
        this.a = null;
        this.f10081b = null;
        this.f10082c = null;
        this.f10083d = Boolean.FALSE;
        this.f10084e = null;
        this.f10085f.clear();
        this.f10086g.clear();
        this.f10087h = false;
        this.f10088i = null;
        return newConfigBuilder.build();
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void a(Location location) {
        this.a = location;
    }

    public final void a(C0708vi c0708vi) {
        Boolean bool = this.f10081b;
        if (bool != null || this.f10084e != null || this.f10082c != null) {
            c0708vi.a(bool, this.f10084e, this.f10082c, this.f10083d);
        }
        this.f10091l = c0708vi;
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void a(String str) {
        this.f10089j.add(str);
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void a(String str, String str2) {
        this.f10086g.put(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void a(boolean z4) {
        Boolean valueOf = Boolean.valueOf(z4);
        this.f10081b = valueOf;
        C0708vi c0708vi = this.f10091l;
        if (c0708vi != null) {
            c0708vi.a(valueOf, this.f10084e, this.f10082c, this.f10083d);
        }
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void a(boolean z4, boolean z5) {
        boolean z6 = this.f10082c == null;
        boolean booleanValue = this.f10083d.booleanValue();
        if (z5 || z6 || !booleanValue) {
            this.f10082c = Boolean.valueOf(z4);
            Boolean valueOf = Boolean.valueOf(z5);
            this.f10083d = valueOf;
            C0708vi c0708vi = this.f10091l;
            if (c0708vi != null) {
                c0708vi.a(this.f10081b, this.f10084e, this.f10082c, valueOf);
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void clearAppEnvironment() {
        this.f10087h = true;
        this.f10085f.clear();
    }

    public final C0441l0 j() {
        return new C0441l0(this.f10089j, this.f10087h);
    }

    public final Location k() {
        return this.a;
    }

    public final Boolean l() {
        return this.f10082c;
    }

    public final Boolean m() {
        return this.f10084e;
    }

    public final Boolean n() {
        return this.f10081b;
    }

    public final boolean o() {
        return this.f10087h;
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void putAppEnvironmentValue(String str, String str2) {
        this.f10085f.put(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void setDataSendingEnabled(boolean z4) {
        Boolean valueOf = Boolean.valueOf(z4);
        this.f10084e = valueOf;
        C0708vi c0708vi = this.f10091l;
        if (c0708vi != null) {
            c0708vi.a(this.f10081b, valueOf, this.f10082c, this.f10083d);
        }
    }

    @Override // io.appmetrica.analytics.impl.Ic
    public final void setUserProfileID(String str) {
        this.f10088i = str;
    }
}
