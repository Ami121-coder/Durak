package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* loaded from: classes4.dex */
public final class Ni {
    public final Revenue a;

    /* renamed from: b, reason: collision with root package name */
    public final Tm f10407b;

    /* renamed from: c, reason: collision with root package name */
    public final C0234cn f10408c;

    /* renamed from: d, reason: collision with root package name */
    public final C0234cn f10409d;

    /* renamed from: e, reason: collision with root package name */
    public final PublicLogger f10410e;

    public Ni(Revenue revenue, PublicLogger publicLogger) {
        this.f10410e = publicLogger;
        this.a = revenue;
        this.f10407b = new Tm(30720, Application.s("\uf8c0"), publicLogger);
        Tm tm = new Tm(184320, Application.s("\uf8c1"), publicLogger);
        String s4 = Application.s("\uf8c2");
        this.f10408c = new C0234cn(tm, s4);
        this.f10409d = new C0234cn(new Wm(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, Application.s("\uf8c3"), publicLogger), s4);
    }
}
