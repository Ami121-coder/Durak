package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* renamed from: io.appmetrica.analytics.impl.qc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0578qc extends Y4 implements Na, Ma {

    /* renamed from: w, reason: collision with root package name */
    public final C0432kg f11866w;

    /* renamed from: x, reason: collision with root package name */
    public final C0532og f11867x;

    /* renamed from: y, reason: collision with root package name */
    public final F6 f11868y;

    public C0578qc(Context context, R4 r4, C0545p4 c0545p4, C0416k0 c0416k0, TimePassedChecker timePassedChecker, C0627sc c0627sc, C0432kg c0432kg, F6 f6) {
        super(context, r4, c0416k0, timePassedChecker, c0627sc, c0545p4);
        this.f11866w = c0432kg;
        Y8 k4 = k();
        k4.a(EnumC0222cb.f11046e, new Gg(k4.b()));
        this.f11867x = c0627sc.a(this);
        this.f11868y = f6;
        C0526oa.k().x().onMainReporterCreated(new C0685uk(this, c0545p4));
    }

    public C0578qc(Context context, C0284em c0284em, R4 r4, C0545p4 c0545p4, C0432kg c0432kg, F6 f6, W4 w4) {
        this(context, r4, c0545p4, new C0416k0(), new TimePassedChecker(), new C0627sc(context, r4, c0545p4, w4, c0284em, new C0453lc(f6), C0526oa.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0526oa.k().w(), C0526oa.k().l(), new C0300fc()), c0432kg, f6);
    }

    @Override // io.appmetrica.analytics.impl.Y4
    public final void C() {
        this.f11866w.a(this.f11867x);
    }

    public final boolean D() {
        boolean optBoolean;
        wo woVar = this.f10829t;
        synchronized (woVar) {
            optBoolean = woVar.a.a().optBoolean(Application.s("ﳫ"), false);
        }
        return optBoolean;
    }

    @Override // io.appmetrica.analytics.impl.Ma
    public final void a() {
        wo woVar = this.f10829t;
        synchronized (woVar) {
            xo xoVar = woVar.a;
            xoVar.a(xoVar.a().put(Application.s("ﳫ"), true));
        }
    }

    @Override // io.appmetrica.analytics.impl.Y4, io.appmetrica.analytics.impl.Qa, io.appmetrica.analytics.impl.Fa
    public final synchronized void a(C0545p4 c0545p4) {
        super.a(c0545p4);
        this.f11868y.a(c0545p4.f11817i);
    }

    @Override // io.appmetrica.analytics.impl.Y4, io.appmetrica.analytics.impl.Fa
    public final CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.MAIN;
    }
}
