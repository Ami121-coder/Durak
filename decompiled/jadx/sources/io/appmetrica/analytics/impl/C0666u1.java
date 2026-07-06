package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.IdentifiersResult;
import io.appmetrica.analytics.internal.js.AppMetricaInitializerJsInterface;
import io.appmetrica.analytics.internal.js.AppMetricaJsInterface;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.u1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0666u1 {
    public final C0790z0 a;

    /* renamed from: b, reason: collision with root package name */
    public final Go f12019b;

    /* renamed from: c, reason: collision with root package name */
    public final C0509ni f12020c;

    /* renamed from: d, reason: collision with root package name */
    public final E7 f12021d;

    /* renamed from: e, reason: collision with root package name */
    public final C0335gl f12022e;

    /* renamed from: f, reason: collision with root package name */
    public final B2 f12023f;

    /* renamed from: g, reason: collision with root package name */
    public final C0311fn f12024g;

    /* renamed from: h, reason: collision with root package name */
    public final Vk f12025h;

    public C0666u1() {
        this(C0215c4.l().d(), new Go());
    }

    public C0666u1(C0790z0 c0790z0, B2 b2, C0335gl c0335gl, Go go, C0311fn c0311fn, C0509ni c0509ni, E7 e7, Vk vk) {
        this.a = c0790z0;
        this.f12019b = go;
        this.f12020c = c0509ni;
        this.f12021d = e7;
        this.f12023f = b2;
        this.f12024g = c0311fn;
        this.f12022e = c0335gl;
        this.f12025h = vk;
    }

    public C0666u1(C0790z0 c0790z0, Go go) {
        this(c0790z0, new B2(c0790z0), new C0335gl(c0790z0), go, new C0311fn(c0790z0, go), C0509ni.a(), C0215c4.l().j(), C0215c4.l().o());
    }

    public static Ja a(C0666u1 c0666u1) {
        return c0666u1.d().a;
    }

    public static /* synthetic */ void a(Object[] objArr) {
        ModuleAdRevenueProcessor b2 = C0215c4.l().m().b();
        if (b2 != null) {
            b2.process(objArr);
        }
    }

    public static IHandlerExecutor c() {
        return C0215c4.l().f11002c.a();
    }

    public final Sa a(Context context, String str) {
        B2 b2 = this.f12023f;
        b2.f9960f.a(context);
        b2.f9965k.a(str);
        C0311fn c0311fn = this.f12024g;
        c0311fn.f11314e.a(context.getApplicationContext());
        return this.f12020c.a(context.getApplicationContext(), str);
    }

    public final IdentifiersResult a(Context context) {
        this.f12023f.f9960f.a(context);
        C0311fn c0311fn = this.f12024g;
        Context applicationContext = context.getApplicationContext();
        c0311fn.f11314e.a(applicationContext);
        c0311fn.f11315f.a(applicationContext);
        return C0215c4.l().a(context.getApplicationContext()).a();
    }

    public final void a() {
        this.f12023f.getClass();
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0367i1(this));
    }

    public final void a(Activity activity) {
        this.f12023f.a.a(null);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0492n1(this, activity));
    }

    public final void a(Application application) {
        this.f12023f.f9959e.a(application);
        this.f12024g.f11312c.a(application);
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.tq
            @Override // java.lang.Runnable
            public final void run() {
                C0666u1.this.e();
            }
        });
    }

    public final void a(final Context context, final AppMetricaConfig appMetricaConfig) {
        B2 b2 = this.f12023f;
        b2.f9960f.a(context);
        b2.f9956b.a(appMetricaConfig);
        C0311fn c0311fn = this.f12024g;
        Context applicationContext = context.getApplicationContext();
        c0311fn.f11314e.a(applicationContext);
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(appMetricaConfig.apiKey);
        if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.sessionsAutoTrackingEnabled, Boolean.TRUE)).booleanValue()) {
            orCreatePublicLogger.info(com.google.android.play.core.common.Application.s("﵁"), new Object[0]);
            c0311fn.f11313d.a();
        } else {
            orCreatePublicLogger.info(com.google.android.play.core.common.Application.s("﵂"), new Object[0]);
        }
        c0311fn.a.getClass();
        C0765y0 a = C0765y0.a(applicationContext);
        a.f12200d.a(appMetricaConfig, a);
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.sq
            @Override // java.lang.Runnable
            public final void run() {
                C0666u1.this.b(context, appMetricaConfig);
            }
        });
        this.a.getClass();
        C0790z0.b();
    }

    public final void a(Context context, ReporterConfig reporterConfig) {
        B2 b2 = this.f12023f;
        b2.f9960f.a(context);
        b2.f9962h.a(reporterConfig);
        C0311fn c0311fn = this.f12024g;
        c0311fn.f11314e.a(context.getApplicationContext());
        C0509ni c0509ni = this.f12020c;
        Context applicationContext = context.getApplicationContext();
        if (((C0306fi) c0509ni.a.get(reporterConfig.apiKey)) == null) {
            synchronized (c0509ni.a) {
                try {
                    if (((C0306fi) c0509ni.a.get(reporterConfig.apiKey)) == null) {
                        String str = reporterConfig.apiKey;
                        IHandlerExecutor a = C0215c4.l().f11002c.a();
                        c0509ni.f11731b.getClass();
                        if (C0765y0.f12195e == null) {
                            ((A9) a).f9925b.post(new RunnableC0459li(c0509ni, applicationContext));
                        }
                        C0306fi c0306fi = new C0306fi(applicationContext.getApplicationContext(), str, new C0790z0());
                        c0509ni.a.put(str, c0306fi);
                        c0306fi.a(reporterConfig);
                    }
                } finally {
                }
            }
        }
    }

    public final void a(Context context, StartupParamsCallback startupParamsCallback, List<String> list) {
        B2 b2 = this.f12023f;
        b2.f9960f.a(context);
        b2.f9970p.a(startupParamsCallback);
        C0311fn c0311fn = this.f12024g;
        c0311fn.f11314e.a(context.getApplicationContext());
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0392j1(this, context, startupParamsCallback, list));
    }

    public final void a(Intent intent) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9958d.a(intent);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new O0(this, intent));
    }

    public final void a(Location location) {
        this.f12023f.getClass();
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new Q0(this, location));
    }

    public final void a(WebView webView) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9967m.a(webView);
        Go go = this.f12024g.f11311b;
        go.getClass();
        try {
            if (webView.getSettings().getJavaScriptEnabled()) {
                webView.addJavascriptInterface(new AppMetricaJsInterface(this), com.google.android.play.core.common.Application.s("﵃"));
                webView.addJavascriptInterface(new AppMetricaInitializerJsInterface(this), com.google.android.play.core.common.Application.s("﵄"));
                Do r4 = new Do();
                synchronized (go) {
                    try {
                        PublicLogger publicLogger = go.f10167b;
                        if (publicLogger == null) {
                            go.a.add(r4);
                        } else {
                            r4.consume(publicLogger);
                        }
                    } finally {
                    }
                }
            } else {
                go.a(new Eo());
            }
        } catch (Throwable th) {
            go.a(new Fo(th));
        }
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0238d1(this));
    }

    public final void a(AdRevenue adRevenue) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9979y.a(adRevenue);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new Y0(this, adRevenue));
    }

    public final void a(AnrListener anrListener) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9971q.a(anrListener);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0417k1(this, anrListener));
    }

    public final void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9961g.a(deferredDeeplinkListener);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0186b1(this, deferredDeeplinkListener));
    }

    public final void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9961g.a(deferredDeeplinkParametersListener);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0160a1(this, deferredDeeplinkParametersListener));
    }

    public final void a(ExternalAttribution externalAttribution) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9972r.a(externalAttribution);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0442l1(this, externalAttribution));
    }

    public final void a(Revenue revenue) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9978x.a(revenue);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new X0(this, revenue));
    }

    public final void a(ECommerceEvent eCommerceEvent) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9980z.a(eCommerceEvent);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new Z0(this, eCommerceEvent));
    }

    public final void a(UserProfile userProfile) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9977w.a(userProfile);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new V0(this, userProfile));
    }

    public final void a(String str) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9963i.a(str);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new N0(this, str));
    }

    public final void a(String str, String str2) {
        this.f12023f.getClass();
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0315g1(this, str, str2));
    }

    public final void a(String str, String str2, Throwable th) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9975u.a(str);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0616s1(this, str, str2, th));
    }

    public final void a(String str, Throwable th) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9974t.a(str);
        this.f12024g.getClass();
        if (th == null) {
            th = new O1();
            th.fillInStackTrace();
        }
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0591r1(this, str, th));
    }

    public final void a(String str, Map<String, Object> map) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9973s.a(str);
        this.f12024g.getClass();
        List listFromMap = CollectionUtils.getListFromMap(map);
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0567q1(this, str, listFromMap));
    }

    public final void a(Throwable th) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9976v.a(th);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0641t1(this, th));
    }

    public final void a(Map<Thread, StackTraceElement[]> map) {
        this.f12023f.A.a(map);
        this.f12024g.getClass();
        List listFromMap = CollectionUtils.getListFromMap(map);
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0467m1(this, listFromMap));
    }

    public final void a(boolean z4) {
        this.f12023f.getClass();
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new S0(this, z4));
    }

    public final String b() {
        this.a.getClass();
        C0765y0 c0765y0 = C0765y0.f12195e;
        if (c0765y0 == null) {
            return null;
        }
        return c0765y0.f().e();
    }

    public final void b(Activity activity) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9957c.a(activity);
        this.f12024g.getClass();
        Intent a = C0311fn.a(activity);
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new M0(this, a));
    }

    public final void b(Context context) {
        this.f12023f.f9960f.a(context);
        this.f12024g.f11314e.a(context);
        this.a.getClass();
        C0765y0.a(context);
    }

    public final void b(Context context, AppMetricaConfig appMetricaConfig) {
        C0790z0 c0790z0 = this.a;
        Context applicationContext = context.getApplicationContext();
        c0790z0.getClass();
        C0765y0 a = C0765y0.a(applicationContext);
        a.f().b(this.f12021d.a(appMetricaConfig));
        Context context2 = a.a;
        ((A9) C0215c4.l().f11002c.a()).execute(new RunnableC0741x1(context2));
    }

    public final void b(String str) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9973s.a(str);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0517o1(this, str));
    }

    public final void b(String str, String str2) {
        this.f12023f.f9966l.a(str);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0212c1(this, str, str2));
    }

    public final void b(boolean z4) {
        this.f12023f.getClass();
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new T0(this, z4));
    }

    public final void b(final Object... objArr) {
        this.f12023f.a.a(null);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.uq
            @Override // java.lang.Runnable
            public final void run() {
                C0666u1.a(objArr);
            }
        });
    }

    public final void c(Activity activity) {
        this.f12023f.a.a(null);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0341h1(this, activity));
    }

    public final void c(String str) {
        if (this.f12022e.a((Void) null).a && this.f12023f.f9968n.a(str).a) {
            this.f12024g.getClass();
            IHandlerExecutor c2 = c();
            ((A9) c2).f9925b.post(new RunnableC0289f1(this, str));
        }
    }

    public final void c(String str, String str2) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9973s.a(str);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new RunnableC0542p1(this, str, str2));
    }

    public final void c(boolean z4) {
        this.f12023f.getClass();
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new R0(this, z4));
    }

    public final C0428kc d() {
        this.a.getClass();
        return C0765y0.f12195e.f().i();
    }

    public final void d(String str) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        b2.f9964j.a(str);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new P0(this, str));
    }

    public final void d(String str, String str2) {
        B2 b2 = this.f12023f;
        b2.a.a(null);
        if (b2.f9969o.a(str).a) {
            this.f12024g.getClass();
            IHandlerExecutor c2 = c();
            ((A9) c2).f9925b.post(new RunnableC0263e1(this, str, str2));
        }
    }

    public final void e() {
        d().a.a(this.f12025h.a());
    }

    public final void e(String str) {
        this.f12023f.getClass();
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new U0(this, str));
    }

    public final void f() {
        this.f12023f.a.a(null);
        this.f12024g.getClass();
        IHandlerExecutor c2 = c();
        ((A9) c2).f9925b.post(new W0(this));
    }
}
