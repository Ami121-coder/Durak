package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class C0 implements Da {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final Ca f10007b;

    /* renamed from: c, reason: collision with root package name */
    public final Ue f10008c;

    /* renamed from: d, reason: collision with root package name */
    public final Nl f10009d;

    /* renamed from: e, reason: collision with root package name */
    public final C0381ig f10010e;

    /* renamed from: f, reason: collision with root package name */
    public final Af f10011f;

    /* renamed from: g, reason: collision with root package name */
    public final C0383ii f10012g;

    /* renamed from: h, reason: collision with root package name */
    public final C0708vi f10013h;

    /* renamed from: i, reason: collision with root package name */
    public final E7 f10014i;

    /* renamed from: j, reason: collision with root package name */
    public final Vk f10015j;

    /* renamed from: k, reason: collision with root package name */
    public volatile C0428kc f10016k;

    /* renamed from: l, reason: collision with root package name */
    public final C0466m0 f10017l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10018m;

    public C0(Context context, Ca ca) {
        this.a = context;
        this.f10007b = ca;
        Ue b2 = C0215c4.l().b(context);
        this.f10008c = b2;
        ArrayList a = C0628sd.a();
        C0215c4 l4 = C0215c4.l();
        l4.m().a(new L3(context));
        D0.a(context).a(a);
        Af a3 = D0.a(context, D0.a(ca.b(), this));
        this.f10011f = a3;
        E7 j2 = l4.j();
        this.f10014i = j2;
        C0708vi a5 = D0.a(a3, context, ca.getDefaultExecutor());
        this.f10013h = a5;
        j2.a(a5);
        Nl a6 = D0.a(context, a5, b2, ca.b());
        this.f10009d = a6;
        a5.a(a6);
        this.f10010e = D0.a(a5, b2, ca.b());
        this.f10012g = D0.a(context, a3, a5, ca.b(), a6);
        this.f10015j = l4.o();
        this.f10017l = new C0466m0(b2);
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ua
    public final Ta a() {
        return this.f10012g;
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.B6
    public final void a(int i4, Bundle bundle) {
        this.f10009d.b(bundle, null);
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ic
    public final void a(Location location) {
        j().a(location);
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final void a(AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        Boolean bool;
        C0466m0 c0466m0 = this.f10017l;
        C0715w0 c0715w0 = c0466m0.f11639b;
        c0715w0.getClass();
        AppMetricaConfig.Builder newConfigBuilder = AppMetricaConfig.newConfigBuilder(Application.s("\uf6f7"));
        if (c0715w0.a.b() && kotlin.jvm.internal.p.e(c0715w0.f12119b.a, Boolean.TRUE)) {
            newConfigBuilder.handleFirstActivationAsUpdate(true);
        }
        Boolean bool2 = appMetricaLibraryAdapterConfig.advIdentifiersTracking;
        if (bool2 == null) {
            bool2 = Boolean.FALSE;
        }
        newConfigBuilder.withAdvIdentifiersTracking(bool2.booleanValue());
        AppMetricaConfig build = newConfigBuilder.build();
        AppMetricaConfig.Builder f4 = c0466m0.a.f();
        if (f4 != null) {
            if (f4.build().advIdentifiersTracking == null && (bool = build.advIdentifiersTracking) != null) {
                f4.withAdvIdentifiersTracking(bool.booleanValue());
            }
            build = f4.build();
        }
        PublicLogger mainPublicOrAnonymousLogger = LoggerStorage.getMainPublicOrAnonymousLogger();
        if (a(mainPublicOrAnonymousLogger, build, new B0(this, build, mainPublicOrAnonymousLogger), false)) {
            ImportantLogger.INSTANCE.info(Application.s("\uf6f8"), Application.s("\uf6f9"), new Object[0]);
        }
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        this.f10010e.a(deferredDeeplinkListener);
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        this.f10010e.a(deferredDeeplinkParametersListener);
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final void a(ReporterConfig reporterConfig) {
        this.f10012g.a(reporterConfig);
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final void a(StartupParamsCallback startupParamsCallback, List<String> list) {
        this.f10009d.a(startupParamsCallback, list, AbstractC0351hb.c(this.f10011f.a.getAsString(Application.s("\uf6fa"))));
    }

    public final void a(PublicLogger publicLogger, AppMetricaConfig appMetricaConfig, boolean z4) {
        Boolean bool = appMetricaConfig.logs;
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            publicLogger.setEnabled(true);
            PublicLogger.Companion.getAnonymousInstance().setEnabled(true);
        } else {
            publicLogger.setEnabled(false);
            PublicLogger.Companion.getAnonymousInstance().setEnabled(false);
        }
        if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.crashReporting, bool2)).booleanValue()) {
            this.f10007b.d().a(this.a, appMetricaConfig, this);
            this.f10007b.d().b();
            publicLogger.info(Application.s("\uf6fb"), new Object[0]);
        } else {
            this.f10007b.d().a();
            publicLogger.info(Application.s("\uf6fc"), new Object[0]);
        }
        if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.sessionsAutoTrackingEnabled, bool2)).booleanValue()) {
            this.f10015j.a();
        } else {
            Vk vk = this.f10015j;
            synchronized (vk) {
                if (vk.f10722g) {
                    vk.a.unregisterListener(vk.f10718c, ActivityEvent.RESUMED);
                    vk.a.unregisterListener(vk.f10719d, ActivityEvent.PAUSED);
                    vk.f10722g = false;
                }
            }
        }
        this.f10011f.d(appMetricaConfig);
        Nl nl = this.f10009d;
        nl.f10417e = publicLogger;
        nl.b(appMetricaConfig.customHosts);
        Nl nl2 = this.f10009d;
        Object obj = appMetricaConfig.additionalConfig.get(Application.s("\uf6fd"));
        nl2.a(obj instanceof Map ? (Map) obj : null);
        String str = (String) appMetricaConfig.additionalConfig.get(Application.s("\uf6fe"));
        this.f10009d.a(str);
        if (str != null) {
            this.f10009d.b(Application.s("\uf6ff"));
        }
        this.f10013h.a(appMetricaConfig.locationTracking, appMetricaConfig.dataSendingEnabled, appMetricaConfig.advIdentifiersTracking, Boolean.valueOf(z4));
        this.f10009d.i();
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ic
    public final void a(String str) {
        j().a(str);
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ic
    public final void a(String str, String str2) {
        j().a(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ic
    public final void a(boolean z4) {
        j().a(z4);
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ic
    public final void a(boolean z4, boolean z5) {
        j().a(z4, z5);
    }

    public final boolean a(PublicLogger publicLogger, AppMetricaConfig appMetricaConfig, InterfaceC0752xc interfaceC0752xc, boolean z4) {
        if (this.f10016k != null) {
            interfaceC0752xc.a();
            return false;
        }
        a(publicLogger, appMetricaConfig, z4);
        this.f10010e.a();
        C0378ic a = interfaceC0752xc.a();
        C0797z7 c0797z7 = new C0797z7(a);
        C0428kc c0428kc = new C0428kc(a, c0797z7);
        this.f10007b.c().a(c0797z7);
        this.f10016k = c0428kc;
        C0496n5 c0496n5 = this.f10015j.f10717b;
        synchronized (c0496n5) {
            try {
                c0496n5.a = a;
                Iterator it = c0496n5.f11691b.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0173ae) it.next()).consume(a);
                }
                c0496n5.f11691b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final void b(AppMetricaConfig appMetricaConfig) {
        boolean z4;
        PublicLogger orCreateMainPublicLogger = LoggerStorage.getOrCreateMainPublicLogger(appMetricaConfig.apiKey);
        boolean a = a(orCreateMainPublicLogger, appMetricaConfig, new A0(this, appMetricaConfig, orCreateMainPublicLogger), true);
        if (a || this.f10018m) {
            z4 = false;
        } else {
            a(orCreateMainPublicLogger, appMetricaConfig, true);
            z4 = true;
        }
        if (a || z4) {
            this.f10008c.a(appMetricaConfig);
        } else {
            orCreateMainPublicLogger.warning(Application.s("\uf700"), new Object[0]);
        }
        String s4 = Application.s("\uf6f8");
        if (a) {
            ImportantLogger.INSTANCE.info(s4, Application.s("\uf701") + ApiKeyUtils.createPartialApiKey(appMetricaConfig.apiKey), new Object[0]);
        }
        if (z4) {
            ImportantLogger.INSTANCE.info(s4, Application.s("\uf702") + ApiKeyUtils.createPartialApiKey(appMetricaConfig.apiKey), new Object[0]);
        }
        this.f10018m = true;
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final Sa c(ReporterConfig reporterConfig) {
        return this.f10012g.b(reporterConfig);
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ic
    public final void clearAppEnvironment() {
        j().clearAppEnvironment();
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final Y9 d() {
        return this.f10009d.e();
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final String e() {
        return this.f10009d.d();
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final Map<String, String> g() {
        return this.f10009d.b();
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final AdvIdentifiersResult h() {
        return this.f10009d.a();
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final C0428kc i() {
        return this.f10016k;
    }

    public final Ja j() {
        C0428kc c0428kc = this.f10016k;
        kotlin.jvm.internal.p.f(c0428kc);
        return c0428kc.a;
    }

    public final C0383ii k() {
        return this.f10012g;
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ic
    public final void putAppEnvironmentValue(String str, String str2) {
        j().putAppEnvironmentValue(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ic
    public final void setDataSendingEnabled(boolean z4) {
        j().setDataSendingEnabled(z4);
    }

    @Override // io.appmetrica.analytics.impl.Da, io.appmetrica.analytics.impl.Ic
    public final void setUserProfileID(String str) {
        j().setUserProfileID(str);
    }
}
