package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.fi, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0306fi implements Sa {
    public final C0790z0 a;

    /* renamed from: b, reason: collision with root package name */
    public final C0807zh f11297b;

    /* renamed from: c, reason: collision with root package name */
    public final IHandlerExecutor f11298c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f11299d;

    /* renamed from: e, reason: collision with root package name */
    public final ReporterConfig f11300e;

    /* renamed from: f, reason: collision with root package name */
    public final C0559pi f11301f;

    /* renamed from: g, reason: collision with root package name */
    public final Oe f11302g;

    public C0306fi(Context context, C0807zh c0807zh, C0790z0 c0790z0, C0559pi c0559pi, ReporterConfig reporterConfig) {
        this(context, c0807zh, c0790z0, c0559pi, reporterConfig, new Oe(new Ph(c0790z0, context, reporterConfig)));
    }

    public C0306fi(Context context, C0807zh c0807zh, C0790z0 c0790z0, C0559pi c0559pi, ReporterConfig reporterConfig, Oe oe) {
        this.f11298c = C0215c4.l().g().a();
        this.f11299d = context;
        this.f11297b = c0807zh;
        this.a = c0790z0;
        this.f11301f = c0559pi;
        this.f11300e = reporterConfig;
        this.f11302g = oe;
    }

    public C0306fi(Context context, String str, C0790z0 c0790z0) {
        this(context, new C0807zh(), c0790z0, new C0559pi(), ReporterConfig.newConfigBuilder(str).build());
    }

    public C0306fi(ICommonExecutor iCommonExecutor, Context context, String str) {
        this(context.getApplicationContext(), str, new C0790z0());
    }

    public static Sa a(C0790z0 c0790z0, Context context, ReporterConfig reporterConfig) {
        c0790z0.getClass();
        return C0765y0.a(context).f().c(reporterConfig);
    }

    public final void a(ReporterConfig reporterConfig) {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new Th(this, reporterConfig));
    }

    @Override // io.appmetrica.analytics.impl.Sa, io.appmetrica.analytics.impl.Va
    public final void a(Pn pn) {
        this.f11297b.f12237d.a(pn);
        this.f11301f.getClass();
        this.f11298c.execute(new Xh(this, pn));
    }

    @Override // io.appmetrica.analytics.impl.Sa, io.appmetrica.analytics.impl.InterfaceC0314g0
    public final void a(V v4) {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new Zh(this, v4));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void clearAppEnvironment() {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new RunnableC0229ci(this));
    }

    public final void d(String str) {
        ReporterConfig build = ReporterConfig.newConfigBuilder(str).build();
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new Sh(this, build));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final IPluginReporter getPluginExtension() {
        return this.f11302g;
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void pauseSession() {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new Kh(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void putAppEnvironmentValue(String str, String str2) {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new RunnableC0203bi(this, str, str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAdRevenue(AdRevenue adRevenue) {
        this.f11297b.f12241h.a(adRevenue);
        this.f11301f.getClass();
        this.f11298c.execute(new Oh(this, adRevenue));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportAdRevenue(AdRevenue adRevenue, boolean z4) {
        this.f11297b.f12241h.a(adRevenue);
        this.f11301f.getClass();
        this.f11298c.execute(new Wh(this, adRevenue, z4));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
        this.f11297b.f12243j.a(map);
        this.f11301f.getClass();
        this.f11298c.execute(new Yh(this, CollectionUtils.getListFromMap(map)));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
        this.f11297b.f12242i.a(eCommerceEvent);
        this.f11301f.getClass();
        this.f11298c.execute(new Qh(this, eCommerceEvent));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, String str2) {
        reportError(str, str2, null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, String str2, Throwable th) {
        this.f11297b.f12236c.a(str);
        this.f11301f.getClass();
        this.f11298c.execute(new Hh(this, str, str2, th));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, Throwable th) {
        this.f11297b.f12235b.a(str);
        this.f11301f.getClass();
        if (th == null) {
            th = new O1();
            th.fillInStackTrace();
        }
        this.f11298c.execute(new Gh(this, str, th));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(ModuleEvent moduleEvent) {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new Uh(this, moduleEvent));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str) {
        this.f11297b.a.a(str);
        this.f11301f.getClass();
        this.f11298c.execute(new RunnableC0255di(this, str));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str, String str2) {
        this.f11297b.a.a(str);
        this.f11301f.getClass();
        this.f11298c.execute(new RunnableC0280ei(this, str, str2));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str, Map<String, Object> map) {
        this.f11297b.a.a(str);
        this.f11301f.getClass();
        this.f11298c.execute(new Fh(this, str, CollectionUtils.getListFromMap(map)));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportRevenue(Revenue revenue) {
        this.f11297b.f12240g.a(revenue);
        this.f11301f.getClass();
        this.f11298c.execute(new Nh(this, revenue));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUnhandledException(Throwable th) {
        this.f11297b.f12238e.a(th);
        this.f11301f.getClass();
        this.f11298c.execute(new Ih(this, th));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUserProfile(UserProfile userProfile) {
        this.f11297b.f12239f.a(userProfile);
        this.f11301f.getClass();
        this.f11298c.execute(new Mh(this, userProfile));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void resumeSession() {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new Jh(this));
    }

    @Override // io.appmetrica.analytics.IReporter, io.appmetrica.analytics.IModuleReporter
    public final void sendEventsBuffer() {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new RunnableC0177ai(this));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setDataSendingEnabled(boolean z4) {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new Rh(this, z4));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void setSessionExtra(String str, byte[] bArr) {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new Vh(this, str, bArr));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setUserProfileID(String str) {
        this.f11297b.getClass();
        this.f11301f.getClass();
        this.f11298c.execute(new Lh(this, str));
    }
}
