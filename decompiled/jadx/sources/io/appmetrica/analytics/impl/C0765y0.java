package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* renamed from: io.appmetrica.analytics.impl.y0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0765y0 implements Ua {

    /* renamed from: e, reason: collision with root package name */
    public static volatile C0765y0 f12195e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile boolean f12196f;

    /* renamed from: g, reason: collision with root package name */
    public static volatile boolean f12197g;
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final C0590r0 f12198b;

    /* renamed from: c, reason: collision with root package name */
    public final FutureTask f12199c;

    /* renamed from: d, reason: collision with root package name */
    public final Ca f12200d;

    public C0765y0(Context context) {
        this.a = context;
        C0590r0 c2 = C0215c4.l().c();
        this.f12198b = c2;
        this.f12200d = c2.a(context, C0215c4.l().g());
        this.f12199c = new FutureTask(new Callable() { // from class: io.appmetrica.analytics.impl.dr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0765y0.this.p();
            }
        });
    }

    public static C0765y0 a(Context context) {
        C0765y0 c0765y0 = f12195e;
        if (c0765y0 == null) {
            synchronized (C0765y0.class) {
                try {
                    c0765y0 = f12195e;
                    if (c0765y0 == null) {
                        c0765y0 = new C0765y0(context);
                        c0765y0.j();
                        C0215c4.l().f11002c.a().execute(new RunnableC0740x0(c0765y0));
                        f12195e = c0765y0;
                    }
                } finally {
                }
            }
        }
        return c0765y0;
    }

    public static void a(Location location) {
        c().a(location);
    }

    public static synchronized void a(C0765y0 c0765y0) {
        synchronized (C0765y0.class) {
            f12195e = c0765y0;
        }
    }

    public static void a(String str) {
        c().a(str);
    }

    public static void a(String str, String str2) {
        c().a(str, str2);
    }

    public static void a(boolean z4) {
        c().a(z4);
    }

    public static void b(boolean z4) {
        c().a(z4, true);
    }

    public static Ic c() {
        return m() ? f12195e.f() : C0215c4.l().f11001b;
    }

    public static void clearAppEnvironment() {
        c().clearAppEnvironment();
    }

    public static synchronized boolean k() {
        boolean z4;
        synchronized (C0765y0.class) {
            z4 = f12196f;
        }
        return z4;
    }

    public static boolean l() {
        return f12197g;
    }

    public static synchronized boolean m() {
        boolean z4;
        synchronized (C0765y0.class) {
            C0765y0 c0765y0 = f12195e;
            if (c0765y0 != null && c0765y0.f12199c.isDone()) {
                z4 = c0765y0.f().i() != null;
            }
        }
        return z4;
    }

    public static synchronized void n() {
        synchronized (C0765y0.class) {
            f12195e = null;
            f12196f = false;
            f12197g = false;
        }
    }

    public static void putAppEnvironmentValue(String str, String str2) {
        c().putAppEnvironmentValue(str, str2);
    }

    public static synchronized void q() {
        synchronized (C0765y0.class) {
            f12196f = true;
        }
    }

    public static void r() {
        f12197g = true;
    }

    public static C0765y0 s() {
        return f12195e;
    }

    public static void setDataSendingEnabled(boolean z4) {
        c().setDataSendingEnabled(z4);
    }

    public static void setUserProfileID(String str) {
        c().setUserProfileID(str);
    }

    @Override // io.appmetrica.analytics.impl.Ua
    public final Ta a() {
        return f().a();
    }

    public final void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        f().a(deferredDeeplinkListener);
    }

    public final void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        f().a(deferredDeeplinkParametersListener);
    }

    public final void a(ReporterConfig reporterConfig) {
        f().a(reporterConfig);
    }

    public final void a(StartupParamsCallback startupParamsCallback, List<String> list) {
        f().a(startupParamsCallback, list);
    }

    public final C0292f4 b() {
        return this.f12200d.a();
    }

    public final void b(AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        f().a(appMetricaLibraryAdapterConfig);
        C0215c4.l().f11002c.a().execute(new RunnableC0741x1(this.a));
    }

    public final Sa c(ReporterConfig reporterConfig) {
        return f().c(reporterConfig);
    }

    public final void c(AppMetricaConfig appMetricaConfig) {
        this.f12200d.a(appMetricaConfig, this);
    }

    public final Y9 d() {
        return f().d();
    }

    public final void d(AppMetricaConfig appMetricaConfig) {
        f().b(appMetricaConfig);
        C0215c4.l().f11002c.a().execute(new RunnableC0741x1(this.a));
    }

    public final String e() {
        return f().e();
    }

    public final Da f() {
        try {
            return (Da) this.f12199c.get();
        } catch (Exception e4) {
            throw new RuntimeException(e4);
        }
    }

    public final Map<String, String> g() {
        return f().g();
    }

    public final AdvIdentifiersResult h() {
        return f().h();
    }

    public final C0428kc i() {
        return f().i();
    }

    public final void j() {
        S3 s32 = C0215c4.l().f11002c;
        Runnable runnable = new Runnable() { // from class: io.appmetrica.analytics.impl.cr
            @Override // java.lang.Runnable
            public final void run() {
                C0765y0.this.o();
            }
        };
        s32.a.getClass();
        new InterruptionSafeThread(runnable, Application.s("\ufddc") + Application.s("\ufddd") + ThreadFactoryC0803zd.a.incrementAndGet()).start();
    }

    public final void o() {
        C0215c4.l().f11017r.a(this.a);
        new W3(this.a).a(this.a);
        C0215c4.l().a(this.a).a();
        this.f12199c.run();
    }

    public final Da p() {
        Da da;
        C0590r0 c0590r0 = this.f12198b;
        Context context = this.a;
        Ca ca = this.f12200d;
        synchronized (c0590r0) {
            try {
                if (c0590r0.f11902d == null) {
                    if (c0590r0.a(context)) {
                        c0590r0.f11902d = new E0();
                    } else {
                        c0590r0.f11902d = new C0(context, ca);
                    }
                }
                da = c0590r0.f11902d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return da;
    }
}
