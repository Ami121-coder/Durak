package io.appmetrica.analytics;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.impl.C0159a0;
import io.appmetrica.analytics.impl.C0185b0;
import io.appmetrica.analytics.impl.C0215c4;
import io.appmetrica.analytics.impl.Cb;
import io.appmetrica.analytics.impl.Db;
import io.appmetrica.analytics.impl.F0;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;

/* loaded from: classes4.dex */
public class AppMetricaLibraryAdapter {
    private static F0 a = new F0();

    public static void activate(Context context) {
        F0 f02 = a;
        if (!f02.a.a.a(context).a) {
            ImportantLogger.INSTANCE.info(Application.s("\uf469"), Application.s("\uf46a"), new Object[0]);
        } else {
            Db db = f02.f10107b;
            Context applicationContext = context.getApplicationContext();
            db.getClass();
            C0215c4.l().f11006g.a(applicationContext);
            C0215c4.l().b().a(applicationContext, AppMetricaLibraryAdapterConfig.newConfigBuilder().build());
        }
    }

    public static void activate(Context context, AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        F0 f02 = a;
        Cb cb = f02.a;
        if (!cb.a.a(context).a || !cb.f10034b.a(appMetricaLibraryAdapterConfig).a) {
            ImportantLogger.INSTANCE.info(Application.s("\uf469"), Application.s("\uf46b"), new Object[0]);
        } else {
            Db db = f02.f10107b;
            Context applicationContext = context.getApplicationContext();
            db.getClass();
            C0215c4.l().f11006g.a(applicationContext);
            C0215c4.l().b().a(applicationContext, appMetricaLibraryAdapterConfig);
        }
    }

    public static void reportEvent(String str, String str2, String str3) {
        a.a(str, str2, str3);
    }

    public static void setAdvIdentifiersTracking(boolean z4) {
        F0 f02 = a;
        if (f02.a.f10035c.a((Void) null).a) {
            f02.f10107b.getClass();
            ModulesFacade.setAdvIdentifiersTracking(z4);
        }
    }

    public static void setProxy(F0 f02) {
        a = f02;
    }

    public static void subscribeForAutoCollectedData(Context context, String str) {
        F0 f02 = a;
        f02.getClass();
        ImportantLogger.INSTANCE.info(Application.s("\uf469"), Application.s("\uf46c") + ApiKeyUtils.createPartialApiKey(str), new Object[0]);
        Cb cb = f02.a;
        if (cb.f10039g.a(str).a && cb.a.a(context).a) {
            f02.f10107b.getClass();
            C0215c4.l().f11006g.a(context);
            C0185b0 b2 = C0215c4.l().b();
            b2.f10955c.a().executeDelayed(new C0159a0(b2, context), b2.f10956d);
            ModulesFacade.subscribeForAutoCollectedData(context, str);
        }
    }
}
