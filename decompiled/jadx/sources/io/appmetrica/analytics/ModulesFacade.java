package io.appmetrica.analytics;

import android.content.Context;
import io.appmetrica.analytics.impl.AbstractC0484mi;
import io.appmetrica.analytics.impl.C0301fd;
import io.appmetrica.analytics.impl.C0353hd;
import io.appmetrica.analytics.impl.C0379id;
import io.appmetrica.analytics.impl.C0404jd;
import io.appmetrica.analytics.impl.C0429kd;
import io.appmetrica.analytics.impl.C0454ld;
import io.appmetrica.analytics.impl.C0479md;
import io.appmetrica.analytics.impl.C0504nd;
import io.appmetrica.analytics.impl.C0790z0;

/* loaded from: classes4.dex */
public final class ModulesFacade {
    public static final int EXTERNAL_ATTRIBUTION_ADJUST = 2;
    public static final int EXTERNAL_ATTRIBUTION_AIRBRIDGE = 5;
    public static final int EXTERNAL_ATTRIBUTION_APPSFLYER = 1;
    public static final int EXTERNAL_ATTRIBUTION_KOCHAVA = 3;
    public static final int EXTERNAL_ATTRIBUTION_SINGULAR = 6;
    public static final int EXTERNAL_ATTRIBUTION_TENJIN = 4;
    private static C0504nd a = new C0504nd();

    public static IModuleReporter getModuleReporter(Context context, String str) {
        C0504nd c0504nd = a;
        C0301fd c0301fd = c0504nd.f11717b;
        c0301fd.f11292b.a(context);
        c0301fd.f11294d.a(str);
        c0504nd.f11718c.a.a(context.getApplicationContext().getApplicationContext());
        return AbstractC0484mi.a.a(context.getApplicationContext(), str);
    }

    public static boolean isActivatedForApp() {
        C0504nd c0504nd = a;
        c0504nd.f11717b.getClass();
        c0504nd.f11718c.getClass();
        c0504nd.a.getClass();
        return C0790z0.a();
    }

    public static void reportAdRevenue(AdRevenue adRevenue) {
        reportAdRevenue(adRevenue, Boolean.TRUE);
    }

    public static void reportAdRevenue(AdRevenue adRevenue, Boolean bool) {
        C0504nd c0504nd = a;
        boolean booleanValue = bool.booleanValue();
        c0504nd.f11717b.getClass();
        c0504nd.f11718c.getClass();
        c0504nd.f11719d.execute(new C0353hd(c0504nd, adRevenue, booleanValue));
    }

    public static void reportEvent(ModuleEvent moduleEvent) {
        C0504nd c0504nd = a;
        c0504nd.f11717b.a.a(null);
        c0504nd.f11718c.getClass();
        c0504nd.f11719d.execute(new C0379id(c0504nd, moduleEvent));
    }

    public static void reportExternalAttribution(int i4, String str) {
        C0504nd c0504nd = a;
        c0504nd.f11717b.getClass();
        c0504nd.f11718c.getClass();
        c0504nd.f11719d.execute(new C0404jd(c0504nd, i4, str));
    }

    public static void sendEventsBuffer() {
        C0504nd c0504nd = a;
        c0504nd.f11717b.getClass();
        c0504nd.f11718c.getClass();
        AppMetrica.sendEventsBuffer();
    }

    public static void setAdvIdentifiersTracking(boolean z4) {
        C0504nd c0504nd = a;
        c0504nd.f11717b.getClass();
        c0504nd.f11718c.getClass();
        c0504nd.f11719d.execute(new C0429kd(c0504nd, z4));
    }

    public static void setProxy(C0504nd c0504nd) {
        a = c0504nd;
    }

    public static void setSessionExtra(String str, byte[] bArr) {
        C0504nd c0504nd = a;
        c0504nd.f11717b.f11293c.a(str);
        c0504nd.f11718c.getClass();
        c0504nd.f11719d.execute(new C0454ld(c0504nd, str, bArr));
    }

    public static void subscribeForAutoCollectedData(Context context, String str) {
        C0504nd c0504nd = a;
        C0301fd c0301fd = c0504nd.f11717b;
        c0301fd.f11292b.a(context);
        c0301fd.f11294d.a(str);
        c0504nd.f11718c.a.a(context.getApplicationContext());
        c0504nd.f11719d.execute(new C0479md(str));
    }
}
