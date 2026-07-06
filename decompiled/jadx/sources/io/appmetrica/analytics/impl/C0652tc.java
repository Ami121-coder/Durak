package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.PreloadInfo;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* renamed from: io.appmetrica.analytics.impl.tc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0652tc {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final C0708vi f11974b;

    /* renamed from: c, reason: collision with root package name */
    public final Bd f11975c;

    /* renamed from: d, reason: collision with root package name */
    public final N9 f11976d;

    /* renamed from: e, reason: collision with root package name */
    public final E8 f11977e;

    /* renamed from: f, reason: collision with root package name */
    public final Eh f11978f;

    /* renamed from: g, reason: collision with root package name */
    public final C0290f2 f11979g;

    /* renamed from: h, reason: collision with root package name */
    public final C0621s6 f11980h;

    /* renamed from: i, reason: collision with root package name */
    public final C0565q f11981i;

    /* renamed from: j, reason: collision with root package name */
    public final Je f11982j;

    /* renamed from: k, reason: collision with root package name */
    public final Qn f11983k;

    /* renamed from: l, reason: collision with root package name */
    public final Dg f11984l;

    /* renamed from: m, reason: collision with root package name */
    public final C0721w6 f11985m;

    /* renamed from: n, reason: collision with root package name */
    public final C0237d0 f11986n;

    public C0652tc(Context context, Af af, C0708vi c0708vi, Nl nl) {
        this.a = context;
        this.f11974b = c0708vi;
        this.f11975c = new Bd(af);
        N9 n9 = new N9(context);
        this.f11976d = n9;
        E8 e8 = new E8(new C0587ql(LoggerStorage.getMainPublicOrAnonymousLogger(), Application.s("ﴡ")));
        this.f11977e = e8;
        this.f11978f = new Eh(af, new CounterConfiguration(CounterConfigurationReporterType.MAIN), e8);
        this.f11979g = new C0290f2();
        this.f11980h = C0215c4.l().n();
        this.f11981i = new C0565q();
        this.f11982j = new Je(n9);
        this.f11983k = new Qn();
        this.f11984l = new Dg();
        this.f11985m = new C0721w6();
        this.f11986n = new C0237d0();
    }

    public final C0237d0 a() {
        return this.f11986n;
    }

    public final void a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger) {
        publicLogger.info(Application.s("ﴢ") + appMetricaConfig.toJson(), new Object[0]);
        this.f11978f.f10186b.applyFromConfig(appMetricaConfig);
        Eh eh = this.f11978f;
        String str = appMetricaConfig.userProfileID;
        synchronized (eh) {
            eh.f10099f = str;
        }
        Eh eh2 = this.f11978f;
        PreloadInfo preloadInfo = appMetricaConfig.preloadInfo;
        Boolean bool = (Boolean) appMetricaConfig.additionalConfig.get(Application.s("ﴣ"));
        eh2.f10097d = new C0655tf(preloadInfo, publicLogger, bool != null ? bool.booleanValue() : false);
        StringBuilder sb = new StringBuilder(Application.s("ﴤ"));
        Integer num = appMetricaConfig.sessionTimeout;
        if (num == null) {
            num = 10;
        }
        sb.append(num.intValue());
        publicLogger.info(sb.toString(), new Object[0]);
    }

    public final Context b() {
        return this.a;
    }

    public final C0721w6 c() {
        return this.f11985m;
    }

    public final N9 d() {
        return this.f11976d;
    }

    public final Je e() {
        return this.f11982j;
    }

    public final C0621s6 f() {
        return this.f11980h;
    }

    public final Dg g() {
        return this.f11984l;
    }

    public final Eh h() {
        return this.f11978f;
    }

    public final C0708vi i() {
        return this.f11974b;
    }

    public final Qn j() {
        return this.f11983k;
    }
}
