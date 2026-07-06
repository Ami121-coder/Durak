package io.appmetrica.analytics.impl;

import android.os.Bundle;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.internal.IAppMetricaService;

/* renamed from: io.appmetrica.analytics.impl.re, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0604re extends AbstractCallableC0732wh {

    /* renamed from: e, reason: collision with root package name */
    public final Af f11910e;

    public C0604re(C0541p0 c0541p0, Yk yk, Af af) {
        super(c0541p0, yk);
        this.f11910e = af;
    }

    @Override // io.appmetrica.analytics.impl.AbstractCallableC0732wh
    public final void a(IAppMetricaService iAppMetricaService) {
        Bundle bundle = new Bundle();
        Af af = this.f11910e;
        synchronized (af) {
            bundle.putParcelable(Application.s("ﳻ"), af);
        }
        iAppMetricaService.pauseUserSession(bundle);
    }
}
