package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.IAppMetricaService;

/* loaded from: classes4.dex */
public class Og extends AbstractCallableC0732wh {

    /* renamed from: e, reason: collision with root package name */
    public final C0682uh f10455e;

    public Og(C0541p0 c0541p0, Yk yk, C0682uh c0682uh) {
        super(c0541p0, yk);
        this.f10455e = c0682uh;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0732wh
    public final void a(IAppMetricaService iAppMetricaService) {
        C0682uh c0682uh = this.f10455e;
        iAppMetricaService.reportData(c0682uh.f12035c, c0682uh.a.d(c0682uh.f12037e.c()));
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0732wh
    public final void a(Throwable th) {
    }
}
