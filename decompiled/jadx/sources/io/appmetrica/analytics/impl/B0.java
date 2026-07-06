package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* loaded from: classes4.dex */
public final class B0 implements InterfaceC0752xc {
    public final /* synthetic */ C0 a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppMetricaConfig f9954b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PublicLogger f9955c;

    public B0(C0 c02, AppMetricaConfig appMetricaConfig, PublicLogger publicLogger) {
        this.a = c02;
        this.f9954b = appMetricaConfig;
        this.f9955c = publicLogger;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0752xc
    public final C0378ic a() {
        C0 c02 = this.a;
        C0383ii c0383ii = c02.f10012g;
        AppMetricaConfig appMetricaConfig = this.f9954b;
        PublicLogger publicLogger = this.f9955c;
        E7 e7 = c02.f10014i;
        return c0383ii.b(appMetricaConfig, publicLogger, new C0441l0(e7.f10089j, e7.f10087h));
    }
}
