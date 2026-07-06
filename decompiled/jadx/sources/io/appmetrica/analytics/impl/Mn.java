package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* loaded from: classes4.dex */
public final class Mn extends AbstractCallableC0732wh {

    /* renamed from: e, reason: collision with root package name */
    public final int f10382e;

    /* renamed from: f, reason: collision with root package name */
    public final Bundle f10383f;

    public Mn(C0541p0 c0541p0, Yk yk, int i4, Bundle bundle) {
        super(c0541p0, yk);
        this.f10382e = i4;
        this.f10383f = bundle;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0732wh
    public final void a(IAppMetricaService iAppMetricaService) {
        iAppMetricaService.reportData(this.f10382e, this.f10383f);
    }
}
