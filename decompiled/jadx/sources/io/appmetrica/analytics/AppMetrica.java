package io.appmetrica.analytics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.impl.AbstractC0691v1;
import io.appmetrica.analytics.impl.C0666u1;
import io.appmetrica.analytics.impl.K0;
import io.appmetrica.analytics.plugins.AppMetricaPlugins;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class AppMetrica {
    public static void activate(Context context, AppMetricaConfig appMetricaConfig) {
        AbstractC0691v1.a.a(context, appMetricaConfig);
    }

    public static void activateReporter(Context context, ReporterConfig reporterConfig) {
        AbstractC0691v1.a.a(context, reporterConfig);
    }

    public static void clearAppEnvironment() {
        AbstractC0691v1.a.a();
    }

    public static void enableActivityAutoTracking(Application application) {
        AbstractC0691v1.a.a(application);
    }

    public static String getDeviceId(Context context) {
        return AbstractC0691v1.a.b();
    }

    public static int getLibraryApiLevel() {
        return 116;
    }

    public static String getLibraryVersion() {
        return com.google.android.play.core.common.Application.s("\uf445");
    }

    public static AppMetricaPlugins getPluginExtension() {
        return K0.a;
    }

    public static IReporter getReporter(Context context, String str) {
        return AbstractC0691v1.a.a(context, str);
    }

    public static String getUuid(Context context) {
        return AbstractC0691v1.a.a(context).id;
    }

    public static void initWebViewReporting(WebView webView) {
        AbstractC0691v1.a.a(webView);
    }

    public static void pauseSession(Activity activity) {
        AbstractC0691v1.a.a(activity);
    }

    public static void putAppEnvironmentValue(String str, String str2) {
        AbstractC0691v1.a.a(str, str2);
    }

    public static void putErrorEnvironmentValue(String str, String str2) {
        AbstractC0691v1.a.b(str, str2);
    }

    public static void registerAnrListener(AnrListener anrListener) {
        AbstractC0691v1.a.a(anrListener);
    }

    public static void reportAdRevenue(AdRevenue adRevenue) {
        AbstractC0691v1.a.a(adRevenue);
    }

    public static void reportAnr(Map<Thread, StackTraceElement[]> map) {
        AbstractC0691v1.a.a(map);
    }

    public static void reportAppOpen(Activity activity) {
        AbstractC0691v1.a.b(activity);
    }

    public static void reportAppOpen(Intent intent) {
        AbstractC0691v1.a.a(intent);
    }

    public static void reportAppOpen(String str) {
        AbstractC0691v1.a.a(str);
    }

    public static void reportECommerce(ECommerceEvent eCommerceEvent) {
        AbstractC0691v1.a.a(eCommerceEvent);
    }

    public static void reportError(String str, String str2) {
        AbstractC0691v1.a.a(str, str2, (Throwable) null);
    }

    public static void reportError(String str, String str2, Throwable th) {
        AbstractC0691v1.a.a(str, str2, th);
    }

    public static void reportError(String str, Throwable th) {
        AbstractC0691v1.a.a(str, th);
    }

    public static void reportEvent(String str) {
        AbstractC0691v1.a.b(str);
    }

    public static void reportEvent(String str, String str2) {
        AbstractC0691v1.a.c(str, str2);
    }

    public static void reportEvent(String str, Map<String, Object> map) {
        AbstractC0691v1.a.a(str, map);
    }

    public static void reportExternalAdRevenue(Object... objArr) {
        AbstractC0691v1.a.b(objArr);
    }

    public static void reportExternalAttribution(ExternalAttribution externalAttribution) {
        AbstractC0691v1.a.a(externalAttribution);
    }

    public static void reportReferralUrl(String str) {
        AbstractC0691v1.a.d(str);
    }

    public static void reportRevenue(Revenue revenue) {
        AbstractC0691v1.a.a(revenue);
    }

    public static void reportUnhandledException(Throwable th) {
        AbstractC0691v1.a.a(th);
    }

    public static void reportUserProfile(UserProfile userProfile) {
        AbstractC0691v1.a.a(userProfile);
    }

    public static void requestDeferredDeeplink(DeferredDeeplinkListener deferredDeeplinkListener) {
        AbstractC0691v1.a.a(deferredDeeplinkListener);
    }

    public static void requestDeferredDeeplinkParameters(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        AbstractC0691v1.a.a(deferredDeeplinkParametersListener);
    }

    public static void requestStartupParams(Context context, StartupParamsCallback startupParamsCallback, List<String> list) {
        C0666u1 c0666u1 = AbstractC0691v1.a;
        if (list.isEmpty()) {
            list = Arrays.asList(com.google.android.play.core.common.Application.s("\uf448"), com.google.android.play.core.common.Application.s("\uf446"), com.google.android.play.core.common.Application.s("\uf447"));
        }
        c0666u1.a(context, startupParamsCallback, list);
    }

    public static void resumeSession(Activity activity) {
        AbstractC0691v1.a.c(activity);
    }

    public static void sendEventsBuffer() {
        AbstractC0691v1.a.f();
    }

    public static void setAdvIdentifiersTracking(boolean z4) {
        AbstractC0691v1.a.a(z4);
    }

    public static void setDataSendingEnabled(boolean z4) {
        AbstractC0691v1.a.b(z4);
    }

    public static void setLocation(Location location) {
        AbstractC0691v1.a.a(location);
    }

    public static void setLocationTracking(boolean z4) {
        AbstractC0691v1.a.c(z4);
    }

    public static void setUserProfileID(String str) {
        AbstractC0691v1.a.e(str);
    }
}
